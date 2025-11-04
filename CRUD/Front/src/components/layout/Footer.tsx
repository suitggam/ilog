// src/components/layout/Footer.tsx
const Footer = () => {
  return (
    <footer className="bg-gradient-to-r from-amber-50 to-orange-50 border-t-2 border-amber-300 mt-auto">
      <div className="max-w-7xl mx-auto px-4 py-6 relative">
        {/* 우측 상단 언어 선택 */}
        <div className="absolute top-6 right-4 text-sm text-gray-600">
          대한민국
        </div>

        {/* 상단 라인: Copyright + 링크들 */}
        <div className="flex justify-center items-center gap-8 text-sm text-gray-600 mb-3">
          <p className="text-xs">Copyright © 2025 ILOG. All rights reserved.</p>
          
          <div className="flex gap-4">
            <a href="#" className="hover:text-gray-900">이용약관</a>
            <span>|</span>
            <a href="#" className="hover:text-gray-900">개인정보 처리방침</a>
            <span>|</span>
            <a href="#" className="hover:text-gray-900">판매 및 환불</a>
            <span>|</span>
            <a href="#" className="hover:text-gray-900">법적 고지</a>
          </div>
        </div>

        {/* 하단 정보 영역 */}
        <div className="text-center text-xs text-gray-500 space-y-1">
          <p>
            웹페이지명 | I-LOG | 대표자명: 장동현 | 주소: 서울 강남구 테헤란로 212 | 
            전화: 010-0000-0000
          </p>
          <p>
            사업자등록번호: 000-00-0000 | 호스팅 서비스 제공: ILOG Inc.
          </p>
        </div>
      </div>
    </footer>
  );
};

export default Footer;