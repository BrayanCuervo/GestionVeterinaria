const API = '/veterinaria/api';

// MASCOTAS
function cargarMascotas() {
    document.getElementById('titulo').innerText = 'Mascotas';

    fetch(`${API}/mascotas`)
        .then(r => {
            if (r.status === 401) window.location.href = 'index.html';
            return r.json();
        })
        .then(data => {

            let html = `
            <button class="btn btn-success mb-3" onclick="mostrarFormularioMascota()">
                Nueva Mascota
            </button>

            <table class="table table-striped">
                <thead>
                    <tr>
                        <th>Nombre</th>
                        <th>Especie</th>
                        <th>Raza</th>
                        <th>Propietario</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
            `;

            data.forEach(m => {
                // Guardamos el objeto en un mapa global para evitar problemas con JSON en HTML
                const idx = m.idMascota;
                window._mascotas = window._mascotas || {};
                window._mascotas[idx] = m;

                html += `
                <tr>
                    <td>${m.nombre || ''}</td>
                    <td>${m.especie || ''}</td>
                    <td>${m.raza || ''}</td>
                    <td>${m.propietario ? m.propietario.nombres + ' ' + m.propietario.apellidos : ''}</td>
                    <td>
                        <button class="btn btn-sm btn-warning"
                            onclick="editarMascota(window._mascotas[${idx}])">
                            Editar
                        </button>
                        <button class="btn btn-sm btn-danger"
                            onclick="eliminarMascota(${idx})">
                            Eliminar
                        </button>
                    </td>
                </tr>
                `;
            });

            html += `</tbody></table>`;
            document.getElementById('contenido').innerHTML = html;
        })
        .catch(err => {
            console.error('Error cargando mascotas:', err);
            document.getElementById('contenido').innerHTML = '<p class="text-danger">Error cargando mascotas.</p>';
        });
}

// FORMULARIO MASCOTA
function mostrarFormularioMascota() {
    const template = document.getElementById('formMascotaTemplate');
    const clone = template.content.cloneNode(true);
    const contenido = document.getElementById('contenido');
    contenido.innerHTML = '';
    contenido.appendChild(clone);
    cargarSelectPropietarios();
}

// SELECT PROPIETARIOS
function cargarSelectPropietarios() {
    fetch(`${API}/propietarios`)
        .then(r => r.json())
        .then(data => {
            const select = document.getElementById('idPropietario');
            select.innerHTML = '<option value="">Seleccione propietario</option>';
            data.forEach(p => {
                const option = document.createElement('option');
                option.value = p.idPropietario;
                option.textContent = `${p.nombres} ${p.apellidos}`;
                select.appendChild(option);
            });
        });
}

// GUARDAR / EDITAR
function guardarMascota(e) {
    e.preventDefault();

    const id = document.getElementById('idMascota').value;
    const idProp = document.getElementById('idPropietario').value;

    if (!idProp) {
        alert('Debe seleccionar un propietario');
        return;
    }

    const mascota = {
        nombre: document.getElementById('nombre').value,
        especie: document.getElementById('especie').value,
        raza: document.getElementById('raza').value,
        sexo: document.getElementById('sexo').value,
        fechaNacimiento: document.getElementById('fechaNacimiento').value || null,
        color: document.getElementById('color').value,
        pesoActual: parseFloat(document.getElementById('pesoActual').value) || null,
        propietario: {
            idPropietario: Number(idProp)
        }
    };

    const metodo = id ? 'PUT' : 'POST';
    const url = id ? `${API}/mascotas/${id}` : `${API}/mascotas`;

    fetch(url, {
        method: metodo,
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(mascota)
    })
    .then(r => {
        if (!r.ok) throw new Error('Error al guardar');
        cargarMascotas();
    })
    .catch(err => alert('Error: ' + err.message));
}

// EDITAR
function editarMascota(m) {
    mostrarFormularioMascota();

    document.getElementById('idMascota').value = m.idMascota;
    document.getElementById('nombre').value = m.nombre || '';
    document.getElementById('especie').value = m.especie || '';
    document.getElementById('raza').value = m.raza || '';

    document.getElementById('sexo').value =
        m.sexo === 'Macho' ? 'M' :
        m.sexo === 'Hembra' ? 'H' : (m.sexo || 'M');

    document.getElementById('fechaNacimiento').value =
        m.fechaNacimiento ? m.fechaNacimiento.split('T')[0] : '';

    document.getElementById('color').value = m.color || '';
    document.getElementById('pesoActual').value = m.pesoActual || '';

    setTimeout(() => {
        if (m.propietario) {
            document.getElementById('idPropietario').value = m.propietario.idPropietario;
        }
    }, 300);
}

// ELIMINAR
function eliminarMascota(id) {
    if (!confirm('¿Eliminar mascota?')) return;

    fetch(`${API}/mascotas/${id}`, { method: 'DELETE' })
        .then(r => {
            if (!r.ok) throw new Error('Error al eliminar');
            cargarMascotas();
        })
        .catch(err => alert('Error: ' + err.message));
}

// PROPIETARIOS
function cargarPropietarios() {
    document.getElementById('titulo').innerText = 'Propietarios';

    fetch(`${API}/propietarios`)
        .then(r => r.json())
        .then(data => {
            let html = `<ul class="list-group">`;
            data.forEach(p => {
                html += `<li class="list-group-item">
                    ${p.nombres} ${p.apellidos}
                    <b>Tel:</b> ${p.telefono || ''}
                </li>`;
            });
            html += `</ul>`;
            document.getElementById('contenido').innerHTML = html;
        })
        .catch(err => {
            document.getElementById('contenido').innerHTML = '<p class="text-danger">Error cargando propietarios.</p>';
        });
}

// VETERINARIOS
function cargarVeterinarios() {
    document.getElementById('titulo').innerText = 'Veterinarios';

    fetch(`${API}/veterinarios`)
        .then(r => r.json())
        .then(data => {
            let html = `<ul class="list-group">`;
            data.forEach(v => {
                html += `<li class="list-group-item">
                    ${v.nombres} ${v.apellidos} - ${v.especialidad || ''}
                </li>`;
            });
            html += `</ul>`;
            document.getElementById('contenido').innerHTML = html;
        })
        .catch(err => {
            document.getElementById('contenido').innerHTML = '<p class="text-danger">Error cargando veterinarios.</p>';
        });
}