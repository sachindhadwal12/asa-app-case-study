import React from 'react';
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

  return (
    <Router>
      <Navbar />
      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/signin" element={<Login />} />
        <Route path="/signup" element={<Signup />} />
        <Route path="/learn-more" element={<LearnMore />} />
        <Route path="/view-image" element={<ViewImage />} />
        <Route
          path="/search"
          element={
            <PrivateRoute>
              <Search />
            </PrivateRoute>
          }
        />
        <Route
          path="/favourites"
          element={
            <PrivateRoute>
              <Favourites />
            </PrivateRoute>
          }
        />
      </Routes>
    </Router>
  );
}

export default App;
