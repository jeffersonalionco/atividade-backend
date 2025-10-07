// Microblog Jefferson - Unipar
// JavaScript para interface web

// Configurações da API
const API_BASE_URL = 'http://localhost:8080/api';

// Estado global da aplicação
let currentUser = null;
let currentSort = 'cronologico';
let users = [];
let posts = [];

// Elementos DOM
const elements = {
    // Páginas
    homePage: document.getElementById('home-page'),
    usersPage: document.getElementById('users-page'),
    createPostPage: document.getElementById('create-post-page'),
    
    // Containers
    postsContainer: document.getElementById('posts-container'),
    usersContainer: document.getElementById('users-container'),
    
    // Botões de navegação
    navButtons: document.querySelectorAll('.nav-btn'),
    sortButtons: document.querySelectorAll('.sort-btn'),
    
    // Formulários
    createPostForm: document.getElementById('create-post-form'),
    createUserForm: document.getElementById('create-user-form'),
    
    // Modais
    createUserModal: document.getElementById('create-user-modal'),
    
    // Overlays
    loadingOverlay: document.getElementById('loading-overlay'),
    toastContainer: document.getElementById('toast-container'),
    
    // Outros
    postAuthorSelect: document.getElementById('post-author'),
    postContentTextarea: document.getElementById('post-content'),
    charCount: document.getElementById('char-count')
};

// Inicialização da aplicação
document.addEventListener('DOMContentLoaded', function() {
    initializeApp();
});

// Função principal de inicialização
async function initializeApp() {
    try {
        showLoading();
        
        // Carregar usuários
        await loadUsers();
        
        // Carregar posts
        await loadPosts();
        
        // Configurar event listeners
        setupEventListeners();
        
        // Mostrar página inicial
        showPage('home');
        
        hideLoading();
        
        showToast('Aplicação carregada com sucesso!', 'success');
    } catch (error) {
        console.error('Erro ao inicializar aplicação:', error);
        showToast('Erro ao carregar aplicação', 'error');
        hideLoading();
    }
}

// Configurar event listeners
function setupEventListeners() {
    // Navegação
    elements.navButtons.forEach(btn => {
        btn.addEventListener('click', () => {
            const page = btn.dataset.page;
            showPage(page);
        });
    });
    
    // Ordenação de posts
    elements.sortButtons.forEach(btn => {
        btn.addEventListener('click', () => {
            const sort = btn.dataset.sort;
            changeSort(sort);
        });
    });
    
    // Formulário de criação de post
    elements.createPostForm.addEventListener('submit', handleCreatePost);
    
    // Formulário de criação de usuário
    elements.createUserForm.addEventListener('submit', handleCreateUser);
    
    // Contador de caracteres
    elements.postContentTextarea.addEventListener('input', updateCharCount);
    
    // Botão de cancelar post
    document.getElementById('cancel-post').addEventListener('click', () => {
        showPage('home');
    });
    
    // Botão de criar usuário
    document.getElementById('create-user-btn').addEventListener('click', () => {
        showModal('create-user-modal');
    });
    
    // Fechar modais
    document.querySelectorAll('.close-btn, [data-modal]').forEach(btn => {
        btn.addEventListener('click', () => {
            const modalId = btn.dataset.modal;
            if (modalId) {
                hideModal(modalId);
            }
        });
    });
    
    // Fechar modal ao clicar fora
    document.querySelectorAll('.modal').forEach(modal => {
        modal.addEventListener('click', (e) => {
            if (e.target === modal) {
                hideModal(modal.id);
            }
        });
    });
}

// Navegação entre páginas
function showPage(pageId) {
    // Esconder todas as páginas
    document.querySelectorAll('.page').forEach(page => {
        page.classList.remove('active');
    });
    
    // Remover active de todos os botões de navegação
    elements.navButtons.forEach(btn => {
        btn.classList.remove('active');
    });
    
    // Mostrar página selecionada
    const targetPage = document.getElementById(`${pageId}-page`);
    if (targetPage) {
        targetPage.classList.add('active');
    }
    
    // Ativar botão de navegação correspondente
    const targetBtn = document.querySelector(`[data-page="${pageId}"]`);
    if (targetBtn) {
        targetBtn.classList.add('active');
    }
    
    // Ações específicas por página
    switch(pageId) {
        case 'home':
            loadPosts();
            break;
        case 'users':
            loadUsers();
            break;
        case 'create-post':
            populateUserSelect();
            break;
    }
}

// Carregar usuários
async function loadUsers() {
    try {
        const response = await fetch(`${API_BASE_URL}/usuarios`);
        if (!response.ok) {
            throw new Error('Erro ao carregar usuários');
        }
        
        users = await response.json();
        renderUsers();
        populateUserSelect();
    } catch (error) {
        console.error('Erro ao carregar usuários:', error);
        showToast('Erro ao carregar usuários', 'error');
    }
}

// Carregar posts
async function loadPosts() {
    try {
        const endpoint = currentSort === 'cronologico' ? 'cronologico' : 'relevancia';
        const response = await fetch(`${API_BASE_URL}/posts/${endpoint}?page=0&size=50`);
        
        if (!response.ok) {
            throw new Error('Erro ao carregar posts');
        }
        
        const data = await response.json();
        posts = data.content || data;
        renderPosts();
    } catch (error) {
        console.error('Erro ao carregar posts:', error);
        showToast('Erro ao carregar posts', 'error');
    }
}

// Mudar ordenação dos posts
function changeSort(sort) {
    currentSort = sort;
    
    // Atualizar botões
    elements.sortButtons.forEach(btn => {
        btn.classList.remove('active');
    });
    
    const activeBtn = document.querySelector(`[data-sort="${sort}"]`);
    if (activeBtn) {
        activeBtn.classList.add('active');
    }
    
    // Recarregar posts
    loadPosts();
}

// Renderizar posts
function renderPosts() {
    if (!posts || posts.length === 0) {
        elements.postsContainer.innerHTML = `
            <div class="empty-state">
                <i class="fas fa-newspaper"></i>
                <h3>Nenhum post encontrado</h3>
                <p>Seja o primeiro a criar um post no microblog da Unipar!</p>
            </div>
        `;
        return;
    }
    
    elements.postsContainer.innerHTML = posts.map(post => `
        <div class="post-card" data-post-id="${post.id}">
            <div class="post-header">
                <div class="post-author">
                    <div class="author-avatar">
                        ${post.autor.nome.charAt(0).toUpperCase()}
                    </div>
                    <div class="author-info">
                        <h4>${post.autor.nome}</h4>
                        <span class="username">@${post.autor.username}</span>
                    </div>
                </div>
                <div class="post-date">
                    ${formatDate(post.createdAt)}
                </div>
            </div>
            
            <div class="post-content">
                ${post.conteudo}
            </div>
            
            <div class="post-actions">
                <div class="like-section">
                    <button class="like-btn" data-post-id="${post.id}" data-liked="false">
                        <i class="fas fa-heart"></i>
                    </button>
                    <span class="like-count">${post.likesCount || 0}</span>
                </div>
                <div class="post-stats">
                    Post #${post.id}
                </div>
            </div>
        </div>
    `).join('');
    
    // Adicionar event listeners para curtidas
    document.querySelectorAll('.like-btn').forEach(btn => {
        btn.addEventListener('click', handleLike);
    });
}

// Renderizar usuários
function renderUsers() {
    if (!users || users.length === 0) {
        elements.usersContainer.innerHTML = `
            <div class="empty-state">
                <i class="fas fa-users"></i>
                <h3>Nenhum usuário encontrado</h3>
                <p>Crie o primeiro usuário para começar a usar o microblog!</p>
            </div>
        `;
        return;
    }
    
    elements.usersContainer.innerHTML = users.map(user => `
        <div class="user-card" data-user-id="${user.id}">
            <div class="user-header">
                <div class="user-avatar">
                    ${user.nome.charAt(0).toUpperCase()}
                </div>
                <div class="user-info">
                    <h4>${user.nome}</h4>
                    <span class="username">@${user.username}</span>
                </div>
            </div>
            
            <div class="user-stats">
                <div class="stat-item">
                    <div class="stat-number">${user.posts ? user.posts.length : 0}</div>
                    <div class="stat-label">Posts</div>
                </div>
                <div class="stat-item">
                    <div class="stat-number">${user.curtidas ? user.curtidas.length : 0}</div>
                    <div class="stat-label">Curtidas</div>
                </div>
            </div>
        </div>
    `).join('');
}

// Popular select de usuários
function populateUserSelect() {
    if (!elements.postAuthorSelect) return;
    
    elements.postAuthorSelect.innerHTML = '<option value="">Selecione um usuário...</option>';
    
    users.forEach(user => {
        const option = document.createElement('option');
        option.value = user.id;
        option.textContent = `${user.nome} (@${user.username})`;
        elements.postAuthorSelect.appendChild(option);
    });
}

// Atualizar contador de caracteres
function updateCharCount() {
    const count = elements.postContentTextarea.value.length;
    elements.charCount.textContent = count;
    
    const counter = elements.charCount.parentElement;
    counter.classList.remove('warning', 'danger');
    
    if (count > 250) {
        counter.classList.add('danger');
    } else if (count > 200) {
        counter.classList.add('warning');
    }
}

// Manipular criação de post
async function handleCreatePost(e) {
    e.preventDefault();
    
    const formData = new FormData(e.target);
    const postData = {
        conteudo: formData.get('conteudo'),
        autor: {
            id: parseInt(formData.get('autor'))
        }
    };
    
    try {
        showLoading();
        
        const response = await fetch(`${API_BASE_URL}/posts`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(postData)
        });
        
        if (!response.ok) {
            const error = await response.text();
            throw new Error(error);
        }
        
        const newPost = await response.json();
        showToast('Post criado com sucesso!', 'success');
        
        // Limpar formulário
        e.target.reset();
        updateCharCount();
        
        // Voltar para home e recarregar posts
        showPage('home');
        
    } catch (error) {
        console.error('Erro ao criar post:', error);
        showToast('Erro ao criar post: ' + error.message, 'error');
    } finally {
        hideLoading();
    }
}

// Manipular criação de usuário
async function handleCreateUser(e) {
    e.preventDefault();
    
    const formData = new FormData(e.target);
    const userData = {
        nome: formData.get('nome'),
        username: formData.get('username')
    };
    
    try {
        showLoading();
        
        const response = await fetch(`${API_BASE_URL}/usuarios`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(userData)
        });
        
        if (!response.ok) {
            const error = await response.text();
            throw new Error(error);
        }
        
        const newUser = await response.json();
        showToast('Usuário criado com sucesso!', 'success');
        
        // Limpar formulário
        e.target.reset();
        
        // Fechar modal
        hideModal('create-user-modal');
        
        // Recarregar usuários
        await loadUsers();
        
    } catch (error) {
        console.error('Erro ao criar usuário:', error);
        showToast('Erro ao criar usuário: ' + error.message, 'error');
    } finally {
        hideLoading();
    }
}

// Manipular curtida
async function handleLike(e) {
    const btn = e.currentTarget;
    const postId = btn.dataset.postId;
    const isLiked = btn.dataset.liked === 'true';
    
    try {
        const method = isLiked ? 'DELETE' : 'POST';
        const response = await fetch(`${API_BASE_URL}/posts/${postId}/curtir/1`, {
            method: method
        });
        
        if (!response.ok) {
            throw new Error('Erro ao processar curtida');
        }
        
        // Atualizar estado visual
        if (isLiked) {
            btn.classList.remove('liked');
            btn.dataset.liked = 'false';
            btn.querySelector('i').className = 'fas fa-heart';
        } else {
            btn.classList.add('liked');
            btn.dataset.liked = 'true';
            btn.querySelector('i').className = 'fas fa-heart';
        }
        
        // Atualizar contador (simplificado)
        const countElement = btn.nextElementSibling;
        const currentCount = parseInt(countElement.textContent);
        countElement.textContent = isLiked ? currentCount - 1 : currentCount + 1;
        
    } catch (error) {
        console.error('Erro ao curtir post:', error);
        showToast('Erro ao processar curtida', 'error');
    }
}

// Mostrar modal
function showModal(modalId) {
    const modal = document.getElementById(modalId);
    if (modal) {
        modal.classList.add('active');
    }
}

// Esconder modal
function hideModal(modalId) {
    const modal = document.getElementById(modalId);
    if (modal) {
        modal.classList.remove('active');
    }
}

// Mostrar loading
function showLoading() {
    if (elements.loadingOverlay) {
        elements.loadingOverlay.classList.add('active');
    }
}

// Esconder loading
function hideLoading() {
    if (elements.loadingOverlay) {
        elements.loadingOverlay.classList.remove('active');
    }
}

// Mostrar toast
function showToast(message, type = 'success') {
    const toast = document.createElement('div');
    toast.className = `toast ${type}`;
    
    const icon = type === 'success' ? 'check-circle' : 
                 type === 'error' ? 'exclamation-circle' : 
                 'exclamation-triangle';
    
    toast.innerHTML = `
        <div class="toast-content">
            <i class="fas fa-${icon} toast-icon"></i>
            <span class="toast-message">${message}</span>
        </div>
    `;
    
    elements.toastContainer.appendChild(toast);
    
    // Remover toast após 5 segundos
    setTimeout(() => {
        if (toast.parentElement) {
            toast.parentElement.removeChild(toast);
        }
    }, 5000);
}

// Formatar data
function formatDate(dateString) {
    const date = new Date(dateString);
    const now = new Date();
    const diff = now - date;
    
    // Menos de 1 minuto
    if (diff < 60000) {
        return 'Agora mesmo';
    }
    
    // Menos de 1 hora
    if (diff < 3600000) {
        const minutes = Math.floor(diff / 60000);
        return `${minutes} min atrás`;
    }
    
    // Menos de 24 horas
    if (diff < 86400000) {
        const hours = Math.floor(diff / 3600000);
        return `${hours}h atrás`;
    }
    
    // Mais de 24 horas
    return date.toLocaleDateString('pt-BR', {
        day: '2-digit',
        month: '2-digit',
        year: 'numeric',
        hour: '2-digit',
        minute: '2-digit'
    });
}

// Utilitários
function debounce(func, wait) {
    let timeout;
    return function executedFunction(...args) {
        const later = () => {
            clearTimeout(timeout);
            func(...args);
        };
        clearTimeout(timeout);
        timeout = setTimeout(later, wait);
    };
}

// Exportar funções para uso global
window.MicroblogApp = {
    showPage,
    loadPosts,
    loadUsers,
    showToast
};


