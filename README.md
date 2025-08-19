 # DBDEF-API

API Rest to define a relational data model and generate its SQL, Liquibase and Java code.


## Libraries

  * spring-boot-starter-web
  * spring-boot-starter-data-jpa
  * spring-boot-starter-validation
  * spring-boot-starter-aop
  * spring-boot-starter-hateoas
  * spring-boot-starter-security
  * springdoc-openapi-starter-webmvc-ui
  * lombok


## Tools

  * Visual Studio Code
  * Maven
  * Docker Desktop
  * PostgreSQL
  * Liquibase
  * Keycloak
  * Testcontainers


## Installation

  * Clone this repository 
  * Make sure you are using JDK 21, Maven 3.x and Docker Desktop
  * You can build the project and run the tests by running ```mvn clean package```
  * Create the Docker container by running ```docker-compose up -d```


## Usage

  * Access swagger-ui with the following link: ```http://localhost:8080/swagger-ui/index.html```
  * Press the ```Authorize``` button:
    * username: admin
    * password: 123456
  * Access different services to consult/create/modify applications, tables, columns, etc.
  * Access the "Source" service by specifying the table and the desired language (SQL, Liquibase, Java) to obtain the source code in that language.


## Roadmap

  * Generate the java code (entities, dtos, repositories, services, controllers, tests)


## Developers

Carlos Meco (cmecos@gmail.com)


## Contributing

Pull requests are welcome. For major changes, please open an issue first
to discuss what you would like to change.

Please make sure to update tests as appropriate.


## License

[MIT](https://choosealicense.com/licenses/mit/)
