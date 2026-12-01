var today = new Date();
var text = today.toLocaleDateString("pt-PT", { day: "numeric", month: "long", year: "numeric" });
document.getElementById("today").textContent = text;
