document.addEventListener("DOMContentLoaded", () => {
    loadAllWorkouts();

    const form = document.getElementById("workoutForm");
    const typeSelect = document.getElementById("type");
    const strengthFields = document.getElementById("strengthFields");
    const cardioFields = document.getElementById("cardioFields");

    const toggleFields = () => {
        strengthFields.classList.toggle("hidden", typeSelect.value !== "strength");
        cardioFields.classList.toggle("hidden", typeSelect.value !== "cardio");
    };

    typeSelect.addEventListener("change", toggleFields);
    toggleFields();

    form.addEventListener("submit", async (e) => {
        e.preventDefault();

        const id = document.getElementById("id").value.trim();
        const name = document.getElementById("name").value.trim();
        const difficulty = Number(document.getElementById("difficulty").value);
        const durationMin = Number(document.getElementById("durationMin").value);
        const type = typeSelect.value;

        if (!name || isNaN(difficulty) || isNaN(durationMin) || !type) {
            alert("Заполните все поля");
            return;
        }

        let workout = { name, difficulty, durationMin };

        if (type === "strength") {
            workout.setsCount = Number(document.getElementById("setsCount").value || 0);
        } else if (type === "cardio") {
            workout.isOutdoor = document.getElementById("isOutdoor").checked;
        }

        const method = id ? "PUT" : "POST";
        const apiUrl = type === "strength" ? "http://localhost:8081/api/strength" : "http://localhost:8081/api/cardio";
        const url = id ? `${apiUrl}/${id}` : apiUrl;

        try {
            const res = await fetch(url, {
                method,
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(workout)
            });

            if (!res.ok) throw new Error(await res.text());

            alert(id ? "Обновлено!" : "Сохранено!");
            form.reset();
            document.getElementById("id").value = "";
            toggleFields();
            loadAllWorkouts();
        } catch (err) {
            alert("Ошибка: " + err.message);
        }
    });
});

async function loadAllWorkouts() {
    try {
        const strengthRes = await fetch("http://localhost:8081/api/strength");
        const cardioRes = await fetch("http://localhost:8081/api/cardio");

        const strength = await strengthRes.json();
        const cardio = await cardioRes.json();

        const all = [
            ...strength.map(w => ({ ...w, type: "strength" })),
            ...cardio.map(w => ({ ...w, type: "cardio" }))
        ];

        const tbody = document.querySelector("#workoutTable tbody");
        tbody.innerHTML = "";

        all.forEach(w => {
            const extra = w.type === "strength"
                ? `Подходы: ${w.setsCount || 0}`
                : `На улице: ${w.isOutdoor ? "Да" : "Нет"}`;

            const tr = document.createElement("tr");
            tr.innerHTML = `
        <td>${w.id || "-"}</td>
        <td>${w.name || "-"}</td>
        <td>${w.difficulty || "-"}</td>
        <td>${w.durationMin || "-"}</td>
        <td>${extra}</td>
        <td>
          <button class="edit-btn" onclick="editWorkout(${w.id}, '${w.type}')">Редактировать</button>
          <button class="delete-btn" onclick="deleteWorkout(${w.id}, '${w.type}')">Удалить</button>
        </td>
      `;
            tbody.appendChild(tr);
        });
    } catch (err) {
        console.error(err);
    }
}

async function loadUsers() {
    try {
        const res = await fetch("http://localhost:8081/api/users");
        if (!res.ok) throw new Error("Ошибка");

        const users = await res.json();
        const tbody = document.querySelector("#userTable tbody");
        tbody.innerHTML = "";

        users.forEach(u => {
            const tr = document.createElement("tr");
            tr.innerHTML = `
        <td>${u.id}</td>
        <td>${u.username}</td>
        <td>${u.email}</td>
        <td>${u.workouts ? u.workouts.length : 0}</td>
      `;
            tbody.appendChild(tr);
        });
    } catch (err) {
        alert("Не удалось загрузить пользователей");
    }
}

async function deleteWorkout(id, type) {
    if (!confirm("Удалить?")) return;
    const url = type === "strength" ? `/api/strength/${id}` : `/api/cardio/${id}`;
    try {
        const res = await fetch(`http://localhost:8081${url}`, { method: "DELETE" });
        if (res.ok) loadAllWorkouts();
    } catch (err) {
        console.error(err);
    }
}

async function editWorkout(id, type) {
    const url = type === "strength" ? `/api/strength/${id}` : `/api/cardio/${id}`;
    try {
        const res = await fetch(`http://localhost:8081${url}`);
        const w = await res.json();

        document.getElementById("id").value = w.id;
        document.getElementById("name").value = w.name;
        document.getElementById("difficulty").value = w.difficulty;
        document.getElementById("durationMin").value = w.durationMin;
        document.getElementById("type").value = type;
        document.getElementById("type").dispatchEvent(new Event("change"));

        if (type === "strength") document.getElementById("setsCount").value = w.setsCount || "";
        else document.getElementById("isOutdoor").checked = w.isOutdoor || false;
    } catch (err) {
        console.error(err);
    }
}