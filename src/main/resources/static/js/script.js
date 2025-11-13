/**
 * Dairy Farming System - Main JavaScript File
 * Contains all the interactive functionality for the application
 */

// Main application namespace
const DairyFarmingApp = {
    // Configuration
    config: {
        apiBaseUrl: '/api',
        dateFormat: 'YYYY-MM-DD',
        currency: 'USD'
    },

    // Initialize the application
    init: function() {
        console.log('🚀 Dairy Farming System initialized');
        
        // Initialize all components
        this.initComponents();
        this.initEventListeners();
        this.initFormValidations();
        this.initDataTables();
        this.initRealTimeUpdates();
        
        // Show loading animation
        this.hideLoading();
    },

    // Initialize all UI components
    initComponents: function() {
        this.initTooltips();
        this.initModals();
        this.initDropdowns();
        this.initDatePickers();
        this.initSearchFunctionality();
        this.initExportButtons();
    },

    // Initialize event listeners
    initEventListeners: function() {
        // Global click handlers
        document.addEventListener('click', this.handleGlobalClick.bind(this));
        
        // Form submission handlers
        this.initFormSubmissionHandlers();
        
        // Keyboard shortcuts
        this.initKeyboardShortcuts();
        
        // Window resize handling
        window.addEventListener('resize', this.handleResize.bind(this));
    },

    // Tooltip initialization
    initTooltips: function() {
        const tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
        const tooltipList = tooltipTriggerList.map(function (tooltipTriggerEl) {
            return new bootstrap.Tooltip(tooltipTriggerEl);
        });
        console.log(`✅ ${tooltipList.length} tooltips initialized`);
    },

    // Modal initialization
    initModals: function() {
        // Auto-show modals with data-auto-show attribute
        const autoShowModals = document.querySelectorAll('.modal[data-auto-show="true"]');
        autoShowModals.forEach(modal => {
            const bsModal = new bootstrap.Modal(modal);
            bsModal.show();
        });
    },

    // Dropdown initialization
    initDropdowns: function() {
        // Custom dropdown functionality can be added here
        console.log('✅ Dropdowns initialized');
    },

    // Date picker initialization
    initDatePickers: function() {
        // Set max date to today for date inputs
        const dateInputs = document.querySelectorAll('input[type="date"]');
        dateInputs.forEach(input => {
            const today = new Date().toISOString().split('T')[0];
            
            // Set max date for past dates (like birth dates, purchase dates)
            if (input.classList.contains('past-date')) {
                input.max = today;
            }
            
            // Set min date for future dates (like expected calving)
            if (input.classList.contains('future-date')) {
                input.min = today;
            }
            
            // Add date formatting on change
            input.addEventListener('change', function() {
                DairyFarmingApp.formatDateInput(this);
            });
        });
    },

    // Format date input for display
    formatDateInput: function(inputElement) {
        if (inputElement.value) {
            const date = new Date(inputElement.value);
            const formattedDate = date.toLocaleDateString('en-US', {
                year: 'numeric',
                month: 'short',
                day: 'numeric'
            });
            
            // Show formatted date in a tooltip or nearby element
            const displayElement = inputElement.nextElementSibling;
            if (displayElement && displayElement.classList.contains('date-display')) {
                displayElement.textContent = formattedDate;
            }
        }
    },

    // Form validation initialization
    initFormValidations: function() {
        // Farmer form validation
        this.setupFormValidation('farmerForm', this.validateFarmerForm);
        
        // Cow form validation
        this.setupFormValidation('cowForm', this.validateCowForm);
        
        // Milk production form validation
        this.setupFormValidation('milkForm', this.validateMilkForm);
        
        // Health record form validation
        this.setupFormValidation('healthForm', this.validateHealthForm);
        
        // Financial record form validation
        this.setupFormValidation('financialForm', this.validateFinancialForm);
    },

    // Setup form validation for a specific form
    setupFormValidation: function(formId, validationFunction) {
        const form = document.getElementById(formId);
        if (form) {
            form.addEventListener('submit', function(e) {
                if (!validationFunction.call(this, e)) {
                    e.preventDefault();
                }
            });
        }
    },

    // Farmer form validation
    validateFarmerForm: function(e) {
        let isValid = true;
        const form = e ? e.target : this;

        // Name validation
        const name = form.querySelector('#name');
        if (name && name.value.trim() === '') {
            this.showFieldError(name, 'Farmer name is required');
            isValid = false;
        } else {
            this.clearFieldError(name);
        }

        // Email validation
        const email = form.querySelector('#email');
        if (email && email.value.trim() !== '' && !this.isValidEmail(email.value)) {
            this.showFieldError(email, 'Please enter a valid email address');
            isValid = false;
        } else {
            this.clearFieldError(email);
        }

        // Phone validation
        const phone = form.querySelector('#phone');
        if (phone && phone.value.trim() !== '' && !this.isValidPhone(phone.value)) {
            this.showFieldError(phone, 'Please enter a valid phone number');
            isValid = false;
        } else {
            this.clearFieldError(phone);
        }

        return isValid;
    },

    // Cow form validation
    validateCowForm: function(e) {
        let isValid = true;
        const form = e ? e.target : this;

        const name = form.querySelector('#name');
        const tagNumber = form.querySelector('#tagNumber');

        if (name && name.value.trim() === '') {
            this.showFieldError(name, 'Cow name is required');
            isValid = false;
        } else {
            this.clearFieldError(name);
        }

        if (tagNumber && tagNumber.value.trim() === '') {
            this.showFieldError(tagNumber, 'Tag number is required');
            isValid = false;
        } else {
            this.clearFieldError(tagNumber);
        }

        return isValid;
    },

    // Milk production form validation
    validateMilkForm: function(e) {
        let isValid = true;
        const form = e ? e.target : this;

        const quantity = form.querySelector('#quantity');
        const cow = form.querySelector('#cowId');

        if (quantity && (quantity.value === '' || parseFloat(quantity.value) <= 0)) {
            this.showFieldError(quantity, 'Please enter a valid milk quantity');
            isValid = false;
        } else {
            this.clearFieldError(quantity);
        }

        if (cow && cow.value === '') {
            this.showFieldError(cow, 'Please select a cow');
            isValid = false;
        } else {
            this.clearFieldError(cow);
        }

        return isValid;
    },

    // Health record form validation
    validateHealthForm: function(e) {
        let isValid = true;
        const form = e ? e.target : this;

        const cow = form.querySelector('#cowId');
        const diagnosis = form.querySelector('#diagnosis');

        if (cow && cow.value === '') {
            this.showFieldError(cow, 'Please select a cow');
            isValid = false;
        } else {
            this.clearFieldError(cow);
        }

        if (diagnosis && diagnosis.value.trim() === '') {
            this.showFieldError(diagnosis, 'Diagnosis is required');
            isValid = false;
        } else {
            this.clearFieldError(diagnosis);
        }

        return isValid;
    },

    // Financial record form validation
    validateFinancialForm: function(e) {
        let isValid = true;
        const form = e ? e.target : this;

        const amount = form.querySelector('#amount');
        const category = form.querySelector('#category');

        if (amount && (amount.value === '' || parseFloat(amount.value) === 0)) {
            this.showFieldError(amount, 'Please enter a valid amount');
            isValid = false;
        } else {
            this.clearFieldError(amount);
        }

        if (category && category.value === '') {
            this.showFieldError(category, 'Please select a category');
            isValid = false;
        } else {
            this.clearFieldError(category);
        }

        return isValid;
    },

    // Show field error
    showFieldError: function(inputElement, message) {
        // Remove existing error
        this.clearFieldError(inputElement);
        
        // Add error styling
        inputElement.classList.add('is-invalid');
        
        // Create error message
        const errorDiv = document.createElement('div');
        errorDiv.className = 'error-message invalid-feedback';
        errorDiv.textContent = message;
        errorDiv.style.display = 'block';
        
        inputElement.parentNode.appendChild(errorDiv);
        
        // Focus on the field
        inputElement.focus();
    },

    // Clear field error
    clearFieldError: function(inputElement) {
        if (!inputElement) return;
        
        inputElement.classList.remove('is-invalid');
        const errorDiv = inputElement.parentNode.querySelector('.error-message');
        if (errorDiv) {
            errorDiv.remove();
        }
    },

    // Email validation
    isValidEmail: function(email) {
        const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        return emailRegex.test(email);
    },

    // Phone validation
    isValidPhone: function(phone) {
        const phoneRegex = /^[\+]?[1-9][\d]{0,15}$/;
        return phoneRegex.test(phone.replace(/[\s\-\(\)]/g, ''));
    },

    // Search functionality
    initSearchFunctionality: function() {
        const searchInput = document.getElementById('searchInput');
        const searchButton = document.getElementById('searchButton');
        
        if (searchInput && searchButton) {
            searchButton.addEventListener('click', this.performSearch.bind(this));
            searchInput.addEventListener('keypress', (e) => {
                if (e.key === 'Enter') {
                    this.performSearch();
                }
            });
        }
    },

    // Perform search
    performSearch: function() {
        const searchTerm = document.getElementById('searchInput').value.trim();
        if (searchTerm) {
            this.filterTables(searchTerm);
            this.highlightSearchTerms(searchTerm);
            this.updateSearchResultsCount(searchTerm);
        } else {
            this.clearSearch();
        }
    },

    // Filter tables based on search term
    filterTables: function(searchTerm) {
        const tables = document.querySelectorAll('table[data-searchable="true"]');
        let totalMatches = 0;
        
        tables.forEach(table => {
            const rows = table.querySelectorAll('tbody tr');
            let tableMatches = 0;
            
            rows.forEach(row => {
                const text = row.textContent.toLowerCase();
                if (text.includes(searchTerm.toLowerCase())) {
                    row.style.display = '';
                    row.classList.add('search-match');
                    tableMatches++;
                } else {
                    row.style.display = 'none';
                    row.classList.remove('search-match');
                }
            });
            
            totalMatches += tableMatches;
            
            // Show/hide no results message
            const noResultsRow = table.querySelector('.no-results');
            if (noResultsRow) {
                noResultsRow.style.display = tableMatches === 0 ? '' : 'none';
            }
        });
        
        return totalMatches;
    },

    // Highlight search terms in tables
    highlightSearchTerms: function(searchTerm) {
        const matches = document.querySelectorAll('.search-match');
        const regex = new RegExp(searchTerm, 'gi');
        
        matches.forEach(row => {
            const cells = row.querySelectorAll('td');
            cells.forEach(cell => {
                const originalText = cell.textContent;
                const highlightedText = originalText.replace(regex, match => 
                    `<span class="bg-warning text-dark">${match}</span>`
                );
                cell.innerHTML = highlightedText;
            });
        });
    },

    // Update search results count
    updateSearchResultsCount: function(searchTerm) {
        const resultsCount = document.getElementById('searchResultsCount');
        if (resultsCount) {
            const matches = document.querySelectorAll('.search-match').length;
            resultsCount.textContent = `${matches} results found for "${searchTerm}"`;
            resultsCount.style.display = 'block';
        }
    },

    // Clear search
    clearSearch: function() {
        const rows = document.querySelectorAll('tbody tr');
        rows.forEach(row => {
            row.style.display = '';
            row.classList.remove('search-match');
        });
        
        const resultsCount = document.getElementById('searchResultsCount');
        if (resultsCount) {
            resultsCount.style.display = 'none';
        }
        
        // Remove highlighting
        const highlighted = document.querySelectorAll('.bg-warning');
        highlighted.forEach(el => {
            el.outerHTML = el.innerHTML;
        });
    },

    // Data tables initialization
    initDataTables: function() {
        // Simple sorting functionality for tables
        const sortableHeaders = document.querySelectorAll('th[data-sortable="true"]');
        sortableHeaders.forEach(header => {
            header.style.cursor = 'pointer';
            header.addEventListener('click', this.sortTable.bind(this, header));
        });
    },

    // Sort table by column
    sortTable: function(header) {
        const table = header.closest('table');
        const columnIndex = Array.from(header.parentNode.children).indexOf(header);
        const isNumeric = header.classList.contains('numeric');
        const isDate = header.classList.contains('date');
        const currentOrder = header.getAttribute('data-sort-order') || 'asc';
        const newOrder = currentOrder === 'asc' ? 'desc' : 'asc';
        
        // Update sort order indicator
        header.setAttribute('data-sort-order', newOrder);
        
        // Remove sort indicators from other headers
        header.parentNode.querySelectorAll('th').forEach(th => {
            if (th !== header) {
                th.removeAttribute('data-sort-order');
                th.classList.remove('sorting-asc', 'sorting-desc');
            }
        });
        
        // Add sort indicator to current header
        header.classList.remove('sorting-asc', 'sorting-desc');
        header.classList.add(`sorting-${newOrder}`);
        
        // Sort the table
        const tbody = table.querySelector('tbody');
        const rows = Array.from(tbody.querySelectorAll('tr'));
        
        rows.sort((a, b) => {
            const aCell = a.children[columnIndex].textContent.trim();
            const bCell = b.children[columnIndex].textContent.trim();
            
            let aValue = aCell;
            let bValue = bCell;
            
            if (isNumeric) {
                aValue = parseFloat(aCell.replace(/[^\d.-]/g, '')) || 0;
                bValue = parseFloat(bCell.replace(/[^\d.-]/g, '')) || 0;
            } else if (isDate) {
                aValue = new Date(aCell);
                bValue = new Date(bCell);
            }
            
            if (newOrder === 'asc') {
                return aValue < bValue ? -1 : aValue > bValue ? 1 : 0;
            } else {
                return aValue > bValue ? -1 : aValue < bValue ? 1 : 0;
            }
        });
        
        // Reappend sorted rows
        rows.forEach(row => tbody.appendChild(row));
    },

    // Export functionality
    initExportButtons: function() {
        const exportButtons = document.querySelectorAll('[data-export]');
        exportButtons.forEach(button => {
            button.addEventListener('click', (e) => {
                const format = e.target.getAttribute('data-export');
                const tableId = e.target.getAttribute('data-table');
                this.exportData(tableId, format);
            });
        });
    },

    // Export data to various formats
    exportData: function(tableId, format) {
        const table = document.getElementById(tableId);
        if (!table) return;
        
        switch (format) {
            case 'csv':
                this.exportToCSV(table);
                break;
            case 'excel':
                this.exportToExcel(table);
                break;
            case 'pdf':
                this.exportToPDF(table);
                break;
            default:
                console.warn(`Export format ${format} not supported`);
        }
    },

    // Export to CSV
    exportToCSV: function(table) {
        let csv = [];
        const rows = table.querySelectorAll('tr');
        
        for (let i = 0; i < rows.length; i++) {
            let row = [], cols = rows[i].querySelectorAll('td, th');
            
            for (let j = 0; j < cols.length; j++) {
                let text = cols[j].innerText.replace(/(\r\n|\n|\r)/gm, "").replace(/(\s\s)/gm, " ");
                row.push('"' + text + '"');
            }
            
            csv.push(row.join(","));
        }
        
        this.downloadFile(csv.join("\n"), 'data.csv', 'text/csv');
    },

    // Export to Excel (simplified - creates CSV with .xls extension)
    exportToExcel: function(table) {
        this.exportToCSV(table); // For simplicity, using CSV
    },

    // Export to PDF (placeholder - would need a PDF library)
    exportToPDF: function(table) {
        alert('PDF export would require additional libraries like jsPDF. Currently exporting as CSV.');
        this.exportToCSV(table);
    },

    // Download file utility
    downloadFile: function(content, filename, contentType) {
        const blob = new Blob([content], { type: contentType });
        const url = window.URL.createObjectURL(blob);
        const link = document.createElement('a');
        
        link.href = url;
        link.download = filename;
        link.style.display = 'none';
        
        document.body.appendChild(link);
        link.click();
        document.body.removeChild(link);
        window.URL.revokeObjectURL(url);
    },

    // Form submission handlers
    initFormSubmissionHandlers: function() {
        // Auto-calculate milk value
        this.setupMilkCalculation();
        
        // Auto-fill dates
        this.setupAutoDateFill();
        
        // Delete confirmation
        this.setupDeleteConfirmations();
    },

    // Milk value calculation
    setupMilkCalculation: function() {
        const quantityInput = document.getElementById('quantity');
        const priceInput = document.getElementById('pricePerLiter');
        const totalValueInput = document.getElementById('totalValue');
        
        if (quantityInput && priceInput && totalValueInput) {
            const calculate = () => {
                const quantity = parseFloat(quantityInput.value) || 0;
                const price = parseFloat(priceInput.value) || 0;
                totalValueInput.value = (quantity * price).toFixed(2);
            };
            
            quantityInput.addEventListener('input', calculate);
            priceInput.addEventListener('input', calculate);
        }
    },

    // Auto-fill current date
    setupAutoDateFill: function() {
        const autoDateInputs = document.querySelectorAll('input[data-auto-date="today"]');
        autoDateInputs.forEach(input => {
            if (!input.value) {
                input.value = new Date().toISOString().split('T')[0];
            }
        });
    },

    // Delete confirmation dialogs
    setupDeleteConfirmations: function() {
        const deleteButtons = document.querySelectorAll('.btn-delete, [data-action="delete"]');
        deleteButtons.forEach(button => {
            button.addEventListener('click', function(e) {
                if (!confirm('Are you sure you want to delete this item? This action cannot be undone.')) {
                    e.preventDefault();
                    e.stopPropagation();
                    return false;
                }
            });
        });
    },

    // Real-time updates
    initRealTimeUpdates: function() {
        // Update dashboard stats periodically
        setInterval(() => {
            this.updateDashboardStats();
        }, 30000); // Every 30 seconds
        
        // Check for notifications
        setInterval(() => {
            this.checkNotifications();
        }, 60000); // Every minute
    },

    // Update dashboard stats (simulated)
    updateDashboardStats: function() {
        // In a real application, this would fetch data from the server
        console.log('Updating dashboard stats...');
        
        // Simulate random updates for demo
        const stats = document.querySelectorAll('.stat-number');
        stats.forEach(stat => {
            const current = parseInt(stat.textContent.replace(/,/g, '')) || 0;
            const change = Math.floor(Math.random() * 10) - 2; // -2 to +7
            const newValue = Math.max(0, current + change);
            stat.textContent = newValue.toLocaleString();
        });
    },

    // Check for notifications (simulated)
    checkNotifications: function() {
        // In a real application, this would check the server for new notifications
        console.log('Checking for notifications...');
    },

    // Global click handler
    handleGlobalClick: function(e) {
        // Handle dynamic content loading
        if (e.target.matches('[data-load]')) {
            this.loadDynamicContent(e.target);
        }
        
        // Handle quick actions
        if (e.target.matches('[data-quick-action]')) {
            this.handleQuickAction(e.target);
        }
    },

    // Handle quick actions
    handleQuickAction: function(element) {
        const action = element.getAttribute('data-quick-action');
        
        switch (action) {
            case 'add-cow':
                window.location.href = '/cows/add';
                break;
            case 'record-milk':
                window.location.href = '/milk/production';
                break;
            case 'view-reports':
                window.location.href = '/reports';
                break;
            default:
                console.log('Quick action:', action);
        }
    },

    // Handle window resize
    handleResize: function() {
        // Adjust chart sizes or other responsive elements
        if (typeof dairyCharts !== 'undefined') {
            // Reinitialize charts on resize
            Object.values(dairyCharts.charts).forEach(chart => {
                if (chart && typeof chart.resize === 'function') {
                    chart.resize();
                }
            });
        }
    },

    // Keyboard shortcuts
    initKeyboardShortcuts: function() {
        document.addEventListener('keydown', (e) => {
            // Ctrl/Cmd + S to save forms
            if ((e.ctrlKey || e.metaKey) && e.key === 's') {
                e.preventDefault();
                this.saveCurrentForm();
            }
            
            // Escape to close modals
            if (e.key === 'Escape') {
                this.closeAllModals();
            }
            
            // Ctrl/Cmd + K for search
            if ((e.ctrlKey || e.metaKey) && e.key === 'k') {
                e.preventDefault();
                this.focusSearch();
            }
        });
    },

    // Save current form
    saveCurrentForm: function() {
        const activeForm = document.querySelector('form:focus-within');
        if (activeForm) {
            activeForm.dispatchEvent(new Event('submit', { cancelable: true }));
        }
    },

    // Close all modals
    closeAllModals: function() {
        const modals = document.querySelectorAll('.modal.show');
        modals.forEach(modal => {
            const bsModal = bootstrap.Modal.getInstance(modal);
            if (bsModal) {
                bsModal.hide();
            }
        });
    },

    // Focus search input
    focusSearch: function() {
        const searchInput = document.getElementById('searchInput');
        if (searchInput) {
            searchInput.focus();
            searchInput.select();
        }
    },

    // Show loading animation
    showLoading: function(message = 'Loading...') {
        let loader = document.getElementById('global-loader');
        if (!loader) {
            loader = document.createElement('div');
            loader.id = 'global-loader';
            loader.className = 'global-loader';
            loader.innerHTML = `
                <div class="loader-overlay">
                    <div class="loader-content">
                        <div class="loading-spinner"></div>
                        <p>${message}</p>
                    </div>
                </div>
            `;
            document.body.appendChild(loader);
        }
        loader.style.display = 'flex';
    },

    // Hide loading animation
    hideLoading: function() {
        const loader = document.getElementById('global-loader');
        if (loader) {
            loader.style.display = 'none';
        }
    },

    // Utility function to format currency
    formatCurrency: function(amount) {
        return new Intl.NumberFormat('en-US', {
            style: 'currency',
            currency: this.config.currency
        }).format(amount);
    },

    // Utility function to format date
    formatDate: function(dateString) {
        if (!dateString) return '';
        const date = new Date(dateString);
        return date.toLocaleDateString('en-US', {
            year: 'numeric',
            month: 'short',
            day: 'numeric'
        });
    },

    // Show notification
    showNotification: function(message, type = 'info') {
        const notification = document.createElement('div');
        notification.className = `alert alert-${type} alert-dismissible fade show`;
        notification.innerHTML = `
            ${message}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        `;
        
        const container = document.getElementById('notification-container') || 
                         document.body;
        container.appendChild(notification);
        
        // Auto-remove after 5 seconds
        setTimeout(() => {
            if (notification.parentNode) {
                notification.remove();
            }
        }, 5000);
    }
};

// Initialize the application when DOM is ready
if (document.readyState === 'loading') {
    document.addEventListener('DOMContentLoaded', function() {
        DairyFarmingApp.init();
    });
} else {
    DairyFarmingApp.init();
}

// Make app available globally
window.DairyFarmingApp = DairyFarmingApp;

// Export for module usage (if needed)
if (typeof module !== 'undefined' && module.exports) {
    module.exports = DairyFarmingApp;
}