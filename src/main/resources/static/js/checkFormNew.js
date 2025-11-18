import { ErrorCampo } from '/js/errorClass.js';

document.addEventListener("DOMContentLoaded", () => {

    // Captura de elementos
    const formulario = document.getElementById("formulario");

    const nombre = document.getElementById("nombre");
    const errorNombre = document.getElementById("error-nombre");

    const primerApellido = document.getElementById("primerApellido");
    const errorPrimerApellido = document.getElementById("error-primerApellido");

    const segundoApellido = document.getElementById("segundoApellido");
    const errorSegundoApellido = document.getElementById("error-segundoApellido");

    const dni = document.getElementById("dni");
    const errorDni = document.getElementById("error-dni");

    const fechaNacimiento = document.getElementById("fecha_nacimiento");
    const errorFechaNacimiento = document.getElementById("error-fecha_nacimiento");

    const provincia = document.getElementById("provincia");
    const errorProvincia = document.getElementById("error-provincia");

    const email = document.getElementById("email");
    const errorEmail = document.getElementById("error-email");

    const username = document.getElementById("username");
    const errorUsername = document.getElementById("error-username");

    const password = document.getElementById("password");
    const errorPassword = document.getElementById("error-password");

    const condiciones = document.getElementById("condiciones");
    const errorCondiciones = document.getElementById("errorCondiciones");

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

    const validarPrimerApellido = () => {
        if (primerApellido.value.trim() === "") {
            let error = new ErrorCampo(primerApellido, "El primer apellido es obligatorio");
            listaErrores.push(error);
            errorPrimerApellido.textContent = error.mensaje;
            return primerApellido;
        }
        errorPrimerApellido.textContent = "";
        return null;
    };

    const validarSegundoApellido = () => {
        if (segundoApellido.value.trim() === "") {
            let error = new ErrorCampo(segundoApellido, "El segundo apellido es obligatorio");
            listaErrores.push(error);
            errorSegundoApellido.textContent = error.mensaje;
            return segundoApellido;
        }
        errorSegundoApellido.textContent = "";
        return null;
    };

    const validarDni = () => {
        const regexDni = /^[0-9]{8}[A-Za-z]$/;
        if (!regexDni.test(dni.value)) {
            let error = new ErrorCampo(dni, "Formato DNI incorrecto. Teclee los números y la letra sin espacios ni guiones");
            listaErrores.push(error);
            errorDni.textContent = error.mensaje;
            return dni;
        }
        //Validación de la letra para entorno de Producción para las pruebas no lo activamos
        /* const numero = parseInt(dni.value.substring(0, 8), 10);
         const letraIntroducida = dni.value.charAt(8).toUpperCase();
         const letras = "TRWAGMYFPDXBNJZSQVHLCKE";
         const letraCorrecta = letras[numero % 23];
     
         if (letraIntroducida !== letraCorrecta) {
             let error = new ErrorCampo(dni,`La letra del DNI no es correcta.`);
             listaErrores.push(error);
             errorDni.textContent = error.mensaje;
             return dni;
         }*/
        errorDni.textContent = "";
        return null;
    };

    const validarFechaNacimiento = () => {
        if (fechaNacimiento.value.trim() === "") {
            let error = new ErrorCampo(fechaNacimiento, "La fecha de nacimiento es obligatoria");
            listaErrores.push(error);
            errorFechaNacimiento.textContent = error.mensaje;
            return fechaNacimiento;
        }
        errorFechaNacimiento.textContent = "";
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

    const validarPassword = () => {
        if (password.value.trim().length < 6) {
            let error = new ErrorCampo(password, "La contraseña debe tener como mínimo 6 caracteres");
            listaErrores.push(error);
            errorPassword.textContent = error.mensaje;
            return password;
        }
        errorPassword.textContent = "";
        return null;
    };
    const validarCheckBox = () => {
        if (!condiciones.checked) {
            let error = new ErrorCampo(condiciones, "Debes aceptar las condiciones.")
            listaErrores.push(error);
            errorCondiciones.textContent = error.mensaje;
            return condiciones;
        }
        errorCondiciones.textContent = "";
        return null;
    }

    // Validación del formulario

    const validarFormulario = () => {

        listaErrores = [];

        let validaciones = [
            validarNombre(),
            validarPrimerApellido(),
            validarSegundoApellido(),
            validarDni(),
            validarFechaNacimiento(),
            validarProvincia(),
            validarEmail(),
            validarUsername(),
            validarPassword(),
            validarCheckBox()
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