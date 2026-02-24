document.getElementById("uploadForm")
    .addEventListener("submit", async function (e) {

    e.preventDefault();

    const requiredSkills =
        document.getElementById("requiredSkills").value;

    const minimumExperience =
        document.getElementById("minimumExperience").value;

    const resumeFiles =
        document.getElementById("resume").files;

    if (resumeFiles.length === 0) {
        alert("Please upload at least one resume.");
        return;
    }

    const formData = new FormData();

    formData.append("requiredSkills", requiredSkills);
    formData.append("minimumExperience", minimumExperience);

    for (let i = 0; i < resumeFiles.length; i++) {
        formData.append("resume", resumeFiles[i]);
    }

    try {

        const response = await fetch(
            "http://localhost:8080/api/shortlist",
            {
                method: "POST",
                body: formData
            }
        );

        const data = await response.json();

        let output = "";

        data.forEach((candidate, index) => {

            output += `
                <div style="
                    border:1px solid #ccc;
                    padding:15px;
                    margin-bottom:10px;
                    border-radius:8px;
                    background:#f9f9f9;
                ">

                    <h3>Rank #${index + 1}</h3>

                    <strong>Status:</strong> ${candidate.message}<br>
                    <strong>Score:</strong> ${candidate.score}<br>
                    <strong>Experience:</strong>
                        ${candidate.candidateExperience} years<br>

                    <strong>Matched Skills:</strong>
                        ${candidate.matchedSkills.length > 0
                            ? candidate.matchedSkills.join(", ")
                            : "None"}<br>

                    <strong>Missing Skills:</strong>
                        ${candidate.missingSkills.length > 0
                            ? candidate.missingSkills.join(", ")
                            : "None"}

                </div>
            `;
        });

        document.getElementById("results").innerHTML = output;

    } catch (error) {
        alert("Error occurred while shortlisting.");
        console.error(error);
    }

});