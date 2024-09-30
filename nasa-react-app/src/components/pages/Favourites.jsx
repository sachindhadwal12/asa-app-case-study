import { useEffect, useState } from 'react';
import { fetchFavourites, deleteFavorite } from '../../services/api';
import { Box, Container, Grid, Button, Card, CardMedia, CardContent, Typography, CardActions } from '@mui/material';
import { useNavigate } from 'react-router-dom';
import ArrowCircleRightOutlinedIcon from '@mui/icons-material/ArrowCircleRightOutlined';
import DeleteIcon from '@mui/icons-material/Delete';

const Favourites = () => {
    const navigate = useNavigate();

    const [favourites, setFavourites] = useState([]);

    useEffect(() => {
        const getFavourites = async () => {
            try {
                const response = await fetchFavourites();
                setFavourites(response.data);
            } catch (error) {
                console.error('Error fetching favourites:', error);
            }
        };

        getFavourites();
    }, []);

    const handleDelete = async (id) => {
        try {
            await deleteFavorite(id);
            setFavourites(favourites.filter((fav) => fav.id !== id));
        } catch (error) {
            console.error('Error deleting favorite:', error);
        }
    };

    return (
        <Container>
            <h1>Favourites</h1>
            <Grid container spacing={3}>
                {favourites.map((favorite) => (
                    <Grid item xs={12} md={6} key={favorite.id}>
                        <Card>
                            <CardMedia
                                component="img"
                                height="400"
                                image={favorite.url}
                                alt={favorite.title}
                            />
                            <CardContent>
                                <Typography variant="h5" component="div">
                                    {favorite.title}
                                </Typography>
                                <Typography variant="body2" color="text.secondary">
                                    {favorite.explanation.length > 200
                                        ? favorite.explanation.substring(0, 200) + '...'
                                        : favorite.explanation}
                                </Typography>
                            </CardContent>
                            <CardActions>
                                <Box display="flex" justifyContent="space-between" p={2} width="100%">
                                    <Button
                                        size="small"
                                        color="error"
                                        onClick={() => handleDelete(favorite.id)}
                                        startIcon={<DeleteIcon />}
                                        sx={{
                                            textTransform: 'none', fontWeight: 'bold', '&:hover': {
                                                backgroundColor: 'transparent',
                                                '& .MuiSvgIcon-root': {
                                                    color: '#D20F27',
                                                },
                                            },
                                        }}
                                    >
                                        Remove from Favourites
                                    </Button>
                                    <Button
                                        onClick={() => navigate('/learn-more', { state: favorite })}
                                        color="inherit"
                                        endIcon={<ArrowCircleRightOutlinedIcon sx={{ color: 'red' }} />}
                                        sx={{
                                            textTransform: 'none', fontWeight: 'bold', '&:hover': {
                                                backgroundColor: 'transparent',
                                                '& .MuiSvgIcon-root': {
                                                    color: '#D20F27',
                                                },
                                            },
                                        }}
                                    >
                                        Learn More
                                    </Button>
                                </Box>
                            </CardActions>
                        </Card>
                    </Grid>
                ))}
            </Grid>
        </Container>
    );
};

export default Favourites;
