import React, { useRef, useEffect, useState } from 'react';
import { Typography, Grid, Container, Box, Button } from '@mui/material';
import '../../css/LearnMore.css';
import { useLocation, useNavigate } from 'react-router-dom';
import { addToFavourites } from '../../services/api';
import { ToastContainer, toast } from 'react-toastify';
import 'react-toastify/dist/ReactToastify.css';

const LearnMore = () => {
  const titleRef = useRef(null);
  const [marginTop, setMarginTop] = useState(0);
  const navigate = useNavigate();
  const location = useLocation();
  const jsonData = location.state;

  const handleAddToFavourites = async () => {
    try {
      if (localStorage.getItem('isLoggedIn') !== 'true') {
        navigate('/signin');
        return; // Exit the function after redirecting
      }
      
      const response = await addToFavourites(jsonData);

      if (response.success) {
        toast.success('Added to favourites successfully!');
      } else {
        toast.error(response.message);  // For warning like "Already in favourites."
      }
    } catch (error) {
      console.error('Error adding to favourites:', error);
      toast.error('There was an error adding this APOD to favourites. Please try again.', {
        style: { backgroundColor: '#f44336', color: '#fff' }  // Custom error color
      });
    }
  };

  // Dynamically set the margin top based on title height
  useEffect(() => {
    if (titleRef.current) {
      setMarginTop(titleRef.current.clientHeight);
    }
  }, []);

  // Reusable Metadata Component
  const MetadataSection = ({ copyright, date }) => (
    <Box textAlign="left">
      <Typography variant="h5" align="center">
        {copyright || 'NASA'}
      </Typography>
      <hr />
      <Typography variant="body1">
        {new Date(date).toLocaleDateString('en-US', { month: 'long', day: 'numeric', year: 'numeric' })}
      </Typography>
      <hr />
      <Typography variant="body1">MEDIA ADVISORY M24-115</Typography>
      <hr />
      <Typography variant="body1">NASA Headquarters</Typography>
    </Box>
  );

  return (
    <Container>
      {/* Toast Container for displaying toasts */}
      <ToastContainer
                position="top-right"
                autoClose={3000}  // Toast disappears after 3 seconds
                hideProgressBar={false}
                closeOnClick
                pauseOnHover
                draggable
                theme="colored"
                style={{ top: '100px' }}  // Adds 20px top margin
              />
      <Grid container spacing={2} sx={{ mt: 2 }}>
        {/* Content for larger screens */}
        <Grid item xs={12} md={4} display={{ xs: 'none', md: 'block' }} sx={{ mt: `${marginTop}px` }}>
          <MetadataSection copyright={jsonData.copyright} date={jsonData.date} />
        </Grid>

        <Grid item xs={12} md={8}>
          <Grid container direction="column" spacing={2}>
            {/* Title Section */}
            <Grid item ref={titleRef}>
              <Typography variant="h4" fontWeight="bold">
                {jsonData.title}
              </Typography>
            </Grid>

            {/* Content for smaller screens */}
            <Grid item xs={12} display={{ xs: 'block', md: 'none' }}>
              <MetadataSection copyright={jsonData.copyright} date={jsonData.date} />
            </Grid>

            {/* Image Section */}
            <Grid item xs={12} md={6} sx={{ position: 'relative' }}>
              <img
                src={jsonData.url}
                alt={jsonData.title}
                style={{ width: '100%', maxWidth: '800px', height: 'auto', maxHeight: '400px' }}
              />
              <Button
                variant="contained"
                sx={{
                  position: 'absolute',
                  bottom: '16px',
                  right: '16px',
                  backgroundColor: '#e73370',
                  color: 'white',
                  textTransform: 'none',
                  fontWeight: 'bold',
                  '&:hover': {
                    backgroundColor: '#ff4081',
                  },
                }}
                onClick={handleAddToFavourites}
              >
                Add To Favourites
              </Button>
            </Grid>

            {/* Description Section */}
            <Grid item>
              <Typography variant="body1">{jsonData.explanation}</Typography>
            </Grid>
          </Grid>
        </Grid>
      </Grid>
    </Container>
  );
};

export default LearnMore;
