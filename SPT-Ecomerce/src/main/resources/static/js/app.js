document.addEventListener('DOMContentLoaded', async () => {
    
    const topbarAuth = document.getElementById('topbarAuth');
    const userIcon = document.getElementById('userIcon');

    // 1. Check Authentication State
    if (api.isAuthenticated()) {
        try {
            // Fetch user profile
            const response = await api.auth.getProfile();
            const user = response.user;
            
            // Render logged-in state on Topbar
            if (topbarAuth) {
                topbarAuth.innerHTML = `
                    <span>Hello, <b>${user.name}</b></span> | 
                    <a href="#" id="logoutBtn" style="color: var(--primary);">Logout</a>
                `;
                
                document.getElementById('logoutBtn').addEventListener('click', (e) => {
                    e.preventDefault();
                    api.logout();
                });
            }

            // User Icon click goes to profile (not implemented, mock alert)
            if (userIcon) {
                userIcon.addEventListener('click', () => {
                    alert(`Welcome to your profile, ${user.name}!\nRole: ${user.role}`);
                });
            }

        } catch (error) {
            console.error('Failed to load profile', error);
            api.logout();
        }
    } else {
        // User Icon click goes to login
        if (userIcon) {
            userIcon.addEventListener('click', () => {
                window.location.href = '/SPT/login.html';
            });
        }
    }

    // 2. Load Products dynamically
    const productGrid = document.getElementById('productGrid');
    if (productGrid) {
        try {
            const response = await api.public.getProducts();
            if (response && response.productList) {
                renderProducts(response.productList, productGrid);
            }
        } catch (error) {
            console.error('Failed to load products', error);
            productGrid.innerHTML = '<p style="text-align: center; width: 100%; grid-column: 1/-1;">Could not load products. Please check backend connection.</p>';
        }
    }

    // 3. Update Cart Count
    updateCartCount();

});

function renderProducts(products, container) {
    container.innerHTML = '';
    products.forEach(product => {
        // Only show 4 products on the homepage for trending
        const html = `
            <div class="product-card">
                ${Math.random() > 0.7 ? '<div class="product-badge">Sale</div>' : ''}
                <div class="product-image" style="background-image: url('${product.imageUrl}'); background-size: cover; background-position: center;">
                    ${!product.imageUrl ? '<i class="fas fa-bicycle" style="font-size: 80px; color: #ccc;"></i>' : ''}
                    <div class="product-actions">
                        <button class="action-btn" title="Add to Cart" onclick="addToCart(${product.id})"><i class="fas fa-shopping-cart"></i></button>
                        <button class="action-btn" title="Wishlist"><i class="far fa-heart"></i></button>
                        <button class="action-btn" title="Quick View"><i class="far fa-eye"></i></button>
                    </div>
                </div>
                <div class="product-info">
                    <h3 class="product-title"><a href="#">${product.name}</a></h3>
                    <div class="product-price">$${product.price}</div>
                </div>
            </div>
        `;
        container.insertAdjacentHTML('beforeend', html);
    });
}

function addToCart(productId) {
    let cart = JSON.parse(localStorage.getItem('spt_cart')) || [];
    const existingItem = cart.find(item => item.productId === productId);
    if (existingItem) {
        existingItem.quantity += 1;
    } else {
        cart.push({ productId, quantity: 1 });
    }
    localStorage.setItem('spt_cart', JSON.stringify(cart));
    updateCartCount();
    alert('Product added to cart!');
}

function updateCartCount() {
    let cart = JSON.parse(localStorage.getItem('spt_cart')) || [];
    let count = cart.reduce((total, item) => total + item.quantity, 0);
    document.querySelectorAll('.cart-count').forEach(el => {
        el.textContent = count;
    });
}
