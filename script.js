const BASE_URL = "http://localhost:8080/api/admin";

// Load students
function loadStudents() {
    fetch(`${BASE_URL}/students`)
        .then(res => res.json())
        .then(data => {
            const tbody = document.querySelector("#studentsTable tbody");
            tbody.innerHTML = "";

            data.forEach(s => {
                const tr = document.createElement("tr");

                tr.innerHTML = `
                    <td>${s.id}</td>
                    <td>${s.name}</td>
                    <td>${s.age}</td>
                    <td>${s.belt}</td>
                    <td>${s.batchId ?? '-'}</td>  `;

                tbody.appendChild(tr);
            });
        });
}

// Generate monthly fees
function generateFees() {
    const month = document.getElementById("month").value;
    const amount = document.getElementById("amount").value;

    fetch(`${BASE_URL}/fees/generate-monthly?month=${month}&amount=${amount}`, {
        method: "POST"
    })
    .then(res => res.text())
    .then(msg => {
        document.getElementById("generateMsg").textContent = msg;
    });
}

// Pay fee
function payFee() {
    const studentId = document.getElementById("payStudentId").value;
    const month = document.getElementById("payMonth").value;

    fetch(`${BASE_URL}/fees/pay?studentId=${studentId}&month=${month}`, {
        method: "PUT"
    })
    .then(res => res.text())
    .then(msg => {
        document.getElementById("payMsg").textContent = msg;
    });
}

// Dashboard collection
function loadCollection() {
    fetch(`${BASE_URL}/dashboard/collection`)
        .then(res => res.json())
        .then(data => {
            const list = document.getElementById("collectionList");
            list.innerHTML = "";
            data.forEach(row => {
                const li = document.createElement("li");
                li.textContent = `Month: ${row[0]} | Total: ₹${row[1]}`;
                list.appendChild(li);
            });
        });
}
msg.className = "error";   // when fee not found
msg.className = "success"; // when paid

