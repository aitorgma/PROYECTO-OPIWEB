document.addEventListener("DOMContentLoaded", () => {
    const select = document.getElementById("categoria");
    if (select) {
        select.addEventListener("change", () => {
            if (select.value === "") {
                window.location.href = "/question/list";
            } else {
                window.location.href = "/question/findByCategoria/" + select.value;
            }
        });
    }
});