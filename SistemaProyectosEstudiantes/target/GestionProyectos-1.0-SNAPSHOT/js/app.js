// =============================================
//  Sistema de Gestión de Proyectos - UCompensar
//  Archivo: js/app.js
// =============================================

const BASE = 'http://localhost:8080/GestionProyectos/api';

// -----------------------------------------------
// UTILIDADES GENERALES
// -----------------------------------------------

/**
 * Muestra un mensaje flotante de éxito o error.
 * @param {string} texto - Mensaje a mostrar
 * @param {boolean} esError - true para rojo, false para verde
 */
function showMsg(texto, esError = false) {
    const el = document.getElementById('msg');
    el.textContent = texto;
    el.className = esError ? 'error' : '';
    el.style.display = 'block';
    setTimeout(() => (el.style.display = 'none'), 3000);
}

/**
 * Wrapper de fetch que siempre envía y espera JSON.
 * @param {string} url - Ruta relativa al BASE
 * @param {object} opciones - Opciones de fetch (method, body, etc.)
 * @returns {{ ok: boolean, data: any }}
 */
async function apiFetch(url, opciones = {}) {
    const resp = await fetch(BASE + url, {
        headers: { 'Content-Type': 'application/json' },
        ...opciones,
    });
    const txt = await resp.text();
    try {
        return { ok: resp.ok, data: JSON.parse(txt) };
    } catch {
        return { ok: resp.ok, data: txt };
    }
}

/**
 * Limpia los campos de un formulario dado sus IDs.
 * @param {string[]} ids - Array de IDs de inputs/selects
 */
function limpiarCampos(ids) {
    ids.forEach((id) => (document.getElementById(id).value = ''));
}

// -----------------------------------------------
// NAVEGACIÓN ENTRE SECCIONES
// -----------------------------------------------

/**
 * Muestra la sección correspondiente y carga sus datos.
 * @param {string} seccion - Nombre de la sección
 */
function mostrar(seccion) {
    document.querySelectorAll('.section').forEach((s) => s.classList.remove('active'));
    document.querySelectorAll('nav button').forEach((b) => b.classList.remove('active'));
    document.getElementById('sec-' + seccion).classList.add('active');
    event.target.classList.add('active');

    if (seccion === 'estudiantes') cargarEstudiantes();
    if (seccion === 'docentes') cargarDocentes();
    if (seccion === 'proyectos') {
        cargarProyectos();
        cargarDocentesSelect();
    }
    if (seccion === 'actividades') {
        cargarActividades();
        cargarProyectosSelect();
    }
    if (seccion === 'entregables') {
        cargarEntregables();
        cargarActividadesSelect();
        cargarEstudiantesSelect();
    }
}

// -----------------------------------------------
// ESTUDIANTES
// -----------------------------------------------

async function cargarEstudiantes() {
    const { data } = await apiFetch('/estudiantes');
    const tbody = document.getElementById('tabla-estudiantes');
    tbody.innerHTML = data
        .map(
            (e) => `
        <tr>
            <td>${e.idEstudiante}</td>
            <td>${e.nombre}</td>
            <td>${e.correo}</td>
            <td>${e.programaAcademico}</td>
            <td>
                <button class="btn btn-danger" onclick="eliminarEstudiante(${e.idEstudiante})">
                    Eliminar
                </button>
            </td>
        </tr>`
        )
        .join('');
}

async function crearEstudiante() {
    const nombre = document.getElementById('est-nombre').value.trim();
    const correo = document.getElementById('est-correo').value.trim();
    const programaAcademico = document.getElementById('est-programa').value.trim();

    if (!nombre || !correo || !programaAcademico) {
        showMsg('Todos los campos son obligatorios', true);
        return;
    }

    const { ok, data } = await apiFetch('/estudiantes', {
        method: 'POST',
        body: JSON.stringify({ nombre, correo, programaAcademico }),
    });

    showMsg(ok ? '✅ ' + data.mensaje : '❌ ' + data.error, !ok);
    if (ok) {
        cargarEstudiantes();
        limpiarCampos(['est-nombre', 'est-correo', 'est-programa']);
    }
}

async function eliminarEstudiante(id) {
    if (!confirm('¿Eliminar este estudiante?')) return;
    const { ok, data } = await apiFetch('/estudiantes?id=' + id, { method: 'DELETE' });
    showMsg(ok ? '✅ ' + data.mensaje : '❌ Error al eliminar', !ok);
    cargarEstudiantes();
}

// -----------------------------------------------
// DOCENTES
// -----------------------------------------------

async function cargarDocentes() {
    const { data } = await apiFetch('/docentes');
    const tbody = document.getElementById('tabla-docentes');
    tbody.innerHTML = data
        .map(
            (d) => `
        <tr>
            <td>${d.idDocente}</td>
            <td>${d.nombre}</td>
            <td>${d.correo}</td>
            <td>${d.area}</td>
            <td>
                <button class="btn btn-danger" onclick="eliminarDocente(${d.idDocente})">
                    Eliminar
                </button>
            </td>
        </tr>`
        )
        .join('');
}

async function crearDocente() {
    const nombre = document.getElementById('doc-nombre').value.trim();
    const correo = document.getElementById('doc-correo').value.trim();
    const area = document.getElementById('doc-area').value.trim();

    if (!nombre || !correo || !area) {
        showMsg('Todos los campos son obligatorios', true);
        return;
    }

    const { ok, data } = await apiFetch('/docentes', {
        method: 'POST',
        body: JSON.stringify({ nombre, correo, area }),
    });

    showMsg(ok ? '✅ ' + data.mensaje : '❌ ' + data.error, !ok);
    if (ok) {
        cargarDocentes();
        limpiarCampos(['doc-nombre', 'doc-correo', 'doc-area']);
    }
}

async function eliminarDocente(id) {
    if (!confirm('¿Eliminar este docente?')) return;
    const { ok, data } = await apiFetch('/docentes?id=' + id, { method: 'DELETE' });
    showMsg(ok ? '✅ ' + data.mensaje : '❌ Error al eliminar', !ok);
    cargarDocentes();
}

/** Llena el <select> de docentes en el formulario de proyectos */
async function cargarDocentesSelect() {
    const { data } = await apiFetch('/docentes');
    const sel = document.getElementById('proy-docente');
    sel.innerHTML =
        '<option value="">-- Seleccionar Docente --</option>' +
        data.map((d) => `<option value="${d.idDocente}">${d.nombre}</option>`).join('');
}

// -----------------------------------------------
// PROYECTOS
// -----------------------------------------------

async function cargarProyectos() {
    const { data } = await apiFetch('/proyectos');
    const tbody = document.getElementById('tabla-proyectos');
    tbody.innerHTML = data
        .map(
            (p) => `
        <tr>
            <td>${p.idProyecto}</td>
            <td>${p.nombre}</td>
            <td>${p.descripcion || ''}</td>
            <td>${p.fechaInicio}</td>
            <td>${p.fechaFin}</td>
            <td>${p.idDocente}</td>
            <td>
                <button class="btn btn-danger" onclick="eliminarProyecto(${p.idProyecto})">
                    Eliminar
                </button>
            </td>
        </tr>`
        )
        .join('');
}

async function crearProyecto() {
    const nombre = document.getElementById('proy-nombre').value.trim();
    const descripcion = document.getElementById('proy-desc').value.trim();
    const fechaInicio = document.getElementById('proy-inicio').value;
    const fechaFin = document.getElementById('proy-fin').value;
    const idDocente = document.getElementById('proy-docente').value;

    if (!nombre || !fechaInicio || !fechaFin || !idDocente) {
        showMsg('Completa todos los campos obligatorios', true);
        return;
    }

    const { ok, data } = await apiFetch('/proyectos', {
        method: 'POST',
        body: JSON.stringify({
            nombre,
            descripcion,
            fechaInicio,
            fechaFin,
            idDocente: parseInt(idDocente),
        }),
    });

    showMsg(ok ? '✅ ' + data.mensaje : '❌ ' + data.error, !ok);
    if (ok) {
        cargarProyectos();
        limpiarCampos(['proy-nombre', 'proy-desc', 'proy-inicio', 'proy-fin']);
        document.getElementById('proy-docente').value = '';
    }
}

async function eliminarProyecto(id) {
    if (!confirm('¿Eliminar este proyecto?')) return;
    const { ok, data } = await apiFetch('/proyectos?id=' + id, { method: 'DELETE' });
    showMsg(ok ? '✅ ' + data.mensaje : '❌ Error al eliminar', !ok);
    cargarProyectos();
}

/** Llena el <select> de proyectos en el formulario de actividades */
async function cargarProyectosSelect() {
    const { data } = await apiFetch('/proyectos');
    const sel = document.getElementById('act-proyecto');
    sel.innerHTML =
        '<option value="">-- Seleccionar Proyecto --</option>' +
        data.map((p) => `<option value="${p.idProyecto}">${p.nombre}</option>`).join('');
}

// -----------------------------------------------
// ACTIVIDADES
// -----------------------------------------------

async function cargarActividades() {
    const { data } = await apiFetch('/actividades');
    const tbody = document.getElementById('tabla-actividades');
    tbody.innerHTML = data
        .map(
            (a) => `
        <tr>
            <td>${a.idActividad}</td>
            <td>${a.nombre}</td>
            <td>${a.descripcion || ''}</td>
            <td>${a.fechaEntrega}</td>
            <td>${a.idProyecto}</td>
            <td>
                <button class="btn btn-danger" onclick="eliminarActividad(${a.idActividad})">
                    Eliminar
                </button>
            </td>
        </tr>`
        )
        .join('');
}

async function crearActividad() {
    const nombre = document.getElementById('act-nombre').value.trim();
    const descripcion = document.getElementById('act-desc').value.trim();
    const fechaEntrega = document.getElementById('act-fecha').value;
    const idProyecto = document.getElementById('act-proyecto').value;

    if (!nombre || !fechaEntrega || !idProyecto) {
        showMsg('Completa todos los campos obligatorios', true);
        return;
    }

    const { ok, data } = await apiFetch('/actividades', {
        method: 'POST',
        body: JSON.stringify({
            nombre,
            descripcion,
            fechaEntrega,
            idProyecto: parseInt(idProyecto),
        }),
    });

    showMsg(ok ? '✅ ' + data.mensaje : '❌ ' + data.error, !ok);
    if (ok) {
        cargarActividades();
        limpiarCampos(['act-nombre', 'act-desc', 'act-fecha']);
        document.getElementById('act-proyecto').value = '';
    }
}

async function eliminarActividad(id) {
    if (!confirm('¿Eliminar esta actividad?')) return;
    const { ok, data } = await apiFetch('/actividades?id=' + id, { method: 'DELETE' });
    showMsg(ok ? '✅ ' + data.mensaje : '❌ Error al eliminar', !ok);
    cargarActividades();
}

/** Llena el <select> de actividades en el formulario de entregables */
async function cargarActividadesSelect() {
    const { data } = await apiFetch('/actividades');
    const sel = document.getElementById('ent-actividad');
    sel.innerHTML =
        '<option value="">-- Actividad --</option>' +
        data.map((a) => `<option value="${a.idActividad}">${a.nombre}</option>`).join('');
}

/** Llena el <select> de estudiantes en el formulario de entregables */
async function cargarEstudiantesSelect() {
    const { data } = await apiFetch('/estudiantes');
    const sel = document.getElementById('ent-estudiante');
    sel.innerHTML =
        '<option value="">-- Estudiante --</option>' +
        data.map((e) => `<option value="${e.idEstudiante}">${e.nombre}</option>`).join('');
}

// -----------------------------------------------
// ENTREGABLES
// -----------------------------------------------

async function cargarEntregables() {
    const { data } = await apiFetch('/entregables');
    const tbody = document.getElementById('tabla-entregables');
    tbody.innerHTML = data
        .map(
            (e) => `
        <tr>
            <td>${e.idEntregable}</td>
            <td>${e.idActividad}</td>
            <td>${e.idEstudiante}</td>
            <td><span class="badge badge-${e.estado}">${e.estado}</span></td>
            <td>${e.fechaSubida || '-'}</td>
            <td>
                <select onchange="cambiarEstado(${e.idEntregable}, this.value, ${e.idActividad}, ${e.idEstudiante})">
                    <option value="">Cambiar estado</option>
                    <option value="pendiente">Pendiente</option>
                    <option value="en_progreso">En Progreso</option>
                    <option value="entregado">Entregado</option>
                </select>
                <button class="btn btn-danger" onclick="eliminarEntregable(${e.idEntregable})">
                    Eliminar
                </button>
            </td>
        </tr>`
        )
        .join('');
}

async function crearEntregable() {
    const idActividad = document.getElementById('ent-actividad').value;
    const idEstudiante = document.getElementById('ent-estudiante').value;
    const estado = document.getElementById('ent-estado').value;
    const fechaSubida = document.getElementById('ent-fecha').value;

    if (!idActividad || !idEstudiante) {
        showMsg('Selecciona una actividad y un estudiante', true);
        return;
    }

    const { ok, data } = await apiFetch('/entregables', {
        method: 'POST',
        body: JSON.stringify({
            idActividad: parseInt(idActividad),
            idEstudiante: parseInt(idEstudiante),
            estado,
            fechaSubida: fechaSubida || null,
        }),
    });

    showMsg(ok ? '✅ ' + data.mensaje : '❌ ' + data.error, !ok);
    if (ok) cargarEntregables();
}

async function cambiarEstado(idEntregable, nuevoEstado, idActividad, idEstudiante) {
    if (!nuevoEstado) return;
    const { ok, data } = await apiFetch('/entregables', {
        method: 'PUT',
        body: JSON.stringify({ idEntregable, estado: nuevoEstado, idActividad, idEstudiante }),
    });
    showMsg(ok ? '✅ Estado actualizado' : '❌ Error al actualizar', !ok);
    cargarEntregables();
}

async function eliminarEntregable(id) {
    if (!confirm('¿Eliminar este entregable?')) return;
    const { ok, data } = await apiFetch('/entregables?id=' + id, { method: 'DELETE' });
    showMsg(ok ? '✅ ' + data.mensaje : '❌ Error al eliminar', !ok);
    cargarEntregables();
}

// -----------------------------------------------
// INICIALIZACIÓN
// -----------------------------------------------
document.addEventListener('DOMContentLoaded', () => {
    cargarEstudiantes();
});