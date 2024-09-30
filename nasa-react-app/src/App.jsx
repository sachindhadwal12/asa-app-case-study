import React, { useState, useEffect } from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Navbar from './components/Navbar';
import Home from './components/pages/Home';
import Login from './components/pages/Login';
import Signup from './components/pages/Signup';
import LearnMore from './components/pages/LearnMore';
import PrivateRoute from './components/routes/PrivateRoute';
import ViewImage from './components/pages/ViewImage';
import Search from './components/pages/Search';
import Favourites from './components/pages/Favourites';

function App() {
  const [isLoggedIn, setLoggedIn] = useState(() => {
    // Initialize login state from localStorage
    return localStorage.getItem('isLoggedIn') === 'true';
  });

  // Update localStorage whenever isLoggedIn state changes
  useEffect(() => {
    localStorage.setItem('isLoggedIn', isLoggedIn);
  }, [isLoggedIn]);

  const handleLogout = () => {
    setLoggedIn(false);
    localStorage.removeItem('isLoggedIn');  // Remove from localStorage on logout
  };

  return (
    <Router>
      <Navbar isLoggedIn={isLoggedIn} handleLogout={handleLogout} />
      <Routes>
        <Route path="/" element={<Home isLoggedIn={isLoggedIn} />} />
        <Route path="/signin" element={<Login setLoggedIn={setLoggedIn} />} />
        <Route path="/signup" element={<Signup />} />
        <Route path="/learn-more" element={<LearnMore />} />
        <Route path="/view-image" element={<ViewImage />} />
        <Route
          path="/search"
          element={
            <PrivateRoute isLoggedIn={isLoggedIn}>
              <Search />
            </PrivateRoute>
          }
        />
        <Route
          path="/favourites"
          element={
            <PrivateRoute isLoggedIn={isLoggedIn}>
              <Favourites />
            </PrivateRoute>
          }
        />
      </Routes>
    </Router>
  );
}

export default App;
