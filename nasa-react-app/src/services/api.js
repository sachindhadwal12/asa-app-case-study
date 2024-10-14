import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';
const getToken = () => localStorage.getItem('token');

// Utility function to set the Authorization header
const getAuthHeaders = () => {
    const token = getToken();
    if (!token) {
        return null;
    }
    return {
        Authorization: `Bearer ${token}`,
    };
};

// Utility function for handling API errors
const handleApiError = (error, defaultMessage) => {
    console.error(error);
    if (error.response) {
        const { status, data } = error.response;
        return {
            success: false,
            status: status,
            message: data.message || defaultMessage,
        };
    }
    return {
        success: false,
        status: 500,
        message: "An error occurred. Please try again later.",
    };
};

export const isLoggedIn = () => !!getToken();

export const fetchAPOD = async (date) => {
    const headers = getAuthHeaders();
    if (!headers) {
        return { success: false, status: 403, message: "Token not found" };
    }

    const url = date
        ? `${API_BASE_URL}/apod?date=${date}`
        : `${API_BASE_URL}/apod`;

    try {
        const response = await axios.get(url, { headers });
        if (response.status === 200 && response.data) {
            const { data, message } = response.data;
            return {
                success: true,
                data: data,
                message: message || "Successfully retrieved data!",
            };
        }
    } catch (error) {
        return handleApiError(error, "Internal Server Error. Unable to fetch APOD.");
    }
};

export const registerUser = async (user) => {
    try {
        const response = await axios.post(`${API_BASE_URL}/user/register`, user);
        if (response.status === 201) {
            return {
                success: true,
                message: response.data.message || "User registered successfully.",
            };
        }
    } catch (error) {
        return handleApiError(error, "Unable to register user. Please try again later.");
    }
};

export const loginUser = async (email, password) => {
    try {
        const response = await axios.post(`${API_BASE_URL}/auth/login`, { email, password });
        if (response.status === 200 && response.data) {
            const { data, message } = response.data;
            localStorage.setItem('token', data);
            return {
                success: true,
                message: message || "Login successful",
                token: data,
            };
        }
    } catch (error) {
        return handleApiError(error, "Unable to login user. Please try again later.");
    }
};

export const fetchFavourites = async () => {
    const headers = getAuthHeaders();
    if (!headers) {
        return { success: false, status: 403, message: "Token not found" };
    }

    try {
        const response = await axios.get(`${API_BASE_URL}/wishlist`, { headers });
        if (response.status === 200 && response.data) {
            const { data, message } = response.data;
            return {
                success: true,
                data: data,
                message: message || "Successfully retrieved favourites.",
            };
        }
    } catch (error) {
        return handleApiError(error, "Unable to fetch favourites.");
    }
};

export const addToFavourites = async (apod) => {
    const headers = getAuthHeaders();
    if (!headers) {
        return { success: false, message: "Unauthorized. Please login." };
    }

    try {
        const response = await axios.post(`${API_BASE_URL}/wishlist`, apod, { headers });
        if (response.status === 201 && response.data) {
            return {
                success: true,
                message: response.data.message || "APOD added to favourites successfully.",
            };
        }
    } catch (error) {
        return handleApiError(error, "There was an error adding the APOD to favourites.");
    }
};

export const deleteFavorite = async (id) => {
    const headers = getAuthHeaders();
    if (!headers) {
        return { success: false, status: 403, message: "Token not found" };
    }

    try {
        const response = await axios.delete(`${API_BASE_URL}/wishlist/${id}`, { headers });
        if (response.status === 200) {
            return {
                success: true,
                message: response.data.message || "Successfully deleted favourite.",
            };
        }
    } catch (error) {
        return handleApiError(error, "Unable to delete favourite.");
    }
};
