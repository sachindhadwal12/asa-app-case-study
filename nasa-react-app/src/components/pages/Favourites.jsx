import { useEffect, useState, useRef } from 'react';
import { fetchFavourites, deleteFavorite } from '../../services/api';
import { Box, Container, Grid, Button, Card, CardMedia, CardContent, Typography, CardActions } from '@mui/material';
import { useNavigate } from 'react-router-dom';
import ArrowCircleRightOutlinedIcon from '@mui/icons-material/ArrowCircleRightOutlined';
import DeleteIcon from '@mui/icons-material/Delete';
import { toast } from 'react-toastify';
import 'react-toastify/dist/ReactToastify.css';
import { handleUnauthorizedResponse, handleToastNotification, ToastConfig } from '../../utils/utils';

const Favourites = () => {
    const navigate = useNavigate();
    const [favourites, setFavourites] = useState([]);
    const hasFetched = useRef(false);

    useEffect(() => {
        const getFavourites = async () => {
            try {
                const response = await fetchFavourites();
                if (response.success) {
                    setFavourites(response.data);
                } else {
                    if (response.status === 401 || response.status === 403) {
                        handleUnauthorizedResponse(response, navigate);
                    } else {
                        toast.error(response.message || "An error occurred. Please try again later.");
                    }
                }
            } catch (error) {
                console.error('Error fetching favourites:', error);
                toast.error('Error fetching your favourites. Please try again later.');
            }
        };

        if (!hasFetched.current) {
            getFavourites();
            hasFetched.current = true;
        }
    }, [navigate]);

    const handleDelete = async (id) => {
        try {
            const response = await deleteFavorite(id);
            handleToastNotification(response, 'Favourite removed successfully.', 'Error removing favourite.');
            if (response.success) setFavourites(favourites.filter((fav) => fav.id !== id));
            else handleUnauthorizedResponse(response, navigate);
        } catch (error) {
            console.error('Error deleting favourite:', error);
            toast.error('Error deleting the favourite. Please try again.');
        }
    };

    return (
        <>
            <Container sx={{
                maxWidth: {
                    xs: '500px',
                    sm: '500px',
                    md: '1100px',
                },
            }}>
                <h1>Favourites</h1>
                <Grid container spacing={3}>
                    {favourites.map((favorite) => (
                        <Grid item xs={12} md={6} key={favorite.id}>
                            <Card sx={{ maxWidth: '500px' }}>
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
                                                textTransform: 'none',
                                                fontWeight: 'bold',
                                                '&:hover': {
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
                                                textTransform: 'none',
                                                fontWeight: 'bold',
                                                '&:hover': {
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
            <ToastConfig />
        </>
    );
};

export default Favourites;
