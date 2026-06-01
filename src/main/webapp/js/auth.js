// auth.js - usar AUTH_API en vez de API
const AUTH_API = '/veterinaria/api';

document.getElementById('loginForm')?.addEventListener('submit', e => {
    e.preventDefault();
    const user = document.getElementById('username').value;
    const pass = document.getElementById('password').value;

    fetch(`${AUTH_API}/login`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username: user, password: pass })
    })
    .then(r => {
        if (!r.ok) throw new Error('Credenciales inválidas');
        return r.json();
    })
    .then(data => {
        sessionStorage.setItem('usuario', JSON.stringify(data));
        window.location.href = 'dashboard.html';
    })
    .catch(err => {
        document.getElementById('error').innerText = err.message;
    });
});

// VALIDAR SESIÓN
function verificarSesion() {
    const usuario = sessionStorage.getItem('usuario');
    if (!usuario) {
        window.location.href = 'index.html';
    }
}

// LOGOUT
function logout() {
    sessionStorage.removeItem('usuario');
    window.location.href = 'index.html';
}