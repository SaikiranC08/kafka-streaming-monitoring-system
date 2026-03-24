import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import BuyPage from './pages/buyPage';
import ConfirmPage from './pages/ConfirmPage';


function App() {
  return (
    <Router>
      <Routes>
        <Route path="/" element={<BuyPage />} />
        <Route path="/confirm" element={<ConfirmPage />} />
      </Routes>
    </Router>
  );
}

export default App;
