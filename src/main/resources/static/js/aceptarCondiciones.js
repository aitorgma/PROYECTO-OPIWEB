document.getElementById("condiciones").addEventListener("click", function(e) {
    // Marcamos el checkbox primero
    this.checked = true;

    // Mostramos el confirm
    const aceptar = confirm("¿Quieres leer las condiciones antes de aceptar?");

    if (aceptar) {
        // Abrimos la ventana si el usuario acepta
        const ventana = window.open("/public/condiciones?popup=true", "_blank", "width=800,height=600");

        if (!ventana) {
            alert("Tu navegador ha bloqueado el popup. Por favor, permite ventanas emergentes para este sitio.");
        }

    } else {
        // Usuario no aceptó y desmarcamos el checkbox
        this.checked = false;
    }
});
