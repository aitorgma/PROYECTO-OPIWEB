document.addEventListener("DOMContentLoaded", async () => {
  const canvas = document.getElementById("graficaVotos");
  const ctx = canvas.getContext("2d");

  // Recupera el id de la encuesta desde la URL
  // Ej: /question/detail/5  → id = 5
  const pathParts = window.location.pathname.split("/");
  const id = pathParts[pathParts.length - 1];

  try {
    const response = await fetch(`/question/estadistica/${id}`);
    const data = await response.json();

    if (data.error) {
      console.error(data.error);
      return;
    }

    const labels = data.opciones.map(o => o.texto);
    const votos = data.opciones.map(o => o.votos);
    const total = data.totalVotos || 1;
    const porcentajes = votos.map(v => ((v / total) * 100).toFixed(1));

    // Se renderiza la gráfica
    new Chart(ctx, {
      type: "pie",
      data: {
        labels: labels.map((lbl, i) => `${lbl} (${porcentajes[i]}%)`),
        datasets: [{
          data: votos,
          backgroundColor: [
           "#ff6384", "#36a2eb", "#4bc0c0", "#ffcd56", "#9966ff", "#ff9f40"
          ],
          borderWidth: 1
        }]
      },
      options: {
        responsive: true,
        plugins: {
          legend: {
            position: "bottom"
          }
        },
        animation: {
          animateRotate: true,
          animateScale: true
        }
      }
    });

  } catch (error) {
    console.error("Error al cargar la gráfica:", error);
  }
});