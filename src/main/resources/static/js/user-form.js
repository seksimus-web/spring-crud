const sex = document.getElementById("sex");
const group = document.getElementById("penisLengthGroup");
const input = document.getElementById("penisLengthCm");

function updateField() {
    const isMale = sex.value === "MALE";

    group.hidden = !isMale;
    input.disabled = !isMale;

    if (!isMale) {
        input.value = "";
    }
}

sex.addEventListener("change", updateField);

updateField();