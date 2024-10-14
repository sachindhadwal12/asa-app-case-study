import { useState } from 'react';
import { fetchAPOD } from '../../services/api';
import { Container, TextField, Button, CircularProgress, Grid, Typography, Divider, Box } from '@mui/material';
import { LocalizationProvider } from '@mui/x-date-pickers';
import { AdapterDayjs } from '@mui/x-date-pickers/AdapterDayjs';
import { DatePicker } from '@mui/x-date-pickers/DatePicker';
import dayjs from 'dayjs';
import ViewImage from './ViewImage';
import { toast } from 'react-toastify';
import 'react-toastify/dist/ReactToastify.css';
import { useNavigate } from 'react-router-dom';
import { handleUnauthorizedResponse, ToastConfig } from '../../utils/utils';

const Search = () => {
  const [selectedDate, setSelectedDate] = useState(null);
  const [apod, setApod] = useState(null);
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();

  const handleDateChange = (newDate) => {
    setSelectedDate(dayjs(newDate));
  };

  const handleSearch = async () => {
    setApod(null);
    if (!selectedDate) {
      toast.error('Please select a date.');
      return;
    }

    const currentDate = dayjs();
    if (!selectedDate.isBefore(currentDate, 'day')) {
      toast.error('The selected date must be before today.');
      return;
    }

    setLoading(true);
    try {
      const formattedDate = selectedDate.format('YYYY-MM-DD');
      const response = await fetchAPOD(formattedDate);
      if (response.success) {
        setApod(response.data);
      } else {
        handleUnauthorizedResponse(response, navigate);
      }
    } catch (error) {
      console.error('Error fetching APOD:', error);
      toast.error('Error fetching the Astronomy Picture of the Day.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <>
      <Container sx={{ textAlign: 'center', mt: 2 }}>
        <Typography variant="h5" gutterBottom>
          Search for Astronomy Picture of the Day
        </Typography>
        <Divider sx={{ m: 2 }} />
        <Grid container spacing={2} justifyContent="center" alignItems="center">
          <LocalizationProvider dateAdapter={AdapterDayjs}>
            <Grid item>
              <DatePicker
                label="Enter Date"
                value={selectedDate}
                onChange={handleDateChange}
                inputFormat="MM-DD-YYYY"
                maxDate={dayjs().subtract(1, 'day')}
                renderInput={(params) => (
                  <TextField {...params} placeholder="MM-DD-YYYY" />
                )}
              />
            </Grid>
          </LocalizationProvider>
          <Grid item>
            <Button
              variant="contained"
              color="primary"
              onClick={handleSearch}
              sx={{ height: '100%' }}
            >
              Search
            </Button>
          </Grid>
        </Grid>
      </Container>

      {loading ? (
        <Box
          sx={{
            display: 'flex',
            justifyContent: 'center',
            alignItems: 'center',
            height: '20vh',  
            mt: 2, 
          }}
        >
          <CircularProgress />
        </Box>
      ) : (
        apod && (
          <ViewImage apod={apod} />
        )
      )}

      <ToastConfig />
    </>
  );
};

export default Search;
