# Microdemo Using RabbitMQ

Spring Boot microservices demo built around RabbitMQ, MySQL, and MongoDB.

## Services

- `UserAuthenticationService` handles user registration, login, token generation, and the MySQL-backed user store.
- `UserProductService` manages product data in MongoDB and consumes shared user messages from RabbitMQ.

## Prerequisites

- Java 11
- Maven Wrapper
- MySQL
- MongoDB
- RabbitMQ

## Configuration

The app now reads sensitive values from environment variables instead of hardcoding them in source control.

Copy [`.env.example`](.env.example) to `.env` or export the variables in your shell/IDE before running the services.

Environment variables:

- `MYSQL_URL` for the auth service datasource URL
- `MYSQL_USERNAME` for the auth service database user
- `MYSQL_PASSWORD` for the auth service database password
- `MONGO_URI` for the product service MongoDB URI
- `MONGO_DATABASE` for the product service database name
- `RABBITMQ_HOST` for the RabbitMQ host
- `RABBITMQ_PORT` for the RabbitMQ port
- `RABBITMQ_USERNAME` for the RabbitMQ user
- `RABBITMQ_PASSWORD` for the RabbitMQ password
- `JWT_SECRET` for the shared JWT signing secret

## Run Locally

1. Start MySQL, MongoDB, and RabbitMQ.
2. Set the environment variables listed above.
3. Build from the root with `./mvnw clean install`.
4. Run the services separately:
	- `./mvnw -pl UserAuthenticationService spring-boot:run`
	- `./mvnw -pl UserProductService spring-boot:run`

On Windows, use `mvnw.cmd` instead of `./mvnw`.

## API Endpoints

### UserAuthenticationService

- `POST /api/v1/register`
- `POST /api/v1/login`
- `GET /api/v1/userdata/v1/users`
- `DELETE /api/v1/userdata/v1/{userId}`

### UserProductService

- `POST /userproductservice/v1/register/`
- `POST /userproductservice/v1/common`
- `PUT /userproductservice/v1/user/addProduct/{userId}`
- `GET /userproductservice/v1/user/products/`
- `DELETE /userproductservice/v1/user/product/{userId}/{productId}`

## Notes

- `.gitignore` excludes local `.env` files and build output.
- The JWT signing key is now configured through `JWT_SECRET` so it does not live in the repository.

