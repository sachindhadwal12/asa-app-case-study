import React from 'react';
import { Button, Typography, Grid, Container, Box, Divider } from '@mui/material';
import { useNavigate, useLocation } from 'react-router-dom';
import ArrowCircleRightOutlinedIcon from '@mui/icons-material/ArrowCircleRightOutlined';
import { buttonStyle } from '../../property/CustomProperty';
import { addToFavourites } from '../../services/api';
import { ToastContainer, toast } from 'react-toastify';
import 'react-toastify/dist/ReactToastify.css';

const ViewImage = ({ apod }) => {
  const navigate = useNavigate();
  const location = useLocation();
  const jsonData = apod ? apod : location.state;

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

  return (
    <Container
      sx={{
        height: '80vh',
        display: 'flex',
        justifyContent: 'center',
        alignItems: 'center',
      }}
    >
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

      <Grid container spacing={4} sx={{ maxWidth: '1000px', margin: '0 auto' }}>
        {/* Image container */}
        <Grid item xs={12} md={6} sx={{ position: 'relative' }}>
          <img
            src={jsonData.url}
            alt={jsonData.title}
            style={{
              width: '100%',
              height: '400px',
              objectFit: 'cover',
            }}
          />
          {/* Button at the bottom right of the image */}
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

        <Grid item xs={12} md={6} sx={{ display: 'flex', alignItems: 'center' }}>
          <Grid container direction="column" spacing={2}>
            <Grid item>
              <Typography variant="h5" fontWeight="bold" align="left">
                {jsonData.title}
              </Typography>
            </Grid>
            <Grid item>
              <Typography variant="body2" align="left">
                {jsonData.explanation.length > 200
                  ? jsonData.explanation.substring(0, 200) + '...'
                  : jsonData.explanation}
              </Typography>
            </Grid>

            <Grid item>
              <Typography variant="body2" align="left">
                Image Credit: {jsonData.copyright ? jsonData.copyright : 'NASA'}
              </Typography>
            </Grid>
            <Box display="flex" justifyContent="flex-start" ml={1}>
              <Button
                onClick={() => navigate('/learn-more', { state: jsonData })}
                color="inherit"
                endIcon={<ArrowCircleRightOutlinedIcon sx={{ color: 'red' }} />}
                sx={{ mt: 1, ...buttonStyle }}
              >
                Learn More
              </Button>
            </Box>

            <Divider sx={{ m: 2 }} />
            <Grid item>
              <Grid container>
                <Grid item xs={6}>
                  <Typography variant="body2" fontWeight="bold" align="left">
                    Taken
                  </Typography>
                </Grid>
                <Grid item xs={6}>
                  <Typography variant="body2" fontWeight="bold" align="left">
                    Image Credit
                  </Typography>
                </Grid>
              </Grid>
              <Grid container>
                <Grid item xs={6}>
                  <Typography variant="body2" align="left">
                    {new Date(jsonData.date).toLocaleDateString('en-US', { month: 'long', day: 'numeric', year: 'numeric' })}
                  </Typography>
                </Grid>
                <Grid item xs={6}>
                  <Typography variant="body2" align="left">
                    {jsonData.copyright ? jsonData.copyright : 'NASA'}
                  </Typography>
                </Grid>
              </Grid>
            </Grid>
          </Grid>
        </Grid>
      </Grid>
    </Container>
  );
};

export default ViewImage;
