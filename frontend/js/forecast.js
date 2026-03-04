// Forecast functionality
let forecastChart = null;

// Function to fetch 5-day forecast data from backend
async function fetchForecastData(city) {
    try {
        // Updated to match the server endpoint
        const response = await fetch(`/api/forecast?city=${encodeURIComponent(city)}`);
        
        if (response.ok) {
            const forecastData = await response.json();
            displayForecastData(forecastData);
        } else {
            const errorData = await response.json();
            console.error('Forecast error:', errorData.error || 'Failed to fetch forecast data');
            // Display error in the forecast section
            const forecastContainer = document.getElementById('forecastCardsContainer');
            if (forecastContainer) {
                forecastContainer.innerHTML = `<p class="error">Error: ${errorData.error || 'Failed to fetch forecast data'}</p>`;
            }
        }
    } catch (error) {
        console.error('Error fetching forecast data:', error);
        // Display error in the forecast section
        const forecastContainer = document.getElementById('forecastCardsContainer');
        if (forecastContainer) {
            forecastContainer.innerHTML = `<p class="error">Error: An error occurred while fetching forecast data</p>`;
        }
    }
}

// Function to display forecast data
function displayForecastData(data) {
    if (!data || !data.list) {
        console.error('Invalid forecast data received');
        return;
    }
    
    // Prepare data for the chart
    const dates = data.list.map(item => item.day);
    const minTemps = data.list.map(item => item.temp.min);
    const maxTemps = data.list.map(item => item.temp.max);
    const humidity = data.list.map(item => item.humidity);
    
    // Create or update the chart
    createForecastChart(dates, minTemps, maxTemps, humidity);
    
    // Display forecast cards
    displayForecastCards(data.list);
}

// Function to create the forecast chart
function createForecastChart(dates, minTemps, maxTemps, humidity) {
    const chartElement = document.getElementById('weatherChart');
    if (!chartElement) {
        console.error('Chart element not found');
        return;
    }
    
    const ctx = chartElement.getContext('2d');
    
    // Destroy existing chart if it exists
    if (forecastChart) {
        forecastChart.destroy();
    }
    
    // Create the chart
    forecastChart = new Chart(ctx, {
        type: 'line',
        data: {
            labels: dates,
            datasets: [
                {
                    label: 'Min Temperature (°C)',
                    data: minTemps,
                    borderColor: 'rgb(54, 162, 235)',
                    backgroundColor: 'rgba(54, 162, 235, 0.2)',
                    yAxisID: 'y',
                    tension: 0.3
                },
                {
                    label: 'Max Temperature (°C)',
                    data: maxTemps,
                    borderColor: 'rgb(255, 99, 132)',
                    backgroundColor: 'rgba(255, 99, 132, 0.2)',
                    yAxisID: 'y',
                    tension: 0.3
                },
                {
                    label: 'Humidity (%)',
                    data: humidity,
                    borderColor: 'rgb(75, 192, 192)',
                    backgroundColor: 'rgba(75, 192, 192, 0.2)',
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

// Function to display forecast cards
function displayForecastCards(forecastList) {
    const container = document.getElementById('forecastCardsContainer');
    
    if (!container) {
        console.error('Forecast cards container not found');
        return;
    }
    
    // Clear existing cards
    container.innerHTML = '';
    
    // Create cards for each day
    forecastList.forEach(day => {
        const card = document.createElement('div');
        card.className = 'forecast-card';
        
        card.innerHTML = `
            <h4>${day.day}</h4>
            <p class="temperature-range">${day.temp.min}°C / ${day.temp.max}°C</p>
            <p>Humidity: ${day.humidity}%</p>
            <p>Weather: ${day.weather.main}</p>
            <p>Description: ${day.weather.description}</p>
        `;
        
        container.appendChild(card);
    });
}