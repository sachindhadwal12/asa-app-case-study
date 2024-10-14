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
- **Kafka**: kafka_2.13-3.8.0 or above

## Installation

1. Clone the repository:

   ```bash
   git clone https://gitlab.stackroute.in/rajasekarsu/nasa-app-case-study.git

2. Navigate to the project directory:

   ```bash
   cd nasa-app-case-study

3. Build all services using maven:
   
   ```bash
   mvn clean install

4. Go to your kafka_2.13-3.8.0 folder where it is installed & Run the following commands in order to start all Kafka services:
   
   ```bash
   bin/zookeeper-server-start.sh config/zookeeper.properties
   bin/kafka-server-start.sh config/server.properties

5. Run the services in below order:
   
   ```bash
   cd eureka-server;mvn spring-boot:run
   cd ../config-server;mvn spring-boot:run
   cd ../api-gateway;mvn spring-boot:run
   cd ../authentication-service;mvn spring-boot:run
   cd ../user-profile-service;mvn spring-boot:run
   cd ../wishlist-service;mvn spring-boot:run
   cd ../config-server;mvn spring-boot:run

- The api-gateway will be available at http://localhost:8080.

## API Details

- All the request are passing through api-gateway. Below are few end-points:

1. Register user account (Method: POST, URL: http://localhost:8080/api/user/register)

   ```json
   {
    "firstName": "Test Name",
    "lastName": "Test Last Name",
    "email": "test@email.com",
    "password": "test@password"
   }

2. Login (Method: POST, URL: http://localhost:8080/api/auth/login)

   ```json
   {
    "email": "test@email.com",
    "password": "test@password"
   }

3. Get APOD (Method: GET, URL: http://localhost:8080/api/apod?date=2024-10-01, Authorization: Bearer Token)

4. Add APOD to wish list (Method: POST, URL: http://localhost:8080/api/wishlist, Authorization: Bearer Token)

   ```json
   {
        "date": "2024-10-01",
        "explanation": "How far can black hole jets extend? A new record was found just recently with the discovery of a 23-million light-year long jet pair from a black hole active billions of years ago.  Dubbed Porphyrion for a mythological Greek giant, the impressive jets were created by a type of black hole that does not usually create long jets -- one that is busy creating radiation from infalling gas. The featured animated video depicts what it might look like to circle around this powerful black hole system.  Porphyrion is shown as a fast stream of energetic particles, and the bright areas are where these particles are impacting surrounding gas. The discovery was made using data from the Keck and Mayall  (DESI) optical observatories as well as LOFAR and the Giant Metrewave Radio Telescope.  The existence of these jets demonstrates that black holes can affect not only their home galaxies but far out into the surrounding universe.   Your Sky Surprise: What picture did APOD feature on your birthday? (post 1995)",
        "hdurl": null,
        "media_type": "video",
        "service_version": "v1",
        "title": "Porphyrion: The Longest Known Black Hole Jets",
        "url": "https://www.youtube.com/embed/ExGvwNuKyMc?rel=0"
    }

5. Get wish list (Method: GET, URL: http://localhost:8080/api/wishlist, Authorization: Bearer Token)

6. Delete APOD from wish list (Method: DELETE, URL: http://localhost:8080/api/wishlist/{id}, Authorization: Bearer Token)


## Installation - UI

1. Navigate to the project directory:

   ```bash
   cd ../nasa-react-app

2. Install the necessary dependencies:
   
   ```bash
   npm install

3. Start the React development server:
   
   ```bash
   npm start

- The app will be available at http://localhost:3000.

## User Guide

- **Registration and Login**: To access the search or add pictures to your favorites, you need to log in. If you're not registered, click on the Sign Up link and create an account. After registering, log in to unlock the full functionality of the app.
- **Browse APODs**: The home page displays NASA's Astronomy Picture of the Day. You can view details about each APOD by clicking on Learn More.
- **Search for APODs**: Once logged in, you can search for APODs by selecting a date from the search field and clicking Search.
- **Add to Favorites**: After logging in, you can click the Add to Favorites button on any APOD page to save it to your favorites list. You can view your favorites from the Favorites section.
- **Learn More**: Click on an APOD to view more information about it, including metadata like its title, copyright, date, and an explanation.
