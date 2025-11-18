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

document.addEventListener("DOMContentLoaded", () => {
  const filas = document.querySelectorAll("tbody tr");
  const canvas = document.getElementById("graficaVotos");
  const ctx = canvas.getContext("2d");
  let grafica = null;

  // Inicialmente oculto con opacidad
  canvas.style.opacity = 0;

  filas.forEach((fila) => {
    fila.addEventListener("mouseenter", async () => {
      const id = fila.querySelector("td:first-child").textContent.trim();

      try {
        const response = await fetch(`/question/estadistica/${id}`);
        const data = await response.json();
        if (data.error) return;

        const labels = data.opciones.map(o => o.texto);
        const votos = data.opciones.map(o => o.votos);
        const total = data.totalVotos || 1;
        const porcentajes = votos.map(v => ((v / total) * 100).toFixed(1));

        if (!grafica) {
          grafica = new Chart(ctx, {
            type: "pie",
            data: {
              labels: labels.map((lbl, i) => `${lbl} (${porcentajes[i]}%)`),
              datasets: [{
                data: votos,
                backgroundColor: [
                  "#ff6384", "#36a2eb", "#4bc0c0", "#ffcd56", "#9966ff", "#ff9f40"
                ]
              }]
            },
            options: {
              plugins: {
                title: {
                  display: true,
                  text: data.titulo,
                  font: { size: 18 }
                },
                legend: { position: "bottom" }
              }
            }
          });
        } else {
          // Actualiza datos sin destruir
          grafica.data.labels = labels.map((lbl, i) => `${lbl} (${porcentajes[i]}%)`);
          grafica.data.datasets[0].data = votos;
          grafica.options.plugins.title.text = data.titulo;
          grafica.update();
        }

        // Animación suave
        canvas.style.transition = "opacity 0.3s ease-in-out";
        canvas.style.opacity = 1;

      } catch (error) {
        console.error("Error al cargar estadísticas:", error);
      }
    });

    fila.addEventListener("mouseleave", () => {
      canvas.style.opacity = 0; // transición suave al desaparecer
    });
  });
});
