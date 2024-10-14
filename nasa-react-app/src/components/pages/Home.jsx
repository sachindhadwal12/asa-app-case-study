import React from 'react';
import { Button, Typography, Grid, Container, Box } from '@mui/material';
import { useNavigate } from 'react-router-dom';
import ArrowCircleRightOutlinedIcon from '@mui/icons-material/ArrowCircleRightOutlined';
import { backgroundStyle, buttonStyle } from '../../property/CustomProperty';
// import { isLoggedIn } from '../../services/api';
import { isLoggedIn as checkIsLoggedIn } from '../../services/api';

const Home = () => {
  const navigate = useNavigate();
  const isLoggedIn = checkIsLoggedIn(); // Call the function to get the login state
  const contents = [
    {
      "id": "header",
      "copyright": "Michael Sidonio",
      "date": "2024-07-03",
      "explanation": "Big, bright, and beautiful, spiral galaxy M83 lies a mere twelve million light-years away, near the southeastern tip of the very long constellation Hydra. About 40,000 light-years across, M83 is known as the Southern Pinwheel for its pronounced spiral arms. But the wealth of reddish star forming regions found near the edges of the arms' thick dust lanes, also suggest another popular moniker for M83, the Thousand-Ruby Galaxy. This new deep telescopic digital image also records the bright galaxy's faint, extended halo. Arcing toward the bottom of the cosmic frame lies a stellar tidal stream, debris drawn from massive M83 by the gravitational disruption of a smaller, merging satellite galaxy. Astronomers David Malin and Brian Hadley found the elusive star stream in the mid 1990s by enhancing photographic plates.",
      "title": "M83: Star Streams and a Thousand Rubies",
      "url": "https://apod.nasa.gov/apod/image/2407/DeepM83ThousandRubyGalaxy1024.jpg"
    },
    {
      "id": "imageOfTheDay",
      "copyright": "Mike Selby",
      "date": "2024-08-22",
      "explanation": "In silhouette against a crowded star field along the tail of the arachnological constellation Scorpius, this dusty cosmic cloud evokes for some the image of an ominous dark tower. In fact, monstrous clumps of dust and molecular gas collapsing to form stars may well lurk within the dark nebula, a structure that spans almost 40 light-years across this gorgeous telescopic portrait. A cometary globule, the swept-back cloud is shaped by intense ultraviolet radiation from the OB association of very hot stars in NGC 6231, off the upper right corner of the scene. That energetic ultraviolet light also powers the globule's bordering reddish glow of hydrogen gas. Hot stars embedded in the dust can be seen as bluish reflection nebulae. This dark tower and associated nebulae are about 5,000 light-years away.   Growing Gallery: Moon Eclipses Saturn in August 2024",
      "title": "The Dark Tower in Scorpius",
      "url": "https://apod.nasa.gov/apod/image/2408/DarkTowerCDK700-Selby1024.jpg"
    }
  ];

  const truncateText = (text, maxLength) => {
    if (text.length > maxLength) {
      return text.substring(0, maxLength) + '...';
    }
    return text;
  };

  const headerContent = contents.find(item => item.id === "header");
  const imageOfTheDayContent = contents.find(item => item.id === "imageOfTheDay");

  return (
    <div>
      {/* Header Section */}
      <Box sx={backgroundStyle(headerContent.url)}>
        <Container>
          <Grid container spacing={2}>
            <Grid item xs={12} md={6}>
              <Box textAlign="left" maxWidth={500}>
                <Typography variant="h4" component="h1" gutterBottom>
                  {headerContent.title}
                </Typography>
                <Typography variant="body2" display="block" gutterBottom mt={2}>
                  {truncateText(headerContent.explanation, 200)}
                </Typography>
                <Box display="flex" justifyContent="flex-start" mb={2}>
                  <Button
                    onClick={() => navigate('/learn-more', { state: headerContent })}
                    color="inherit"
                    startIcon={<ArrowCircleRightOutlinedIcon sx={{ color: 'red' }} />}
                    sx={{ mt: 2, ...buttonStyle }}
                  >
                    Learn More
                  </Button>
                </Box>
              </Box>
            </Grid>
          </Grid>
        </Container>
      </Box>

      {/* Main Content Section */}
      <Container>
        <Grid container spacing={2} sx={{ mt: 3 }}>
          {/* Text Section */}
          <Grid item xs={12} md={4}>
            <Box textAlign="left">
              <Typography variant="overline" display="block" gutterBottom>
                TODAY
              </Typography>
              <Typography variant="h5" marginTop={2} marginBottom={5}>
                {imageOfTheDayContent.title}
              </Typography>
              <Typography variant="body2" marginTop={2}>
                {truncateText(imageOfTheDayContent.explanation, 200)}
              </Typography>
              <Typography variant="caption" display="block" marginTop={2}>
                Image Credit: {imageOfTheDayContent.copyright || 'NASA'}
              </Typography>

              <Button
                onClick={() => navigate('/search', { state: imageOfTheDayContent })}
                color="inherit"
                endIcon={<ArrowCircleRightOutlinedIcon sx={{ color: 'red' }} />}
                sx={{ mt: 2, ...buttonStyle }}
              >
                Browse Image Archive
              </Button>
            </Box>
          </Grid>

          {/* Image Section */}
          <Grid item xs={12} md={8}>
            <Grid container direction="column" spacing={2}>
              <Grid item>
                <Box>
                  <img
                    src={imageOfTheDayContent.url}
                    alt={imageOfTheDayContent.title}
                    style={{ width: '100%', maxHeight: '350px' }}
                  />
                </Box>
                <Box display="flex" justifyContent="flex-end" mb={2}>
                  <Button
                    onClick={() => navigate('/view-image', { state: imageOfTheDayContent })}
                    color="inherit"
                    endIcon={<ArrowCircleRightOutlinedIcon sx={{ color: 'red' }} />}
                    sx={buttonStyle}
                  >
                    View Image
                  </Button>
                </Box>
              </Grid>
            </Grid>
          </Grid>
        </Grid>
      </Container>

      {/* Footer Section */}
      <Box sx={backgroundStyle('https://www.nasa.gov/wp-content/uploads/2023/01/webb-tarantula-neb.png')}>
        <Container>
          <Grid container spacing={2}>
            <Grid item xs={12} md={6}>
              <Box textAlign="left" maxWidth={500}>
                <Typography variant="h4" component="h1" gutterBottom>
                  Explore the Universe from your Inbox
                </Typography>
                <Typography variant="body2" gutterBottom mt={2}>
                  Stay up-to-date on the latest news from NASA—from Earth to the Moon, the Solar System, and beyond.
                </Typography>
                {!isLoggedIn && (
                <Box display="flex" justifyContent="flex-start" mt={2}>
                  <Button
                    onClick={() => navigate('/signup')}
                    color="inherit"
                    startIcon={<ArrowCircleRightOutlinedIcon sx={{ color: 'red' }} />}
                    sx={buttonStyle}
                  >
                    Sign Up
                  </Button>
                </Box>)}
              </Box>
            </Grid>
          </Grid>
        </Container>
      </Box>
    </div>
  );
};

export default Home;
