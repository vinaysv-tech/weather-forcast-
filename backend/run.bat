@echo off
echo Compiling Java files...
javac -d target/classes -cp "src/main/java;lib/*;%CLASSPATH%" ^
src/main/java/com/weatherapp/WeatherApplication.java ^
src/main/java/com/weatherapp/config/DataInitializer.java ^
src/main/java/com/weatherapp/config/DatabaseConfig.java ^
src/main/java/com/weatherapp/controller/AdminController.java ^
src/main/java/com/weatherapp/controller/UserController.java ^
src/main/java/com/weatherapp/controller/WeatherController.java ^
src/main/java/com/weatherapp/model/User.java ^
src/main/java/com/weatherapp/model/UserActivity.java ^
src/main/java/com/weatherapp/repository/UserActivityRepository.java ^
src/main/java/com/weatherapp/repository/UserRepository.java ^
src/main/java/com/weatherapp/service/UserService.java

if %errorlevel% neq 0 (
    echo Error: Compilation failed
    exit /b %errorlevel%
)

echo Compilation successful!

echo Running the application...
java -cp "target/classes;lib/*;%CLASSPATH%" com.weatherapp.WeatherApplication

if %errorlevel% neq 0 (
    echo Error: Failed to start the application
    exit /b %errorlevel%
)

echo Application started successfully!
echo.
echo The application should now be accessible at http://localhost:8080
echo Make sure to configure your OpenWeatherMap API key in src/main/resources/application.properties