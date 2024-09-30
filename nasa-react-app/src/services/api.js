import axios from 'axios';

// const NASA_API_KEY = 'dHgXXTE0In50GPqcJEk2ROfvtJxpRM241C2igE2B';
const NASA_API_KEY = '77g2BvJPcmMeghQqD4mwCgWF96oVvsxRlf0HQoAJ';
const NASA_BASE_URL = 'https://api.nasa.gov/planetary/apod';
const JSON_SERVER_BASE_URL = 'http://localhost:5001';

export const isLoggedIn = () => {
    return localStorage.getItem('isLoggedIn') === 'true';
};

export const fetchAPOD = (date) => {
    const url = date
        ? `${NASA_BASE_URL}?api_key=${NASA_API_KEY}&date=${date}`
        : `${NASA_BASE_URL}?api_key=${NASA_API_KEY}`;
    return axios.get(url);
};

export const registerUser = async (user) => {
    try {
        // Check if the email already exists
        //console.log(user);
        const existingUsers = await axios.get(`${JSON_SERVER_BASE_URL}/users?email=${user.email}`);
        if (existingUsers.data.length > 0) {
            return {
                success: false,
                message: "This email/username is already present.",
            };
        }
        // Post the new user data
        await axios.post(`${JSON_SERVER_BASE_URL}/users`, user);
        return {
            success: true,
            message: "User registered successfully.",
        };
    } catch (error) {
        console.error("Error while registering user:", error);
        return {
            success: false,
            message: "Unable to register user.",
        };
    }
};


/*export const loginUser = (email, password) => {
    return axios.get(`${JSON_SERVER_BASE_URL}/users?email=${email}&password=${password}`);
};*/

export const loginUser = (email, password) => {
    return axios.get(`${JSON_SERVER_BASE_URL}/users?email=${email}`).then(response => {
        //console.log(response.data);
        const user = response.data.find(user => user.password === password);
        if (user) {
            return {
                success: true,
                message: "Login successful.",
                user: user
            };
        } else {
            return {
                success: false,
                message: "Invalid email or password."
            };
        }
    }).catch(error => {
        console.error("Error while logging in user:", error);
        return {
            success: false,
            message: "Unable to login user."
        };
    });
};

export const fetchFavourites = () => {
    return axios.get(`${JSON_SERVER_BASE_URL}/favourites`);
};

export const addToFavourites = async (apod) => {
    try {
        const response = await axios.get(`${JSON_SERVER_BASE_URL}/favourites`);
        const favourites = response.data;
        const isAlreadyFavorite = favourites.some(fav => fav.url === apod.url);

        if (isAlreadyFavorite) {
            return {
                success: false,
                message: "This APOD is already in your favourites.",
            };
        } else {
            await axios.post(`${JSON_SERVER_BASE_URL}/favourites`, apod);
            return {
                success: true,
                message: "APOD added to favourites successfully.",
            };
        }
    } catch (error) {
        console.error("Error adding to favourites:", error);
        return {
            success: false,
            message: "There was an error adding the APOD to favourites.",
        };
    }
};

export const deleteFavorite = (id) => {
    return axios.delete(`${JSON_SERVER_BASE_URL}/favourites/${id}`);
};

export const getContent = (id) => {
    return axios.get(`${JSON_SERVER_BASE_URL}/contents/${id}`);
};
