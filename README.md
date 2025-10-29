# API Test
```bash
curl -XGET -H "Content-type: application/json" 'http://localhost:8080/weather-forecasts?zipCode=30160000'
```

# Design
The project follows the design patterns suggested by Clean Architecture or Hexagonal architecture, isolating the core of the application of the infrastructure, providing interfaces via boundaries to retrieve data from an outsource (in this case, a HTTP Rest call). The infrastructure layer is allowed to know about the core layer, but the contrary is not valid.

# Application class
The application class defines the algorithm of the program. It basically uses specialized services to complete its steps.

# Naming
The naming of the classes follows a pattern that makes easier to create classes with single responsability, with only one method 'execute' that does what is described on the name of the class. It can by a bit unusual at first, since 'Clean Code' suggests to use nouns for naming classes, but this is the pattern adopted in this project.