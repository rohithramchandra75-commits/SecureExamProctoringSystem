// =========================================
// Load Exams into Dropdown
// =========================================

window.onload = function () {

    loadExamList();

};

// =========================================

function loadExamList() {

    fetch("../GetExamListServlet")

    .then(function(response){

        return response.json();

    })

    .then(function(exams){

        let dropdown = document.getElementById("examId");

        dropdown.innerHTML =
            "<option value=''>Select Examination</option>";

        exams.forEach(function(exam){

            let option = document.createElement("option");

            option.value = exam.examId;

            option.text =
                exam.examId +
                " - " +
                exam.examName;

            dropdown.appendChild(option);

        });

    })

    .catch(function(error){

        console.log(error);

        alert("Unable to load examinations.");

    });

}