const API_BASE_URL = '/SPT/api';

const api = {
    /**
     * Get the stored JWT token
     */
    getToken() {
        return localStorage.getItem('spt_token');
    },

    /**
     * Store the JWT token
     */
    setToken(token) {
        localStorage.setItem('spt_token', token);
    },

    /**
     * Clear token (Logout)
     */
    logout() {
        localStorage.removeItem('spt_token');
        localStorage.removeItem('spt_user');
        window.location.href = '/SPT/login.html';
    },

    /**
     * Check if user is authenticated
     */
    isAuthenticated() {
        return !!this.getToken();
    },

    /**
     * Core fetch wrapper with auth header and error handling
     */
    async request(endpoint, options = {}) {
        const url = `${API_BASE_URL}${endpoint}`;
        
        const headers = {
            'Content-Type': 'application/json',
            ...options.headers
        };

        const token = this.getToken();
        if (token) {
            headers['Authorization'] = `Bearer ${token}`;
        }

        const config = {
            ...options,
            headers
        };

        try {
            const response = await fetch(url, config);
            const data = await response.json();

            if (!response.ok) {
                // Handle 401 Unauthorized globally
                if (response.status === 401 || response.status === 403) {
                    this.logout();
                }
                throw new Error(data.message || 'Something went wrong');
            }

            return data;
        } catch (error) {
            console.error('API Request Error:', error);
            throw error;
        }
    },

    /**
     * Auth API endpoints
     */
    auth: {
        login: (credentials) => api.request('/auth/login', {
            method: 'POST',
            body: JSON.stringify(credentials)
        }),
        
        register: (userData) => api.request('/auth/register', {
            method: 'POST',
            body: JSON.stringify(userData)
        }),
        
        getProfile: () => api.request('/users/me', {
            method: 'GET'
        })
    },

    /**
     * Public API endpoints (Products & Categories)
     */
    public: {
        getCategories: () => api.request('/public/categories', {
            method: 'GET'
        }),
        
        getProducts: (categoryId = null, searchKey = null) => {
            let url = '/public/products';
            const params = [];
            if (categoryId) params.push(`categoryId=${categoryId}`);
            if (searchKey) params.push(`searchKey=${encodeURIComponent(searchKey)}`);
            if (params.length > 0) url += '?' + params.join('&');
            
            return api.request(url, {
                method: 'GET'
            });
        },
        
        getProductById: (id) => api.request(`/public/products/${id}`, {
            method: 'GET'
        })
    }
};
