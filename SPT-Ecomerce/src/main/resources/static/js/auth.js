document.addEventListener('DOMContentLoaded', () => {
    
    // Redirect if already logged in
    if (api.isAuthenticated()) {
        window.location.href = '/index.html';
        return;
    }

    // DOM Elements
    const loginView = document.getElementById('loginView');
    const registerView = document.getElementById('registerView');
    const showRegisterLnk = document.getElementById('showRegister');
    const showLoginLnk = document.getElementById('showLogin');
    
    const loginForm = document.getElementById('loginForm');
    const registerForm = document.getElementById('registerForm');
    const alertBox = document.getElementById('alertBox');

    // Toggle Views
    showRegisterLnk.addEventListener('click', (e) => {
        e.preventDefault();
        loginView.style.display = 'none';
        registerView.style.display = 'block';
        hideAlert();
    });

    showLoginLnk.addEventListener('click', (e) => {
        e.preventDefault();
        registerView.style.display = 'none';
        loginView.style.display = 'block';
        hideAlert();
    });

    // Alert Helper
    function showAlert(message, isError = true) {
        alertBox.textContent = message;
        alertBox.className = `alert ${isError ? 'alert-error' : 'alert-success'}`;
        alertBox.style.display = 'block';
    }

    function hideAlert() {
        alertBox.style.display = 'none';
    }

    // Button Loading State Helper
    function setLoading(btnId, isLoading) {
        const btn = document.getElementById(btnId);
        const text = btn.querySelector('.btn-text');
        const loader = btn.querySelector('.loader');
        
        if (isLoading) {
            btn.disabled = true;
            text.style.display = 'none';
            loader.style.display = 'block';
        } else {
            btn.disabled = false;
            text.style.display = 'inline-block';
            loader.style.display = 'none';
        }
    }

    // Handle Login
    loginForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        hideAlert();
        setLoading('loginBtn', true);

        const credentials = {
            email: document.getElementById('loginEmail').value,
            password: document.getElementById('loginPassword').value
        };

        try {
            const response = await api.auth.login(credentials);
            if (response.token) {
                api.setToken(response.token);
                // Redirect to home
                window.location.href = '/SPT/index.html';
            } else {
                showAlert('Login failed. Please check your credentials.');
            }
        } catch (error) {
            showAlert(error.message || 'Invalid email or password');
        } finally {
            setLoading('loginBtn', false);
        }
    });

    // Handle Registration
    registerForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        hideAlert();
        setLoading('registerBtn', true);

        const userData = {
            name: document.getElementById('regName').value,
            email: document.getElementById('regEmail').value,
            phoneNumber: document.getElementById('regPhone').value,
            password: document.getElementById('regPassword').value,
            role: 'USER'
        };

        try {
            await api.auth.register(userData);
            showAlert('Account created successfully! Please sign in.', false);
            // Switch to login view
            setTimeout(() => {
                showLoginLnk.click();
            }, 2000);
        } catch (error) {
            showAlert(error.message || 'Registration failed');
        } finally {
            setLoading('registerBtn', false);
        }
    });
});
