import React from 'react';
import { Button, Typography, Grid, Container, Box, Divider } from '@mui/material';
import { useNavigate, useLocation } from 'react-router-dom';
import ArrowCircleRightOutlinedIcon from '@mui/icons-material/ArrowCircleRightOutlined';
import { buttonStyle } from '../../property/CustomProperty';
import { handleAddToFavourites, ToastConfig } from '../../utils/utils';

const ViewImage = ({ apod }) => {
  const navigate = useNavigate();
  const location = useLocation();
  const jsonData = apod || location.state;

  return (
    <Container
      sx={{
        minHeight: '80vh',
        display: 'flex',
        justifyContent: 'center',
        alignItems: 'center',
        paddingTop: { xs: '20px', sm: '20px', md: '30px', lg: '60px' },
        paddingBottom: '20px',
        margin: '0 auto',
      }}
    >
      <ToastConfig />

      <Grid
        container
        spacing={5}
        sx={{
          maxWidth: {
            xs: '400px',
            sm: '600px',
            md: '1000px',
          },
        }}
      >
        <Grid item xs={12} md={6} sx={{ position: 'relative' }}>
          <Grid item>
            <Box>
              <img
                src={jsonData.url}
                alt={jsonData.title}
                style={{
                  width: '100%',
                  height: 'auto', // Allow the image to adjust height automatically based on width
                  maxHeight: { xs: '300px', sm: '400px', md: '400px' }, // Set a maximum height based on screen size
                  objectFit: 'cover',
                }}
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
                onClick={() => handleAddToFavourites(jsonData, navigate)}
              >
                Add To Favourites
              </Button>
            </Box>
          </Grid>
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
                  ? `${jsonData.explanation.substring(0, 200)}...`
                  : jsonData.explanation}
              </Typography>
            </Grid>
            <Grid item>
              <Typography variant="body2" align="left">
                Image Credit: {jsonData.copyright || 'NASA'}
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
                    {new Date(jsonData.date).toLocaleDateString('en-US', {
                      month: 'long',
                      day: 'numeric',
                      year: 'numeric',
                    })}
                  </Typography>
                </Grid>
                <Grid item xs={6}>
                  <Typography variant="body2" align="left">
                    {jsonData.copyright || 'NASA'}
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
