// src/layouts/RootLayout.tsx
import { Outlet } from 'react-router-dom';
import Navbar from '../components/layout/Navbar';
import Footer from '../components/layout/Footer';

const RootLayout = () => {
  return (
    <div className="min-h-screen bg-gray-50">
      <Navbar />
      <main>
        <Outlet /> {/* 각 페이지 컴포넌트가 여기 렌더링됨 */}
      </main>
      <Footer />
    </div>
  );
};

export default RootLayout;

