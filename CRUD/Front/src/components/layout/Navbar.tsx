// components/layout/Navbar.tsx
import { Link, useLocation } from 'react-router-dom';

const Navbar = () => {
  const location = useLocation();
  
  const isActive = (path: string) => location.pathname === path;
  
  return (
    <nav className="bg-gradient-to-r from-amber-50 to-orange-50 border-b-2 border-amber-300 shadow-md">
      <div className="max-w-7xl mx-auto px-4">
        <div className="flex justify-center items-center h-20">
          {/* 메뉴 영역 */}
          <div className="flex gap-12">
            <Link 
              to="/diary" 
              className={`text-xl font-semibold transition-all duration-300 ${
                isActive('/diary')
                  ? 'text-orange-600 scale-110 underline decoration-2 underline-offset-8'
                  : 'text-amber-700 hover:text-orange-500 hover:scale-105'
              }`}
            >
              일기
            </Link>

            <Link 
              to="/album" 
              className={`text-xl font-semibold transition-all duration-300 ${
                isActive('/album')
                  ? 'text-orange-600 scale-110 underline decoration-2 underline-offset-8'
                  : 'text-amber-700 hover:text-orange-500 hover:scale-105'
              }`}
            >
              앨범
            </Link>

            <Link 
              to="/our-eye" 
              className={`text-xl font-semibold transition-all duration-300 ${
                isActive('/our-eye')
                  ? 'text-orange-600 scale-110 underline decoration-2 underline-offset-8'
                  : 'text-amber-700 hover:text-orange-500 hover:scale-105'
              }`}
            >
              우리 아이 보기
            </Link>

            <Link 
              to="/report" 
              className={`text-xl font-semibold transition-all duration-300 ${
                isActive('/report')
                  ? 'text-orange-600 scale-110 underline decoration-2 underline-offset-8'
                  : 'text-amber-700 hover:text-orange-500 hover:scale-105'
              }`}
            >
              감성레포트
            </Link>
          </div>
        </div>
      </div>
    </nav>
  );
};

export default Navbar;