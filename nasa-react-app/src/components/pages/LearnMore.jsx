import React, { useRef, useEffect, useState } from 'react';
import { Typography, Grid, Container, Box, Button } from '@mui/material';
import { useLocation, useNavigate } from 'react-router-dom';
import { handleAddToFavourites, ToastConfig } from '../../utils/utils';

const LearnMore = () => {
  const titleRef = useRef(null);
  const [marginTop, setMarginTop] = useState(0);
  const navigate = useNavigate();
  const location = useLocation();
  const jsonData = location.state;

  useEffect(() => {
    if (titleRef.current) {
      setMarginTop(titleRef.current.clientHeight);
    }
  }, []);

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
    <Container sx={{ maxWidth: {
      xs: '500px',
      sm: '600px',
      md: '1000px',
    } }}>
      <ToastConfig />

      <Grid container spacing={2} sx={{ mt: 2 }}>

        {/* Metadata Section - Visible only on md and larger */}
        <Grid item xs={12} md={4} display={{ xs: 'none', md: 'block' }} sx={{ mt: `${marginTop}px` }}>
          <MetadataSection copyright={jsonData.copyright} date={jsonData.date} />
        </Grid>

        <Grid item xs={12} md={8}>
          <Grid container direction="column" spacing={2}>
            <Grid item ref={titleRef}>
              <Typography variant="h4" fontWeight="bold">
                {jsonData.title}
              </Typography>
            </Grid>

            {/* Metadata Section - Visible only on xs, sm */}
            <Grid item xs={12} display={{ xs: 'block', md: 'none' }}>
              <MetadataSection copyright={jsonData.copyright} date={jsonData.date} />
            </Grid>

            {/* Image Section */}
            <Grid item xs={12} md={6} sx={{ display: 'flex', justifyContent: 'center' }}>
              <Box sx={{ position: 'relative', width: '100%', maxWidth: '800px', margin: '0 auto' }}>
                <img
                  src={jsonData.url}
                  alt={jsonData.title}
                  style={{
                    width: '100%',
                    height: 'auto',
                    maxHeight: '400px',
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
