document.addEventListener("DOMContentLoaded", () => {

    const form = document.querySelector("form");

    // Campos
    const nombre = document.getElementById("nombre");
    const email = document.getElementById("email");
    const tipo = document.getElementById("tipo");
    const comentarios = document.getElementById("comentarios");
    const condiciones = document.getElementById("condiciones");

    // Divs de error
    const errNombre = document.getElementById("errorNombre");
    const errEmail = document.getElementById("errorEmail");
    const errTipo = document.getElementById("errorTipo");
    const errComentarios = document.getElementById("errorComentarios");
    const errCondiciones = document.getElementById("errorCondiciones");

    const validar = () => {
        let ok = true;

        // Borramos mensajes
        errNombre.textContent = "";
        errEmail.textContent = "";
        errTipo.textContent = "";
        errComentarios.textContent = "";
        errCondiciones.textContent = "";

        // Validar nombre
        if (nombre.value.trim().length < 3) {
            errNombre.textContent = "El nombre debe tener al menos 3 caracteres.";
            ok = false;
        }

        // Validar email
        const patronEmail = /^[^@\s]+@[^@\s]+\.[^@\s]+$/;
        if (!patronEmail.test(email.value.trim())) {
            errEmail.textContent = "Introduce un email válido.";
            ok = false;
        }

        // Validar motivo
        if (tipo.value === "") {
            errTipo.textContent = "Debes seleccionar un motivo.";
            ok = false;
        }

        // Validar comentarios
        if (comentarios.value.trim().length < 10) {
            errComentarios.textContent = "Escribe al menos 10 caracteres.";
            ok = false;
        }

        // Validar condiciones
        if (!condiciones.checked) {
            errCondiciones.textContent = "Debes aceptar las condiciones.";
            ok = false;
        }

        return ok;
    };

    form.addEventListener("submit", e => {
        if (!validar()) {
            e.preventDefault();
            window.scrollTo({ top: 0, behavior: "smooth" });
        }
    });

});
