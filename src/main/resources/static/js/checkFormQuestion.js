import { ErrorCampo } from '/js/errorClass.js';

document.addEventListener('DOMContentLoaded', () => {

    const formulario = document.querySelector("form.needs-validation");

    const titulo = document.getElementById("titulo");
    const errorTitulo = document.getElementById("errorTitulo");

    const pregunta = document.getElementById("pregunta");
    const errorPregunta = document.getElementById("errorPregunta");

    const opcionesContainer = document.getElementById("opciones-container");
    const errorOpciones = document.getElementById("errorOpciones");

    // Validaciones

    const validarTitulo = () => {
        if (titulo.value.trim() === "") {
            const err = new ErrorCampo(titulo, "El título es obligatorio");
            errorTitulo.textContent = err.mensaje;
            return titulo;
        }
        errorTitulo.textContent = "";
        return null;
    };

    const validarPregunta = () => {
        if (pregunta.value.trim() === "") {
            const err = new ErrorCampo(pregunta, "La pregunta es obligatoria");
            errorPregunta.textContent = err.mensaje;
            return pregunta;
        }
        errorPregunta.textContent = "";
        return null;
    };

    const validarOpciones = () => {
        const opciones = opcionesContainer.querySelectorAll("input[name^='opciones']");
        const opcionesValidas = Array.from(opciones).filter(o => o.value.trim() !== "");

        if (opcionesValidas.length < 2) {
            const err = new ErrorCampo(opcionesContainer, "Debes introducir al menos 2 opciones válidas");
            errorOpciones.textContent = err.mensaje;
            return opcionesContainer;
        }
        errorOpciones.textContent = "";
        return null;
    };

    // Validar formulario

    const validarFormulario = () => {
        const errores = [
            validarTitulo(),
            validarPregunta(),
            validarOpciones()
        ];

        // Primer error encontrado
        const primerError = errores.find(e => e !== null);
        if (primerError) {
            primerError.focus();
            return false;
        }

        return true;
    };

    formulario.addEventListener("submit", (e) => {
        if (!validarFormulario()) {
            e.preventDefault();
        }
    });

});
