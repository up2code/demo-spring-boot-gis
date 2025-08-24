# Demo Spring Boot GIS

This project is a proof-of-concept (POC) demonstrating how to use Spring Boot with GIS (Geographic Information Systems) to find nearby locations. The locations are stored in a MySQL database.

## Technologies Used

*   **Java 21**
*   **Spring Boot 3**
*   **Spring Data JPA**
*   **Hibernate Spatial** for GIS support
*   **JTS Topology Suite** for geometric objects
*   **MySQL** for the database
*   **Lombok** to reduce boilerplate code
*   **Docker** and **Docker Compose** for containerization

## Getting Started

### Prerequisites

*   Docker and Docker Compose installed
*   Java 21 or higher
*   Maven

### Running the Application

1.  **Start the MySQL database using Docker Compose:**

    ```bash
    docker-compose up -d
    ```

    This will start a MySQL container and initialize the database with the data from the `docker/mysql/init` directory.

2.  **Run the Spring Boot application:**

    ```bash
    ./mvnw spring-boot:run
    ```

    The application will be running on `http://localhost:8080`.

## API Endpoints

### My Locations

*   **GET /api/v1/my-locations**

    Get all stored locations.

*   **POST /api/v1/my-locations**

    Create a new location.

    **Request Body:**

    ```json
    {
      "name": "My Home",
      "latitude": 13.7563,
      "longitude": 100.5018
    }
    ```

*   **DELETE /api/v1/my-locations/{id}**

    Delete a location by its ID.

### Tambons (Thai Sub-districts)

*   **GET /api/v1/tambons**

    Get all Tambons.

*   **GET /api/v1/tambons/nearby**

    Get nearby Tambons based on a given latitude, longitude, and distance.

    **Query Parameters:**

    *   `latitude` (double, required): The latitude of the center point.
    *   `longitude` (double, required): The longitude of the center point.
    *   `distance` (double, optional, default: 1000.0): The distance in meters.

    **Example Request:**

    ```
    http://localhost:8080/api/v1/tambons/nearby?latitude=13.7563&longitude=100.5018&distance=5000
    ```

## Database

The project uses a MySQL database to store the location data. The database is initialized with data from the `resources/tambon.csv` file, which contains a list of Tambons in Thailand.

The initialization scripts in `docker/mysql/init` perform the following actions:

1.  `01-init-my-locations.sql`: Creates the `my_locations` table.
2.  `02-init-tambon.sql`: Creates the `tambon` table.
3.  `03-init-tambon-data.sql`: Loads the data from `tambon.csv` into the `tambon` table.
4.  `04-alter-tambon.sql`: Adds a spatial index to the `tambon` table for efficient GIS queries.
