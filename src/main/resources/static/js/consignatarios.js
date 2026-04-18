$(document).ready(function () {

    const consignatarioForm = $('#consignatarioForm');
    const editConsignatarioForm = $('#editConsignatarioForm');
    const alertContainer = $('#alertContainer');
    const consignatariosTableBody = $('#consignatariosTableBody');
    const tableSpinnerContainer = $('#tableSpinnerContainer');

    const saveConsignatarioBtn = $('#saveConsignatarioBtn');
    const saveConsignatarioSpinner = $('#saveConsignatarioSpinner');
    const saveConsignatarioBtnText = $('#saveConsignatarioBtnText');

    const updateConsignatarioBtn = $('#updateConsignatarioBtn');
    const updateConsignatarioSpinner = $('#updateConsignatarioSpinner');
    const updateConsignatarioBtnText = $('#updateConsignatarioBtnText');

    const editConsignatarioModalElement = document.getElementById('editConsignatarioModal');
    const editConsignatarioModal = new bootstrap.Modal(editConsignatarioModalElement);

    function showAlert(message, type = 'success') {
        const alertHtml = `
            <div class="alert alert-${type} alert-dismissible fade show" role="alert">
                ${message}
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Cerrar"></button>
            </div>
        `;

        alertContainer.html(alertHtml);
    }

    function resetConsignatarioForm() {
        consignatarioForm[0].reset();
    }

    function toggleSaveButtonLoading(isLoading) {
        saveConsignatarioBtn.prop('disabled', isLoading);
        saveConsignatarioSpinner.toggleClass('d-none', !isLoading);
        saveConsignatarioBtnText.text(isLoading ? 'Guardando...' : 'Guardar consignatario');
    }

    function toggleUpdateButtonLoading(isLoading) {
        updateConsignatarioBtn.prop('disabled', isLoading);
        updateConsignatarioSpinner.toggleClass('d-none', !isLoading);
        updateConsignatarioBtnText.text(isLoading ? 'Actualizando...' : 'Actualizar consignatario');
    }

    function toggleTableLoading(isLoading) {
        tableSpinnerContainer.toggleClass('d-none', !isLoading);
    }

    function formatDate(dateString) {
        const date = new Date(dateString);

        return date.toLocaleString('es-MX', {
            day: '2-digit',
            month: '2-digit',
            year: 'numeric',
            hour: '2-digit',
            minute: '2-digit',
            second: '2-digit'
        });
    }

    function buildActivoBadge(consignatarioActivo) {
        return consignatarioActivo
            ? '<span class="badge bg-success">Sí</span>'
            : '<span class="badge bg-danger">No</span>';
    }

    function buildConsignatarioRow(consignatario) {
        return `
            <tr>
                <td>${consignatario.clienteId}</td>
                <td>${consignatario.consignatarioId}</td>
                <td>${consignatario.consignatarioNombre}</td>
                <td>${buildActivoBadge(consignatario.consignatarioActivo)}</td>
                <td>${formatDate(consignatario.consignatarioFechaCreacion)}</td>
                <td>
                    <button type="button"
                            class="btn btn-sm btn-outline-primary edit-consignatario-btn"
                            data-cliente-id="${consignatario.clienteId}"
                            data-consignatario-id="${consignatario.consignatarioId}"
                            data-nombre="${consignatario.consignatarioNombre}"
                            data-activo="${consignatario.consignatarioActivo}">
                        Editar
                    </button>
                </td>
            </tr>
        `;
    }

    function renderConsignatariosTable(consignatarios) {
        consignatariosTableBody.empty();

        if (!consignatarios || consignatarios.length === 0) {
            consignatariosTableBody.html(`
                <tr>
                    <td colspan="6" class="text-center text-muted">No hay consignatarios registrados.</td>
                </tr>
            `);
            return;
        }

        consignatarios.forEach(consignatario => {
            consignatariosTableBody.append(buildConsignatarioRow(consignatario));
        });
    }

    function loadConsignatarios() {
        toggleTableLoading(true);

        $.ajax({
            url: '/api/v1/consignatarios',
            method: 'GET',
            success: function (response) {
                renderConsignatariosTable(response.data);
            },
            error: function (xhr) {
                const response = xhr.responseJSON;
                const message = response?.message || 'Ocurrió un error al cargar los consignatarios.';
                showAlert(message, 'danger');
            },
            complete: function () {
                toggleTableLoading(false);
            }
        });
    }

    function validateConsignatarioForm(clienteId, nombre, activo) {

        if (!clienteId || Number(clienteId) <= 0) {
            showAlert('El ID del cliente debe ser mayor a cero.', 'danger');
            return false;
        }

        if (!nombre || nombre.trim().length < 2) {
            showAlert('El nombre del consignatario debe tener al menos 2 caracteres.', 'danger');
            return false;
        }

        if (nombre.trim().length > 255) {
            showAlert('El nombre del consignatario no puede exceder 255 caracteres.', 'danger');
            return false;
        }

        if (activo === '') {
            showAlert('Debes seleccionar si el consignatario está activo.', 'danger');
            return false;
        }

        return true;
    }

    consignatarioForm.on('submit', function (e) {
        e.preventDefault();

        const clienteId = $('#clienteId').val();
        const consignatarioNombre = $('#consignatarioNombre').val();
        const consignatarioActivo = $('#consignatarioActivo').val();

        if (!validateConsignatarioForm(clienteId, consignatarioNombre, consignatarioActivo)) {
            return;
        }

        const requestData = {
            clienteId: Number(clienteId),
            consignatarioNombre: consignatarioNombre.trim(),
            consignatarioActivo: consignatarioActivo === 'true'
        };

        toggleSaveButtonLoading(true);

        $.ajax({
            url: '/api/v1/consignatarios',
            method: 'POST',
            contentType: 'application/json',
            data: JSON.stringify(requestData),

            success: function (response) {
                showAlert(response.message, 'success');
                resetConsignatarioForm();
                loadConsignatarios();
            },

            error: function (xhr) {
                const response = xhr.responseJSON;
                const message = response?.message || 'Ocurrió un error al agregar el consignatario.';
                showAlert(message, 'danger');
            },

            complete: function () {
                toggleSaveButtonLoading(false);
            }
        });
    });

    $(document).on('click', '.edit-consignatario-btn', function () {
        const clienteId = $(this).data('cliente-id');
        const consignatarioId = $(this).data('consignatario-id');
        const consignatarioNombre = $(this).data('nombre');
        const consignatarioActivo = $(this).data('activo');

        $('#originalClienteId').val(clienteId);
        $('#editClienteId').val(clienteId);
        $('#editConsignatarioId').val(consignatarioId);
        $('#editConsignatarioNombre').val(consignatarioNombre);
        $('#editConsignatarioActivo').val(String(consignatarioActivo));

        editConsignatarioModal.show();
    });

    editConsignatarioForm.on('submit', function (e) {
        e.preventDefault();

        const originalClienteId = $('#originalClienteId').val();
        const clienteId = $('#editClienteId').val();
        const consignatarioId = $('#editConsignatarioId').val();
        const consignatarioNombre = $('#editConsignatarioNombre').val();
        const consignatarioActivo = $('#editConsignatarioActivo').val();

        if (!validateConsignatarioForm(clienteId, consignatarioNombre, consignatarioActivo)) {
            return;
        }

        const requestData = {
            clienteId: Number(clienteId),
            consignatarioNombre: consignatarioNombre.trim(),
            consignatarioActivo: consignatarioActivo === 'true'
        };

        const clienteCambio = Number(originalClienteId) !== Number(clienteId);

        let url;

        if (clienteCambio) {
            url = `/api/v1/consignatarios/${consignatarioId}/reasignar/${originalClienteId}`;
        } else {
            url = `/api/v1/consignatarios/${consignatarioId}`;
        }

        toggleUpdateButtonLoading(true);

        $.ajax({
            url: url,
            method: 'PUT',
            contentType: 'application/json',
            data: JSON.stringify(requestData),

            success: function (response) {
                editConsignatarioModal.hide();
                showAlert(response.message, 'success');
                loadConsignatarios();
            },

            error: function (xhr) {
                const response = xhr.responseJSON;
                const message = response?.message || 'Ocurrió un error al actualizar el consignatario.';
                showAlert(message, 'danger');
            },

            complete: function () {
                toggleUpdateButtonLoading(false);
            }
        });
    });

    loadConsignatarios();

});