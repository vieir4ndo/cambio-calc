# CambioCalc – Estimador de Cambio con Autenticación, Persistencia y Servicios Externos

## 1. Nombre de la aplicación

**CambioCalc – Estimador de Cambio con Autenticación, Persistencia y Servicios Externos**

## 2. Descripción general

CambioCalc es una aplicación Android cuyo objetivo es facilitar la estimación de cambio entre diferentes divisas. El usuario puede consultar tipos de cambio en tiempo real, introducir valores de tasas y obtener el importe final estimado para realizar una transferencia internacional o un cambio de moneda.

El proyecto se ha desarrollado para cumplir los requisitos del ejercicio relacionados con:

* Autenticación de usuarios mediante Firebase Authentication.
* Conexión con un servicio API externo para obtener información actualizada.
* Persistencia de datos locales mediante ROOM.
* Persistencia en la nube mediante Firebase Realtime Database.

## 3. Funcionalidades implementadas

### 3.1 Autenticación (Firebase Authentication)

* Registro e inicio de sesión mediante correo electrónico y contraseña, Google o Apple.

### 3.2 Conexión a un servicio API externo

* Para obtener el tipo de cambio actual se utiliza **Awesome API**, un servicio público gratuito.
* Ejemplo de endpoint: `https://economia.awesomeapi.com.br/json/last/EUR-BRL`
* La conexión se implementa mediante **Retrofit**, siguiendo las recomendaciones del enunciado.

### 3.3 Cálculo del cambio

El usuario puede:

* Seleccionar moneda de origen y destino.
* Introducir el valor deseado.
* Aplicar tasas.
* Ver el cálculo con desglose:
    * Valor de cambio actual
    * Valor neto convertido
    * Total de tasas aplicadas

### 3.4 Persistencia de datos

Cada consulta realizada se almacena en **Firebase Realtime Database** y puede ser consultada posteriormente en el historial de cambios. Entre los datos persistidos están:

* Identificador único de cada registro
* Monedas seleccionadas
* Valor de cambio
* Variación en el cambio
* Fecha y hora del cambio

Localmente, se almacena un caché de la última consulta mediante **ROOM**, con lo cual se pueden realizar los cálculos de cambio incluso sin conexión.

## 4. Tecnologías utilizadas

* Java
* Android Studio
* Firebase Authentication
* FirebaseUI Auth
* Firebase Realtime Database
* Retrofit + Gson Converter
* LiveData y ViewModel
* ROOM

## 5. Capturas de pantalla

Incluye:

* Pantalla de autenticación (FirebaseUI)
* Pantalla principal de cálculo
* Menú de opciones (kebab)
* Historial de cambios

![Captura de pantalla 1](screenshots/login.png)
![Captura de pantalla 2](screenshots/main.png)
![Captura de pantalla 3](screenshots/menu.png)
![Captura de pantalla 4](screenshots/history.png)
@
## 6. Vídeo demostrativo

El vídeo mostrando el uso completo de la aplicación está disponible en:

https://drive.google.com/file/d/1UlqFIQJcOCpAdX2tCl0DhXFQaaU6QMnQ/view?usp=sharing

## 7. Observaciones adicionales

* La aplicación posee traducción a español, inglés y portugués.
