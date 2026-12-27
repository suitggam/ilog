## 👋 프로젝트 소개

### 📒 *"육아 기록/관찰 종합 플랫폼"*

**ilog**는 사용자가 **실시간 WebRTC를 통해 아이를 관찰**하고,  
산모가 작성한 일기를 통해 **AI를 통한 감정 분석 및 레포트 제공**, 그리고 **육아 앨범 제작**을 하는 플랫폼입니다.

- 사용자는 **육아 일기**에 **미디어**를 첨부해서 작성할 수 있어요.
- **일기 감정 분석**은 사용자가 작성한 육아 일기를 기반으로 **AI가 주기적으로 감정 분석 후에 레포트를 생성**합니다.
- **육아 앨범**은 일기에 첨부된 사진을 바탕으로 **주기적으로 앨범을 생성**합니다.
- **WebRTC 기반 실시간 아이 관찰**과 **실시간 쇼츠 생성**으로 생생한 추억을 제공해요.
<br/>

## 🧑‍💻 역할 및 기여

| 담당자 | 주요 작업                                                                                                                                                                                       |
|--------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **김대정** | - Figma 기반 서비스 전체 UI/UX 디자인 및 프로토타입 설계 및 제작<br> - 일기 텍스트 데이터 기반 감정 분석 (Sentiment Analysis) 모델 설계 및 개발<br> - 감정 분류 정확도($X\%$) 향상을 위한 모델 튜닝 및 성능 최적화<br> - 주요 감정(긍정, 부정, 중립 등) 변화 추이 분석을 위한 데이터 파이프라인 구축<br> - 주기적인 감정 변화 리포트 생성을 위한 분석 로직 및 시각화 설계<br> - 개발된 감정 분석 모델을 서비스 백엔드에 배포 및 통합 |
| **김승민** | - MSA 환경 구성을 위한 클라우드 인프라 설계 및 구축<br> - 또는 Docker 기반 컨테이너 환경 구축 및 관리<br> - Jenkins/GitLab CI/CD 등을 활용한 빌드/테스트/배포 자동화 파이프라인 구축 |
| **김종재** | - WebRTC 기반 실시간 영상 스트리밍을 위한 백엔드/시그널링 서버 구축<br> - 카메라 디바이스와 서버 간의 미디어 전송 로직 설계 및 구현<br> - 안정적인 실시간 관찰을 위한 네트워크 지연 및 품질 최적화<br> - AI 모델을 활용한 '특정 행동' 감지 및 분류 시스템 설계 및 통합<br> - 감지된 행동 시점 전후를 포착하여 자동 쇼츠 생성 로직 구현<br> - 학습된 AI 모델의 실시간 추론(Inference)을 위한 서버 환경 구성 및 최적화<br> - 감지 이벤트 및 생성된 쇼츠에 대한 메타데이터 관리 및 DB 연동 |
| **이승주** | - OAuth 2.0 및 OIDC 기반의 소셜 로그인(Google) 연동 및 통합<br> - MSA 환경에 적합한 중앙 집중식 인증 서버 설계 및 구현<br> - 인가(Authorization) 처리를 위한 토큰 검증 및 권한 관리 로직 구축<br> - MSA 구조의 진입점 역할을 하는 API Gateway 설계 및 구축<br> - 게이트웨이에서 인증 토큰 검증 및 인가 처리 로직 구현 |
| **장동현** | - 일기 및 댓글 기능에 대한 풀스택 CRUD 로직 구현 및 통합<br> - API 명세에 따른 RESTful API 엔드포인트 설계 및 개발<br> - 사용자 인터페이스 구현 및 비동기 데이터 처리 로직 통합<br> - 대용량 이미지/비디오 파일 업로드를 위한 안정적인 백엔드 처리 로직 설계 및 구현<br> - 업로드된 미디어 파일의 저장(S3) 및 CDN 연동을 위한 아키텍처 구현<br> - 프론트엔드에서의 미디어 파일 미리보기 및 인코딩/압축 전송 로직 구현<br> - 미디어 파일과 게시글 데이터 간의 관계를 관리하는 DB 스키마 설계 |
| **정종빈** | - 재사용성 및 유지보수성을 고려한 컴포넌트 단위의 레이아웃 설계 및 구조화<br> - 반응형 웹/앱 환경 대응을 위한 UI 레이아웃 설계 및 CSS/스타일링 구현<br> - 육아 앨범 서비스 페이지의 프론트엔드 기능 전체 구현 및 배포<br> - 대용량 이미지/영상 처리를 고려한 앨범 레이아웃 설계 및 성능 최적화<br> - 앨범 생성, 공유, 보기 등 핵심 기능의 UX 개선 및 구현 |

<br/>

## 🎯 주요 기능 소개

### 📒 육아 일기
> **"우리 아이의 소중한 순간, 미디어와 함께 기록!"**

**사용자는 일기를 작성**할 수 있습니다.  
**미디어(사진/비디오)를 첨부**할 수 있으며,
**댓글 작성**도 가능합니다.

<p align="center">
  <img src="링크" width="70%" alt="육아 일기 작성" />
</p>

<br/>

### 🤖 AI 기반 육아 일기 감정 분석
> **"감정 변화 파악을 토대로 자신의 상황 인지!"**

**사용자의 일기를 주기적으로 분석**하여  
**LLM을 통해 감정 분석을 진행**합니다.  
**감정 분석 결과를 ㅇㅇ**로 음성 답변을 텍스트로 변환하고,  
이를 바탕으로 **개인화된 후속 질문**을 제공해요.

<p align="center">
  <img src="링크" width="70%" alt="일기 감정 분석" />
</p>

<br/>

### 📷 육아 앨범
> **"실제 면접과 똑같은 화상 환경!"**

**WebRTC 시그널링 서버**를 통해 P2P 화상 통화를 지원하며,  
**실시간 음성/영상 스트리밍**으로 실제 면접과 동일한 환경을 제공합니다.  
**화면 공유와 음성 제어** 기능으로 다양한 면접 상황을 연출할 수 있어요.

<img src="링크" width="70%" alt="육아 앨범" />

<br/>

### 🎥 WebRTC 실시간 아이 관찰
> **"면접 중에도 소통은 계속되어야죠!"**

**WebSocket 기반 실시간 채팅**으로 면접 진행 중  
**참여자들이 즉시 소통**할 수 있습니다.  
**방별 채팅방 관리**와 **메시지 브로드캐스팅**으로  
원활한 커뮤니케이션을 지원해요.

<p align="center">
  <img src="링크" width="70%" alt="WebRTC 실시간 아이 관찰" />
</p>

<br/>

### 🎥 실시간 쇼츠 생성
> **"면접 중에도 소통은 계속되어야죠!"**

**WebSocket 기반 실시간 채팅**으로 면접 진행 중  
**참여자들이 즉시 소통**할 수 있습니다.  
**방별 채팅방 관리**와 **메시지 브로드캐스팅**으로  
원활한 커뮤니케이션을 지원해요.

<p align="center">
  <img src="링크" width="70%" alt="실시간 쇼츠 생성" />
</p>

<br/>

### 🔐 구글 소셜 로그인
> "간편하고 안전한 로그인!"

**구글 OAuth2 연동**으로 복잡한 회원가입 절차 없이 원클릭으로 빠른 로그인이 가능합니다.<br/>
JWT 토큰 기반 인증으로 보안성을 보장하며, 리프레시 토큰을 통해 안정적인 세션 관리를 제공해요.
<p align="center">
  <img src="링크" width="70%" alt="구글 소셜 로그인" />
</p>

### 👤 육아 그룹
> "회원가입 없이도 바로 체험!"

**익명 사용자**도 즉시 면접 연습을 시작할 수 있습니다.<br/>
임시 게스트 계정 생성으로 서비스 제한 없이 모든 기능을 자유롭게 이용할 수 있어요.<br/>
부담 없는 서비스 체험이 가능합니다.
<p align="center">
  <img src="링크" width="70%" alt="육아 그룹" />
</p>

## ✅ 서비스 구조도

<img src="링크" width="70%" alt="Ilog 서비스 아키텍처" />

<br/>
<br/>

## ⚒️ Tech Stacks

| 분류 | 기술 스택                                                                                                |
|------|------------------------------------------------------------------------------------------------------|
| **Frontend** | [![My Skills](https://skillicons.dev/icons?i=react,vite,tailwind,ts,nodejs)](https://skillicons.dev) |
| **Backend** | [![My Skills](https://skillicons.dev/icons?i=java,spring,hibernate)](https://skillicons.dev)          |
| **Database / Infra** | [![My Skills](https://skillicons.dev/icons?i=mysql,nginx,aws)](https://skillicons.dev)               |
| **배포** | [![My Skills](https://skillicons.dev/icons?i=docker,jenkins)](https://skillicons.dev)                 |
| **협업 / 개발도구** | [![My Skills](https://skillicons.dev/icons?i=git,gitlab,notion,jira)](https://skillicons.dev)        |

<br/>
<br/>

## 🤼 팀원 소개

| 김대정 | 김승민 | 김종재 | 이승주 | 장동현 | 정종빈 |
|:---:|:---:|:---:|:---:|:---:|:---:|
| <img src="https://avatars.githubusercontent.com/u/132763253?v=4" width="120"> | <img src="https://avatars.githubusercontent.com/u/195266142?v=4" width="120"> | <img src="https://avatars.githubusercontent.com/u/184501776?v=4" width="120"> | <img src="https://avatars.githubusercontent.com/u/169968347?v=4" width="120"> | <img src="https://avatars.githubusercontent.com/u/205485545?v=4" width="120"> | <img src="https://avatars.githubusercontent.com/u/237923104?v=4" width="120"> |
| **AI / Frontend** | **Infra** | **AI / Backend** | **Backend** | **Backend** | **Frontend** |
| [@daejung-kim96](https://github.com/daejung-kim96) | [@seungminkimkim](https://github.com/seungminkimkim) | [@KimJongjae1](https://github.com/KimJongjae1) | [@ju1115](https://github.com/ju1115) | [@SuitGGam](https://github.com/SuitGGam) | [@jongbin612](https://github.com/jongbin612) |

