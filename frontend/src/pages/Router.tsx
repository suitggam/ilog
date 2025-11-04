// pages/Router.tsx
import { Routes, Route } from 'react-router-dom';
import RootLayout from '../layouts/RootLayout'; 
import Home from './Home';
import Diary from './diary/Diary';
import Album from './album/Album';
import OurEye from './oureye/OurEye';
import Report from './report/Report';

const Router = () => {
  return (
    <Routes>
      <Route element={<RootLayout />}>  
        <Route path="/" element={<Home />} />
        <Route path="/diary" element={<Diary />} />
        <Route path="/album" element={<Album />} />
        <Route path="/our-eye" element={<OurEye />} />
        <Route path="/report" element={<Report />} />
      </Route>
    </Routes>
  );
};

export default Router;