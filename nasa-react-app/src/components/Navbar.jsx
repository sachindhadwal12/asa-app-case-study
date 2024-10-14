import React from 'react';
import AppBar from '@mui/material/AppBar';
import Toolbar from '@mui/material/Toolbar';
import Typography from '@mui/material/Typography';
import { Link, useLocation, useNavigate } from 'react-router-dom';
import nasaLogo from '../images/nasa-logo.png';
import { isLoggedIn as checkIsLoggedIn } from '../services/api';

function Navbar() {
  const navigate = useNavigate();
  const location = useLocation();
  const isLoggedIn = checkIsLoggedIn(); // Call the function to get the login state

  const handleLogout = () => {
    localStorage.removeItem('token'); // Remove the token
    navigate('/signin'); // Redirect to the signin page
  };

  const handleProtectedClick = (route) => {
    if (isLoggedIn) {
      navigate(route);
    } else {
      navigate('/signin');
    }
  };

  return (
    <AppBar position="static" style={{ backgroundColor: 'black' }}>
      <Toolbar>
        <Typography variant="h6" component={Link} to="/" style={{ flexGrow: 1, color: 'white', textDecoration: 'none' }}>
          <img src={nasaLogo} alt="NASA Logo" className="nasa-logo" style={{ height: '45px', marginTop: '10px' }} />
        </Typography>
        <Typography
          component={Link}
          to="/"
          sx={{
            mr: 2,
            textDecoration: 'none',
            color: 'white',
            border: location.pathname === '/' ? '1px solid skyblue' : 'none',
            padding: '4px 8px',
            borderRadius: '4px',
          }}
        >
          Home
        </Typography>
        <Typography
          onClick={() => handleProtectedClick('/search')}
          sx={{
            mr: 2,
            color: 'white',
            border: location.pathname === '/search' ? '1px solid skyblue' : 'none',
            padding: '4px 8px',
            borderRadius: '4px',
            cursor: 'pointer',
          }}
        >
          Search
        </Typography>
        <Typography
          onClick={() => handleProtectedClick('/favourites')}
          sx={{
            mr: 2,
            color: 'white',
            border: location.pathname === '/favourites' ? '1px solid skyblue' : 'none',
            padding: '4px 8px',
            borderRadius: '4px',
            cursor: 'pointer',
          }}
        >
          Favorites
        </Typography>
        {!isLoggedIn ? (
          <>
            <Typography
              component={Link}
              to="/signin"
              sx={{
                mr: 2,
                textDecoration: 'none',
                color: 'white',
                border: location.pathname === '/signin' ? '1px solid skyblue' : 'none',
                padding: '4px 8px',
                borderRadius: '4px',
              }}
            >
              Login
            </Typography>
            <Typography
              component={Link}
              to="/signup"
              sx={{
                mr: 2,
                textDecoration: 'none',
                color: 'white',
                border: location.pathname === '/signup' ? '1px solid skyblue' : 'none',
                padding: '4px 8px',
                borderRadius: '4px',
              }}
            >
              Sign Up
            </Typography>
          </>
        ) : (
          <Typography
            onClick={handleLogout}
            sx={{
              color: 'white',
              border: location.pathname === '/logout' ? '1px solid skyblue' : 'none',
              padding: '4px 8px',
              borderRadius: '4px',
              cursor: 'pointer',
            }}
          >
            Logout
          </Typography>
        )}
      </Toolbar>
    </AppBar>
  );
}

export default Navbar;
