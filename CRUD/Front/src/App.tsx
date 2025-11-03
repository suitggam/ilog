// App.tsx
import { BrowserRouter } from 'react-router-dom';
import Router from './pages/Router';  
import Navbar from './components/layout/Navbar';

const App = () => {
  return (
    <BrowserRouter>
      <Navbar />
      <Router />
    </BrowserRouter>
  );
};

export default App;