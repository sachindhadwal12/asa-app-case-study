import { ToastContainer, toast } from 'react-toastify';
import { addToFavourites } from '../services/api';
import { isLoggedIn as checkIsLoggedIn } from '../services/api';
import 'react-toastify/dist/ReactToastify.css';

// Handles unauthorized errors and navigates to sign-in
export const handleUnauthorizedResponse = (response, navigate) => {
  if (response.status === 401 || response.status === 403) {
    localStorage.removeItem('token');
    toast.error(response.message || 'Session expired. Please sign in again.');
    setTimeout(() => navigate('/signin'), 2000);
  }
};

// Shows toast notifications
export const handleToastNotification = (response, successMessage, errorMessage) => {
  if (response.success) {
    toast.success(successMessage || response.message);
  } else {
    toast.error(errorMessage || response.message);
  }
};

// Handles adding to favourites with login check and toast notifications
export const handleAddToFavourites = async (jsonData, navigate) => {
  const isLoggedIn = checkIsLoggedIn(); // Check login state
  try {
    if (!isLoggedIn) {
      navigate('/signin');
      return;
    }

    const response = await addToFavourites(jsonData);

    if (response.success) {
      toast.success('Added to favourites successfully!');
    } else {
      toast.error(response.message || 'Session expired. Please sign in again.');
      if (response.status === 401 || response.status === 403) {
        localStorage.removeItem('token');
        setTimeout(() => navigate('/signin'), 2000);
      }
    }
  } catch (error) {
    console.error('Error adding to favourites:', error);
    toast.error('There was an error adding this APOD to favourites. Please try again.', {
      style: { backgroundColor: '#f44336', color: '#fff' },
    });
  }
};

// ToastContainer configuration to be reused across components
export const ToastConfig = () => (
  <ToastContainer
    position="top-right"
    autoClose={3000} // Toast disappears after 3 seconds
    hideProgressBar={false}
    closeOnClick
    pauseOnHover
    draggable
    theme="colored"
    style={{ top: '100px' }} // Adds top margin
  />
);
