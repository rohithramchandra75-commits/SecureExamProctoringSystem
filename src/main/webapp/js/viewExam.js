// ===========================================
// View Exams Module
// ===========================================

window.onload = function () {

    loadExams();

    document
        .getElementById("searchBox")
        .addEventListener("keyup", searchExam);

};

// ===========================================
// Load Exams
// ===========================================

function loadExams() {

    fetch("../ViewExamServlet")

    .then(function(response){

        return response.json();

    })

    .then(function(data){

        let tbody =
            document.querySelector("#examTable tbody");

        tbody.innerHTML = "";

        data.forEach(function(exam){

            let row = `

            <tr>

                <td>${exam.examId}</td>

                <td>${exam.examName}</td>

                <td>${exam.subject}</td>

                <td>${exam.duration} mins</td>

                <td>${exam.totalMarks}</td>

                <td>

                    <button
                        onclick="deleteExam(${exam.examId})"
                        style="
                        background:#dc3545;
                        color:white;
                        border:none;
                        padding:8px 15px;
                        border-radius:5px;
                        cursor:pointer;">

                        Delete

                    </button>

                </td>

            </tr>

            `;

            tbody.innerHTML += row;

        });

    })

    .catch(function(error){

        console.log(error);

        alert("Unable to load examinations.");

    });

}

// ===========================================
// Search
// ===========================================

function searchExam(){

    let filter =
        document
        .getElementById("searchBox")
        .value
        .toUpperCase();

    let rows =
        document.querySelectorAll("#examTable tbody tr");

    rows.forEach(function(row){

        let exam =
            row.cells[1]
            .innerText
            .toUpperCase();

        let subject =
            row.cells[2]
            .innerText
            .toUpperCase();

        if(exam.indexOf(filter)>-1 ||
           subject.indexOf(filter)>-1){

            row.style.display="";

        }

        else{

            row.style.display="none";

        }

    });

}

// ===========================================
// Delete
// ===========================================

function deleteExam(id){

    let answer =
        confirm(
            "Delete this examination?"
        );

    if(!answer){

        return;

    }

    window.location =
        "../DeleteExamServlet?examId="+id;

}