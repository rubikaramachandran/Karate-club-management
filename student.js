const BASE_URL = "http://localhost:8080/api/admin";

function loadStudentFees() {
    const studentId = document.getElementById("studentIdInput").value;
    const tbody = document.querySelector("#feesTable tbody");
    const msg = document.getElementById("studentMsg");

    tbody.innerHTML = "";
    msg.textContent = "";

    if (!studentId) {
        msg.textContent = "Please enter Student ID";
        msg.className = "error";
        return;
    }

    fetch(`${BASE_URL}/fees/student/${studentId}`)
        .then(res => {
            document.getElementById("studentName").textContent =
    "Student ID: " + studentId;

            if (!res.ok) {
                throw new Error("No fees found");
            }
            return res.json();
        })
        .then(data => {
            if (data.length === 0) {
                msg.textContent = "No fee records found";
                msg.className = "error";
                return;
            }

            data.forEach(fee => {
                const tr = document.createElement("tr");

                const statusBadge =
                    fee.status === "PAID"
                        ? `<span class="paid">PAID</span>`
                        : `<span class="unpaid">UNPAID</span>`;

                tr.innerHTML = `
                    <td>${fee.month}</td>
                    <td>₹${fee.amount}</td>
                    <td>${statusBadge}</td>
                `;

                tbody.appendChild(tr);
            });
        })
        .catch(() => {
            msg.textContent = "No fee records found for this student";
            msg.className = "error";
        });
}
