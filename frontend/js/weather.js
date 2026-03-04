// Weather functionality
let weatherChart = null;

document.addEventListener('DOMContentLoaded', function() {
    // Handle weather form submission
    const weatherForm = document.getElementById('weatherForm');
    if (weatherForm) {
        weatherForm.addEventListener('submit', function(e) {
            e.preventDefault();
            const city = document.getElementById('city').value;
            
            if (city) {
                fetchWeatherData(city);
                // Call forecast data function
                if (typeof displayForecastChart === 'function') {
                    displayForecastChart();
                }
            } else {
                alert('Please enter a city name.');
            }
        });
    }
});

// Function to fetch weather data from backend
async function fetchWeatherData(city) {
    try {
        // Updated to match the server endpoint
        const response = await fetch(`/api/weather?city=${encodeURIComponent(city)}`);
        
        if (response.ok) {
            const weatherData = await response.json();
            displayWeatherData(weatherData);
        } else {
            const errorData = await response.json();
            displayError(`Server error (${response.status}): ${errorData.error || 'Failed to fetch weather data'}`);
        }
    } catch (error) {
        console.error('Error fetching weather data:', error);
        displayError(`Network error: ${error.message}. Please make sure the backend server is running.`);
    }
}

// Function to display weather data
function displayWeatherData(data) {
    const weatherResult = document.getElementById('currentWeather');
    
    if (data && data.name) {
        const weatherHTML = `
            <div class="weather-info">
                <div class="weather-card">
                    <h3>${data.name}, ${data.sys.country}</h3>
                    <p>Temperature: ${data.main.temp}°C</p>
                    <p>Feels like: ${data.main.feels_like}°C</p>
                    <p>Weather: ${data.weather[0].main}</p>
                    <p>Description: ${data.weather[0].description}</p>
                </div>
                <div class="weather-card">
                    <h3>Additional Information</h3>
                    <p>Humidity: ${data.main.humidity}%</p>
                    <p>Pressure: ${data.main.pressure} hPa</p>
                    <p>Wind Speed: ${data.wind.speed} m/s</p>
                    <p>Visibility: ${data.visibility / 1000} km</p>
                </div>
            </div>
        `;
        
        weatherResult.innerHTML = weatherHTML;
    } else {
        displayError('Invalid weather data received');
    }
}

// Function to display error messages
function displayError(message) {
    const weatherResult = document.getElementById('currentWeather');
    weatherResult.innerHTML = `<p class="error">Error: ${message}</p>`;
}

// Function to display the 5-day forecast chart
function displayForecastChart() {
    const ctx = document.getElementById('weatherChart').getContext('2d');
    
    // Destroy existing chart if it exists
    if (weatherChart) {
        weatherChart.destroy();
    }
    
    // Generate mock 5-day forecast data
    const dates = [];
    const temperatures = [];
    const humidity = [];
    
    const today = new Date();
    for (let i = 0; i < 5; i++) {
        const date = new Date();
        date.setDate(today.getDate() + i);
        dates.push(date.toLocaleDateString('en-US', { weekday: 'short' }));
        
        // Generate mock temperature data
        temperatures.push(Math.floor(Math.random() * 30) + 10); // 10-40°C
        humidity.push(Math.floor(Math.random() * 50) + 30); // 30-80%
    }
    
    // Create the chart
    weatherChart = new Chart(ctx, {
        type: 'line',
        data: {
            labels: dates,
            datasets: [
                {
                    label: 'Temperature (°C)',
                    data: temperatures,
                    borderColor: 'rgb(255, 99, 132)',
                    backgroundColor: 'rgba(255, 99, 132, 0.2)',
                    yAxisID: 'y',
                    tension: 0.3
                },
                {
                    label: 'Humidity (%)',
                    data: humidity,
                    borderColor: 'rgb(54, 162, 235)',
                    backgroundColor: 'rgba(54, 162, 235, 0.2)',
                    yAxisID: 'y1',
                    tension: 0.3
                }
            ]
        },
        options: {
            responsive: true,
            interaction: {
                mode: 'index',
                intersect: false,
            },
            stacked: false,
            scales: {
                y: {
                    type: 'linear',
                    display: true,
                    position: 'left',
                    title: {
                        display: true,
                        text: 'Temperature (°C)'
                    }
                },
                y1: {
                    type: 'linear',
                    display: true,
                    position: 'right',
                    title: {
                        display: true,
                        text: 'Humidity (%)'
                    },
                    grid: {
                        drawOnChartArea: false,
                    },
                },
            }
        }
    });
}