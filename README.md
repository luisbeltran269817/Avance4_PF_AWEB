# *Backend - avance 4 (parte 1) del proyecto final de aplicaciones web*

# Requisitos previos para la instalación
1. Java 21 o superior.
2. Se recomienda instalar el IDE de Intellij Idea, ya que en este fue desarrollado este avance
3. Servicio de mysql y mysql workbench instalado para tener y gestionar la base de datos
4. Postman para hacer peticiones a la api

# Pasos de configuración
Incluir lo siguiente en application.properties:
spring.application.name=ProyectoFinalAplicacionesWeb

spring.datasource.url=jdbc:mysql://localhost:3306/gamerhubDB?serverTimezone=UTC&createDatabaseIfNotExist=true
spring.datasource.username= (poner tu usuario)
spring.datasource.password= (poner tu contraseña)

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update

jwt.secret= (inventate una clave secreta para generar tokens de al menos 32 caracteres)
jwt.expiration=86400000

# Instrucciones para ejecutar
1. Instalar el proyecto y abrirlo
2. Asegurarse de haber incluido le mencionado anteriormente en application.properties y verificar que el servicio de mysql esta activo
3. Correr la clase main "Avance4AwebApplication"
4. Hacer las peticiones desde postman a http://localhost:8080/...

# Credenciales de prueba
En este caso, puedes registrar tu propia cuenta e iniciar sesión porque es para clientes.

NOTA IMPORTANTE: algunas peticiones requieren verificar una sesion activa, para eso inicia sesion con una cuenta previamente registrada, te devolverá el token. Copialo y pégalo de la siguiente manera en la etiqueta "Authorization" de los headers: "Bearer (pega el token sin parentesis)"

# Tecnologias utilizadas
Springboot, JWT, jdbc, mysql

# Estructura general del proyecto
config: tiene una clase para definir configuraciones de seguridad, encriptado de contraseña

controller: controladores que atienden peticiones http según la ruta

dto: objetos de transferencia de datos

exception: manejador de excepciones y clases de excepcion

model: las clases, o tablas de base de datos. Se convierten en dto para moverse entre capas y mostrar

repository: interfaces para acceso a BD que extienden de JpaRepository

security: la clase de filtros de jwt

service: servicios, clases con logica de negocio que llaman a repository y son llamadas por los controller
