// ===============================================
// Auto Save Module
// ===============================================

const AUTO_SAVE_INTERVAL = 20000;

// ===============================================
// Start Auto Save
// ===============================================

window.addEventListener("load", function () {

    waitForQuestions();

});

// ===============================================

function waitForQuestions() {

    let timer = setInterval(function () {

        let questions = document.querySelectorAll(".question-card");

        if (questions.length > 0) {

            clearInterval(timer);

            restoreAnswers();

            setInterval(autoSaveAnswers, AUTO_SAVE_INTERVAL);

        }

    }, 300);

}

// ===============================================

function autoSaveAnswers() {

    let answers = {};

    let radios = document.querySelectorAll("input[type='radio']:checked");

    radios.forEach(function (radio) {

        answers[radio.name] = radio.value;

    });

    localStorage.setItem(

        "exam_" + document.getElementById("examId").value,

        JSON.stringify(answers)

    );

    console.log("Answers Auto Saved");

}

// ===============================================

function restoreAnswers() {

    let data = localStorage.getItem(

        "exam_" + document.getElementById("examId").value

    );

    if (data == null)

        return;

    let answers = JSON.parse(data);

    for (let key in answers) {

        let radio = document.querySelector(

            "input[name='" + key + "'][value='" + answers[key] + "']"

        );

        if (radio != null) {

            radio.checked = true;

        }

    }

    console.log("Answers Restored");

}

// ===============================================

document.getElementById("examForm")

.addEventListener("submit", function () {

    localStorage.removeItem(

        "exam_" + document.getElementById("examId").value

    );

});

// ===============================================