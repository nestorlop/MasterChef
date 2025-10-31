# 🍳 Master Chef Celebrity API

## 📋 Descripción
API REST para gestión de recetas del programa Master Chef Celebrity desarrollada con Spring Boot y MongoDB. Con este Api buscamos gestionar y controlar todas las recetas de Master chef mediante Multiples CRUDS

## 🛠️ Tecnologías
- Java 17 + Spring Boot 3.3.3
- MongoDB Atlas
- Maven + JUnit 5
- Swagger/OpenAPI 3.0
- GitHub Actions CI/CD
- Azure App Service

## 📚 Endpoints principales
- `POST /api/recipes/viewer` - Receta de televidente
- `POST /api/recipes/participant` - Receta de participante
- `POST /api/recipes/chef` - Receta de chef
- `GET /api/recipes/ingrediente/{ingrediente}` - Buscar por ingrediente
- `GET /api/recipes/temporada/{temporada}` - Recetas por temporada
Estos son los Endpoints necesarios basandose en lo pedido por el taller. 
## 🧪 Pruebas
Con JACOCO se alcanzo una cobertura del 93% como se observa en la siguiente imagen. 

![alt text](image.png)

## Estructura
Para este proyecto las carpetas se dividieron en Controller, el cual solo es uno, tambien se creo la clase con las principales excepciones pensada, el respectivo mapper, repositorio y los dtos. Para los dtos se decidio implementar dos de Response el de la receta y uno para cuando hallan errores, por parte de los request se implemento solo uno. Ademas se implemento una enumeracion para el tipo de chef y el repositorio.
Para azure se creo el pipeline aunque no resulto muy funcional por lo que tuve que ir desde azure y ahi crear todo y vincularlo a git hub, adicionalmente ahi tambien se puso la base de datos la cual primero cree en Mongo bajo el usuario nestorlop2110 