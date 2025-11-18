//Función para añadir nuevas opciones en la encuesta
document.addEventListener('DOMContentLoaded', function () {
    const container = document.getElementById('opciones-container');
    const addButton = document.getElementById('add-opcion');

    addButton.addEventListener('click', function () {
        const index = container.querySelectorAll('.opcion-item').length;
        const newOpcion = document.createElement('div');
        newOpcion.classList.add('input-group', 'mb-2', 'opcion-item');
        newOpcion.innerHTML = `
            <input type="text" name="opciones[${index}]" class="form-control" placeholder="Introduce una opción" required>
            <button type="button" class="btn btn-danger btn-remove-opcion">X</button>
        `;
        container.appendChild(newOpcion);
    });

    container.addEventListener('click', function (e) {
        if (e.target.classList.contains('btn-remove-opcion')) {
            e.target.closest('.opcion-item').remove();

            // Reindexar los nombres después de eliminar
            container.querySelectorAll('.opcion-item input').forEach((input, i) => {
                input.name = `opciones[${i}]`;
            });
        }
    });
});