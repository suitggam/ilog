package com.ssafy.gateway.filter;

import com.ssafy.gateway.common.error.BusinessException;
import com.ssafy.gateway.common.error.ErrorCode;
import com.ssafy.gateway.jwt.JwtUtil;
import io.jsonwebtoken.Claims;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpCookie;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class AuthorizationHeaderFilter implements GlobalFilter, Ordered {

    private final JwtUtil jwtUtil;
    private final FilterAuthProperties filterAuthProperties;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getPath().toString();

        List<String> permitAllPaths = filterAuthProperties.permitAllPaths();
        boolean isPermitted = permitAllPaths.stream()
                .anyMatch(p -> new org.springframework.util.AntPathMatcher().match(p, path));
        if (isPermitted) {
            log.info("Permitting request to {}", path);
            return chain.filter(exchange);
        }

        MultiValueMap<String, HttpCookie> cookies = request.getCookies();
        if (!cookies.containsKey("access_token")) {
            throw new BusinessException(ErrorCode.TOKEN_NOT_FOUND);
        }

        HttpCookie accessTokenCookie = cookies.getFirst("access_token");
        String token = accessTokenCookie.getValue();

        // getClaims에서 토큰 검증과 클레임 추출을 한 번에 처리
        Claims claims = jwtUtil.getClaims(token);
        String userId = claims.getSubject(); // "sub" 클레임 (사용자 PK)

        // 요청 헤더에 사용자 정보 추가
        ServerHttpRequest newRequest = request.mutate()
                .header("X-User-Id", userId)
                .build();

        return chain.filter(exchange.mutate().request(newRequest).build());
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
