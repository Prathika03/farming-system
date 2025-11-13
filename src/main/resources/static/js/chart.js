// Chart.js implementation for Dairy Farming System
class DairyCharts {
    constructor() {
        this.charts = {};
        this.colors = {
            primary: 'rgb(44, 90, 160)',
            success: 'rgb(76, 175, 80)',
            warning: 'rgb(255, 152, 0)',
            danger: 'rgb(244, 67, 54)',
            info: 'rgb(33, 150, 243)',
            secondary: 'rgb(108, 117, 125)'
        };
    }

    // Initialize all charts on the page
    initAllCharts() {
        this.initMilkProductionChart();
        this.initFinancialChart();
        this.initHealthChart();
        this.initBreedingChart();
        this.initFeedInventoryChart();
    }

    // Milk Production Trend Chart
    initMilkProductionChart() {
        const ctx = document.getElementById('milkProductionChart');
        if (!ctx) return;

        this.charts.milkProduction = new Chart(ctx, {
            type: 'line',
            data: {
                labels: ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug'],
                datasets: [{
                    label: 'Milk Production (Liters)',
                    data: [12500, 13200, 14100, 14800, 15600, 16400, 17200, 18000],
                    borderColor: this.colors.primary,
                    backgroundColor: this.transparentize(this.colors.primary, 0.1),
                    borderWidth: 3,
                    tension: 0.4,
                    fill: true
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    title: {
                        display: true,
                        text: 'Monthly Milk Production Trend',
                        font: {
                            size: 16,
                            weight: 'bold'
                        }
                    },
                    legend: {
                        display: true,
                        position: 'top'
                    }
                },
                scales: {
                    y: {
                        beginAtZero: true,
                        title: {
                            display: true,
                            text: 'Liters'
                        },
                        grid: {
                            color: 'rgba(0, 0, 0, 0.1)'
                        }
                    },
                    x: {
                        grid: {
                            color: 'rgba(0, 0, 0, 0.1)'
                        }
                    }
                }
            }
        });
    }

    // Financial Income vs Expenses Chart
    initFinancialChart() {
        const ctx = document.getElementById('financialChart');
        if (!ctx) return;

        this.charts.financial = new Chart(ctx, {
            type: 'bar',
            data: {
                labels: ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun'],
                datasets: [
                    {
                        label: 'Income',
                        data: [52000, 58000, 54000, 61000, 59000, 65000],
                        backgroundColor: this.colors.success,
                        borderColor: this.colors.success,
                        borderWidth: 1
                    },
                    {
                        label: 'Expenses',
                        data: [32000, 35000, 33000, 38000, 36000, 40000],
                        backgroundColor: this.colors.danger,
                        borderColor: this.colors.danger,
                        borderWidth: 1
                    }
                ]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    title: {
                        display: true,
                        text: 'Income vs Expenses',
                        font: {
                            size: 16,
                            weight: 'bold'
                        }
                    },
                    legend: {
                        display: true,
                        position: 'top'
                    }
                },
                scales: {
                    y: {
                        beginAtZero: true,
                        title: {
                            display: true,
                            text: 'Amount ($)'
                        },
                        grid: {
                            color: 'rgba(0, 0, 0, 0.1)'
                        }
                    },
                    x: {
                        grid: {
                            display: false
                        }
                    }
                }
            }
        });
    }

    // Cow Health Status Chart
    initHealthChart() {
        const ctx = document.getElementById('healthChart');
        if (!ctx) return;

        this.charts.health = new Chart(ctx, {
            type: 'doughnut',
            data: {
                labels: ['Healthy', 'Under Treatment', 'Critical', 'Recovering'],
                datasets: [{
                    data: [185, 42, 8, 25],
                    backgroundColor: [
                        this.colors.success,
                        this.colors.warning,
                        this.colors.danger,
                        this.colors.info
                    ],
                    borderWidth: 2,
                    borderColor: '#fff'
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    title: {
                        display: true,
                        text: 'Cow Health Status Distribution',
                        font: {
                            size: 16,
                            weight: 'bold'
                        }
                    },
                    legend: {
                        display: true,
                        position: 'bottom'
                    }
                },
                cutout: '60%'
            }
        });
    }

    // Breeding Success Rate Chart
    initBreedingChart() {
        const ctx = document.getElementById('breedingChart');
        if (!ctx) return;

        this.charts.breeding = new Chart(ctx, {
            type: 'pie',
            data: {
                labels: ['Successful', 'In Progress', 'Failed', 'Not Started'],
                datasets: [{
                    data: [65, 20, 10, 5],
                    backgroundColor: [
                        this.colors.success,
                        this.colors.warning,
                        this.colors.danger,
                        this.colors.secondary
                    ],
                    borderWidth: 2,
                    borderColor: '#fff'
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    title: {
                        display: true,
                        text: 'Breeding Success Rate',
                        font: {
                            size: 16,
                            weight: 'bold'
                        }
                    },
                    legend: {
                        display: true,
                        position: 'bottom'
                    }
                }
            }
        });
    }

    // Feed Inventory Chart
    initFeedInventoryChart() {
        const ctx = document.getElementById('feedInventoryChart');
        if (!ctx) return;

        this.charts.feed = new Chart(ctx, {
            type: 'bar',
            data: {
                labels: ['Hay', 'Grains', 'Silage', 'Supplements', 'Minerals'],
                datasets: [{
                    label: 'Current Stock (kg)',
                    data: [2450, 1850, 3200, 850, 420],
                    backgroundColor: [
                        this.colors.primary,
                        this.colors.success,
                        this.colors.warning,
                        this.colors.info,
                        this.colors.secondary
                    ],
                    borderWidth: 1
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    title: {
                        display: true,
                        text: 'Feed Inventory Levels',
                        font: {
                            size: 16,
                            weight: 'bold'
                        }
                    },
                    legend: {
                        display: false
                    }
                },
                scales: {
                    y: {
                        beginAtZero: true,
                        title: {
                            display: true,
                            text: 'Quantity (kg)'
                        },
                        grid: {
                            color: 'rgba(0, 0, 0, 0.1)'
                        }
                    },
                    x: {
                        grid: {
                            display: false
                        }
                    }
                }
            }
        });
    }

    // Milk Quality Chart
    initMilkQualityChart() {
        const ctx = document.getElementById('milkQualityChart');
        if (!ctx) return;

        this.charts.milkQuality = new Chart(ctx, {
            type: 'line',
            data: {
                labels: ['Week 1', 'Week 2', 'Week 3', 'Week 4'],
                datasets: [
                    {
                        label: 'Fat Content (%)',
                        data: [3.8, 3.9, 3.7, 3.85],
                        borderColor: this.colors.primary,
                        backgroundColor: this.transparentize(this.colors.primary, 0.1),
                        borderWidth: 2,
                        tension: 0.4,
                        yAxisID: 'y'
                    },
                    {
                        label: 'Protein Content (%)',
                        data: [3.2, 3.3, 3.25, 3.28],
                        borderColor: this.colors.success,
                        backgroundColor: this.transparentize(this.colors.success, 0.1),
                        borderWidth: 2,
                        tension: 0.4,
                        yAxisID: 'y'
                    }
                ]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    title: {
                        display: true,
                        text: 'Milk Quality Analysis',
                        font: {
                            size: 16,
                            weight: 'bold'
                        }
                    }
                },
                scales: {
                    y: {
                        beginAtZero: false,
                        title: {
                            display: true,
                            text: 'Percentage (%)'
                        },
                        min: 3.0,
                        max: 4.0
                    }
                }
            }
        });
    }

    // Utility function to create transparent colors
    transparentize(color, opacity) {
        const alpha = opacity === undefined ? 0.5 : 1 - opacity;
        return Color(color).alpha(alpha).rgbString();
    }

    // Update chart data dynamically
    updateChart(chartName, newData) {
        if (this.charts[chartName]) {
            this.charts[chartName].data = newData;
            this.charts[chartName].update();
        }
    }

    // Add new data point to a chart
    addDataPoint(chartName, label, data) {
        if (this.charts[chartName]) {
            const chart = this.charts[chartName];
            chart.data.labels.push(label);
            chart.data.datasets.forEach((dataset, index) => {
                dataset.data.push(data[index]);
            });
            chart.update();
        }
    }

    // Remove data point from a chart
    removeDataPoint(chartName, index) {
        if (this.charts[chartName]) {
            const chart = this.charts[chartName];
            chart.data.labels.splice(index, 1);
            chart.data.datasets.forEach((dataset) => {
                dataset.data.splice(index, 1);
            });
            chart.update();
        }
    }

    // Destroy a chart
    destroyChart(chartName) {
        if (this.charts[chartName]) {
            this.charts[chartName].destroy();
            delete this.charts[chartName];
        }
    }

    // Export chart as image
    exportChartAsImage(chartName, filename = 'chart') {
        if (this.charts[chartName]) {
            const link = document.createElement('a');
            link.download = `${filename}.png`;
            link.href = this.charts[chartName].toBase64Image();
            link.click();
        }
    }
}

// Simple Color utility for transparency
class Color {
    constructor(color) {
        this.color = color;
    }

    alpha(alpha) {
        const match = this.color.match(/^rgb\((\d+),\s*(\d+),\s*(\d+)\)$/);
        if (match) {
            return {
                rgbString: () => `rgba(${match[1]}, ${match[2]}, ${match[3]}, ${alpha})`
            };
        }
        return {
            rgbString: () => this.color
        };
    }
}

// Initialize charts when DOM is loaded
let dairyCharts;

function initializeCharts() {
    if (typeof Chart !== 'undefined') {
        dairyCharts = new DairyCharts();
        dairyCharts.initAllCharts();
        console.log('Dairy Farming Charts initialized successfully');
    } else {
        console.error('Chart.js library not loaded. Please include Chart.js in your HTML.');
        // Retry after 1 second
        setTimeout(initializeCharts, 1000);
    }
}

// Real-time data simulation for demo purposes
function simulateRealTimeData() {
    if (!dairyCharts || !dairyCharts.charts.milkProduction) return;

    setInterval(() => {
        const chart = dairyCharts.charts.milkProduction;
        if (chart && chart.data && chart.data.datasets[0]) {
            // Add random fluctuation to milk production
            const lastValue = chart.data.datasets[0].data[chart.data.datasets[0].data.length - 1];
            const fluctuation = (Math.random() - 0.5) * 1000; // ±500 liters
            const newValue = Math.max(10000, lastValue + fluctuation);
            
            // Shift data and add new point
            chart.data.labels.push(`Month ${chart.data.labels.length + 1}`);
            chart.data.labels.shift();
            chart.data.datasets[0].data.push(newValue);
            chart.data.datasets[0].data.shift();
            
            chart.update('none'); // Silent update
        }
    }, 5000); // Update every 5 seconds
}

// Make functions available globally
window.DairyCharts = DairyCharts;
window.initializeCharts = initializeCharts;
window.simulateRealTimeData = simulateRealTimeData;

// Auto-initialize when document is ready
if (document.readyState === 'loading') {
    document.addEventListener('DOMContentLoaded', function() {
        initializeCharts();
        // Start real-time simulation after a delay
        setTimeout(simulateRealTimeData, 10000);
    });
} else {
    initializeCharts();
    setTimeout(simulateRealTimeData, 10000);
}