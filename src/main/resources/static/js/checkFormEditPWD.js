import { ErrorCampo } from '/js/errorClass.js';

document.addEventListener("DOMContentLoaded", () => {

    const formulario = document.getElementById("formulario");

    // Captura de elmentos
    const passwordActual = document.getElementById("passwordActual");
    const errorPasswordActual = document.getElementById("error-passwordActual");

    const nuevaPassword = document.getElementById("nuevaPassword");
    const errorNuevaPassword = document.getElementById("error-nuevaPassword");

    const confirmarPassword = document.getElementById("confirmarPassword");
    const errorConfirmarPassword = document.getElementById("error-confirmarPassword");

    let listaErrores = [];

    // Validaciones

    const validarPasswordActual = () => {
        if (passwordActual.value.trim() === "") {
            let error = new ErrorCampo(passwordActual, "Debe introducir su contraseña actual");
            listaErrores.push(error);
            errorPasswordActual.textContent = error.mensaje;
            return passwordActual;
        }
        errorPasswordActual.textContent = "";
        return null;
    };

    const validarNuevaPassword = () => {
        if (nuevaPassword.value.trim().length < 4) {
            let error = new ErrorCampo(nuevaPassword, "La nueva contraseña debe tener mínimo 6 caracteres");
            listaErrores.push(error);
            errorNuevaPassword.textContent = error.mensaje;
            return nuevaPassword;
        }
        errorNuevaPassword.textContent = "";
        return null;
    };

    const validarConfirmacion = () => {
        if (confirmarPassword.value.trim() === "") {
            let error = new ErrorCampo(confirmarPassword, "Debe confirmar la nueva contraseña");
            listaErrores.push(error);
            errorConfirmarPassword.textContent = error.mensaje;
            return confirmarPassword;
        }

        if (confirmarPassword.value !== nuevaPassword.value) {
            let error = new ErrorCampo(confirmarPassword, "Las contraseñas no coinciden");
            listaErrores.push(error);
            errorConfirmarPassword.textContent = error.mensaje;
            return confirmarPassword;
        }

        errorConfirmarPassword.textContent = "";
        return null;
    };

    // Validar formulario

    const validarFormulario = () => {
        listaErrores = [];

        let validaciones = [
            validarPasswordActual(),
            validarNuevaPassword(),
            validarConfirmacion()
        ];

        for (let campo of validaciones) {
            if (campo !== null) {
                campo.focus();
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