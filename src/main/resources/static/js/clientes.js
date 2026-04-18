$(document).ready(function () {

    const clienteForm = $('#clienteForm');
    const editClienteForm = $('#editClienteForm');
    const alertContainer = $('#alertContainer');
    const clientesTableBody = $('#clientesTableBody');
    const tableSpinnerContainer = $('#tableSpinnerContainer');

    const saveClienteBtn = $('#saveClienteBtn');
    const saveClienteSpinner = $('#saveClienteSpinner');
    const saveClienteBtnText = $('#saveClienteBtnText');

    const updateClienteBtn = $('#updateClienteBtn');
    const updateClienteSpinner = $('#updateClienteSpinner');
    const updateClienteBtnText = $('#updateClienteBtnText');

    const editClienteModalElement = document.getElementById('editClienteModal');
    const editClienteModal = new bootstrap.Modal(editClienteModalElement);

    // Shows Bootstrap alert dynamically
    function showAlert(message, type = 'success') {
        const alertHtml = `
            <div class="alert alert-${type} alert-dismissible fade show" role="alert">
                ${message}
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Cerrar"></button>
            </div>
        `;

        alertContainer.html(alertHtml);
    }

    // Clears add client form
    function resetClienteForm() {
        clienteForm[0].reset();
    }

    // Enables or disables loading state for create button
    function toggleSaveButtonLoading(isLoading) {
        saveClienteBtn.prop('disabled', isLoading);
        saveClienteSpinner.toggleClass('d-none', !isLoading);
        saveClienteBtnText.text(isLoading ? 'Guardando...' : 'Guardar cliente');
    }

    // Enables or disables loading state for update button
    function toggleUpdateButtonLoading(isLoading) {
        updateClienteBtn.prop('disabled', isLoading);
        updateClienteSpinner.toggleClass('d-none', !isLoading);
        updateClienteBtnText.text(isLoading ? 'Actualizando...' : 'Actualizar cliente');
    }

    // Shows or hides table spinner
    function toggleTableLoading(isLoading) {
        tableSpinnerContainer.toggleClass('d-none', !isLoading);
    }

    // Formats ISO date into readable local format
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

    // Creates badge HTML for active status
    function buildActivoBadge(clienteActivo) {
        return clienteActivo
            ? '<span class="badge bg-success">Sí</span>'
            : '<span class="badge bg-danger">No</span>';
    }

    // Builds table row HTML dynamically
    function buildClienteRow(cliente) {
        return `
            <tr>
                <td>${cliente.clienteId}</td>
                <td>${cliente.clienteNombre}</td>
                <td>${buildActivoBadge(cliente.clienteActivo)}</td>
                <td>${formatDate(cliente.clienteFechaCreacion)}</td>
                <td>
                    <button type="button"
                            class="btn btn-sm btn-outline-primary edit-cliente-btn"
                            data-id="${cliente.clienteId}"
                            data-nombre="${cliente.clienteNombre}"
                            data-activo="${cliente.clienteActivo}">
                        Editar
                    </button>
                </td>
            </tr>
        `;
    }

    // Renders client table body dynamically
    function renderClientesTable(clientes) {
        clientesTableBody.empty();

        if (!clientes || clientes.length === 0) {
            clientesTableBody.html(`
                <tr>
                    <td colspan="5" class="text-center text-muted">No hay clientes registrados.</td>
                </tr>
            `);
            return;
        }

        clientes.forEach(cliente => {
            clientesTableBody.append(buildClienteRow(cliente));
        });
    }

    // Loads latest 5 clients dynamically from API
    function loadClientes() {
        toggleTableLoading(true);

        $.ajax({
            url: '/api/v1/clientes',
            method: 'GET',
            success: function (response) {
                renderClientesTable(response.data);
            },
            error: function (xhr) {
                const response = xhr.responseJSON;
                const message = response?.message || 'Ocurrió un error al cargar los clientes.';
                showAlert(message, 'danger');
            },
            complete: function () {
                toggleTableLoading(false);
            }
        });
    }

    // Simple frontend validation for create/edit form
    function validateClienteForm(nombre, activo) {

        if (!nombre || nombre.trim().length < 2) {
            showAlert('El nombre del cliente debe tener al menos 2 caracteres.', 'danger');
            return false;
        }

        if (nombre.trim().length > 255) {
            showAlert('El nombre del cliente no puede exceder 255 caracteres.', 'danger');
            return false;
        }

        if (activo === '') {
            showAlert('Debes seleccionar si el cliente está activo.', 'danger');
            return false;
        }

        return true;
    }

    // Handles create client form submission
    clienteForm.on('submit', function (e) {
        e.preventDefault();

        const clienteNombre = $('#clienteNombre').val();
        const clienteActivo = $('#clienteActivo').val();

        if (!validateClienteForm(clienteNombre, clienteActivo)) {
            return;
        }

        const requestData = {
            clienteNombre: clienteNombre.trim(),
            clienteActivo: clienteActivo === 'true'
        };

        toggleSaveButtonLoading(true);

        $.ajax({
            url: '/api/v1/clientes',
            method: 'POST',
            contentType: 'application/json',
            data: JSON.stringify(requestData),

            success: function (response) {
                showAlert(response.message, 'success');
                resetClienteForm();
                loadClientes();
            },

            error: function (xhr) {
                const response = xhr.responseJSON;
                const message = response?.message || 'Ocurrió un error al agregar el cliente.';
                showAlert(message, 'danger');
            },

            complete: function () {
                toggleSaveButtonLoading(false);
            }
        });
    });

    // Opens edit modal and fills fields with selected row data
    $(document).on('click', '.edit-cliente-btn', function () {

        const clienteId = $(this).data('id');
        const clienteNombre = $(this).data('nombre');
        const clienteActivo = $(this).data('activo');

        $('#editClienteId').val(clienteId);
        $('#editClienteNombre').val(clienteNombre);
        $('#editClienteActivo').val(String(clienteActivo));

        editClienteModal.show();
    });

    // Handles update client form submission
    editClienteForm.on('submit', function (e) {
        e.preventDefault();

        const clienteId = $('#editClienteId').val();
        const clienteNombre = $('#editClienteNombre').val();
        const clienteActivo = $('#editClienteActivo').val();

        if (!validateClienteForm(clienteNombre, clienteActivo)) {
            return;
        }

        const requestData = {
            clienteNombre: clienteNombre.trim(),
            clienteActivo: clienteActivo === 'true'
        };

        toggleUpdateButtonLoading(true);

        $.ajax({
            url: `/api/v1/clientes/${clienteId}`,
            method: 'PUT',
            contentType: 'application/json',
            data: JSON.stringify(requestData),

            success: function (response) {
                editClienteModal.hide();
                showAlert(response.message, 'success');
                loadClientes();
            },

            error: function (xhr) {
                const response = xhr.responseJSON;
                const message = response?.message || 'Ocurrió un error al actualizar el cliente.';
                showAlert(message, 'danger');
            },

            complete: function () {
                toggleUpdateButtonLoading(false);
            }
        });
    });

    // Initial dynamic table load
    loadClientes();

});