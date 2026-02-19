document.getElementById("shortlistForm").addEventListener("submit", async function (e) {
    e.preventDefault();

    const skills = document.getElementById("skills").value.trim();
    const experience = document.getElementById("experience").value.trim();
    const resumeFile = document.getElementById("resume").files[0];

    // ✅ Basic validation
    if (!skills || !experience || !resumeFile) {
        document.getElementById("results").innerHTML =
            "<p style='color:red;'>All fields are required.</p>";
        return;
    }

    const formData = new FormData();
    formData.append("requiredSkills", skills);
    formData.append("minimumExperience", parseInt(experience));
    formData.append("resume", resumeFile);

    try {
        const response = await fetch("/api/shortlist", {
            method: "POST",
            body: formData
        });

        const data = await response.json();   // ✅ always read response

        if (!response.ok) {
            document.getElementById("results").innerHTML =
                `<p style='color:red;'>${data.message || "Server Error"}</p>`;
            return;
        }

        document.getElementById("results").innerHTML = `
            <div class="candidate">
                <strong>${data.message}</strong>
                <br><b>Score: ${data.score}</b>
            </div>
        `;

    } catch (error) {
        document.getElementById("results").innerHTML =
            "<p style='color:red;'>Cannot connect to server.</p>";
    }
});