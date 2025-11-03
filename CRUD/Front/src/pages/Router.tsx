// pages/Router.tsx
import { Routes, Route } from 'react-router-dom';
import Home from './Home';
import Diary from './diary/Diary';
import Album from './album/Album';
import OurEye from './oureye/OurEye';
import Report from './report/Report';

const Router = () => {
  return (
    <Routes>
      <Route path="/" element={<Home />} />
      <Route path="/diary" element={<Diary />} />
      <Route path="/album" element={<Album />} />
      <Route path="/our-eye" element={<OurEye />} />
      <Route path="/report" element={<Report />} />
    </Routes>
  );
};

export default Router;