import { ErrorCampo } from '/js/errorClass.js';

document.addEventListener("DOMContentLoaded", () => {

    // Captura de elementos
    const formulario = document.getElementById("formulario");

    const nombre = document.getElementById("nombre");
    const errorNombre = document.getElementById("error-nombre");

    const provincia = document.getElementById("provincia");
    const errorProvincia = document.getElementById("error-provincia");

    const email = document.getElementById("email");
    const errorEmail = document.getElementById("error-email");

    const username = document.getElementById("username");
    const errorUsername = document.getElementById("error-username");

    let listaErrores = [];

    //Validaciones

    const validarNombre = () => {
        if (nombre.value.trim() === "") {
            let error = new ErrorCampo(nombre, "El nombre es obligatorio");
            listaErrores.push(error);
            errorNombre.textContent = error.mensaje;
            return nombre;
        }
        errorNombre.textContent = "";
        return null;
    };

    const validarProvincia = () => {
        if (provincia.value === "") {
            let error = new ErrorCampo(provincia, "Debe seleccionar una provincia de residencia");
            listaErrores.push(error);
            errorProvincia.textContent = error.mensaje;
            return provincia;
        }
        errorProvincia.textContent = "";
        return null;
    };

    const validarEmail = () => {
        const regexEmail = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        if (!regexEmail.test(email.value)) {
            let error = new ErrorCampo(email, "Formato de email no válido");
            listaErrores.push(error);
            errorEmail.textContent = error.mensaje;
            return email;
        }
        errorEmail.textContent = "";
        return null;
    };

    const validarUsername = () => {
        if (username.value.trim() === "") {
            let error = new ErrorCampo(username, "El alias de usuario es obligatorio");
            listaErrores.push(error);
            errorUsername.textContent = error.mensaje;
            return username;
        }
        errorUsername.textContent = "";
        return null;
    };


    // Validación del formulario

    const validarFormulario = () => {

        listaErrores = [];

        let validaciones = [
            validarNombre(),
            validarProvincia(),
            validarEmail(),
            validarUsername(),
        ];

        for (let e of validaciones) {
            if (e !== null) {
                e.focus();
                return false;
            }
        }

        return true;
    };

    // Envío formulario

    formulario.addEventListener("submit", (e) => {
        if (!validarFormulario()) {
            e.preventDefault();
        }
    });

});