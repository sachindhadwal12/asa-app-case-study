# NASA Astronomy Picture of the Day (APOD) App

This is a web application to browse NASA's Astronomy Picture of the Day (APOD), search for APODs by date, and add them to a personal list of favorites. Users can view details about each image and learn more about the picture. To add images to favorites or to search for specific APODs, users must first log in. If not registered, users must sign up.

## Features

- **Browse APODs**: View the daily Astronomy Picture of the Day.
- **Search**: Search for APODs by date.
- **View Details**: Learn more about each APOD, including its title, date, and description.
- **Favorites**: Add APODs to your favorites list for later viewing.
- **Authentication**: Users need to sign up and log in to search APODs or add to favorites.

## Prerequisites

Make sure you have the following installed:

- **Node.js**: v12.x or above
- **npm**: v6.x or above
- **npx**: Comes with npm 5.2+ and higher
- **Java**: JDK17 or above

## Installation

1. Clone the repository:

   ```bash
   git clone https://gitlab.stackroute.in/rajasekarsu/nasa-app-case-study.git

2. Navigate to the project directory:

   ```bash
   cd nasa-app-case-study/nasa-app

3. Install the necessary dependencies:
   
   ```bash
   npm install

4. Start the React development server:
   
   ```bash
   npm start

- The app will be available at http://localhost:3000.

## JSON Server

- This app uses a JSON server as a mock backend for handling user data and favorites. To start the JSON server:

1. Create a db.json file in the project root (if not already created):

   ```json
   {
    "users": [],
    "favourites": []
   }

1. Start the JSON server:

   ```bash
   npx json-server --watch db.json --port 5001

- The JSON server will be available at http://localhost:5001.


## User Guide

- **Registration and Login**: To access the search or add pictures to your favorites, you need to log in. If you're not registered, click on the Sign Up link and create an account. After registering, log in to unlock the full functionality of the app.
- **Browse APODs**: The home page displays NASA's Astronomy Picture of the Day. You can view details about each APOD by clicking on Learn More.
- **Search for APODs**: Once logged in, you can search for APODs by selecting a date from the search field and clicking Search.
- **Add to Favorites**: After logging in, you can click the Add to Favorites button on any APOD page to save it to your favorites list. You can view your favorites from the Favorites section.
- **Learn More**: Click on an APOD to view more information about it, including metadata like its title, copyright, date, and an explanation.
