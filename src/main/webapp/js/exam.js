// ==========================================
// Secure Online Exam System
// exam.js
// ==========================================

const urlParams = new URLSearchParams(window.location.search);

const examId = urlParams.get("examId");

document.getElementById("examId").value = examId;

// Load Exam Data

fetch("../StartExamDataServlet?examId=" + examId)

.then(response => {

    if (!response.ok) {

        throw new Error("Unable to load exam.");

    }

    return response.json();

})

.then(data => {

    // Exam Title

    document.getElementById("examName").innerHTML =
        data.examName;

    // Start Timer

    startExamTimer(data.duration);

    // Load Questions

    let html = "";

    data.questions.forEach((q, index) => {

        html += `

        <div class="question-card">

            <h3>Question ${index + 1}</h3>

            <p style="font-size:18px;margin-bottom:20px;">
                ${q.question}
            </p>

            <label class="option">

                <input
                    type="radio"
                    name="q${q.questionId}"
                    value="${q.option1}"
                    required>

                ${q.option1}

            </label>

            <label class="option">

                <input
                    type="radio"
                    name="q${q.questionId}"
                    value="${q.option2}">

                ${q.option2}

            </label>

            <label class="option">

                <input
                    type="radio"
                    name="q${q.questionId}"
                    value="${q.option3}">

                ${q.option3}

            </label>

            <label class="option">

                <input
                    type="radio"
                    name="q${q.questionId}"
                    value="${q.option4}">

                ${q.option4}

            </label>

        </div>

        `;

    });

    document.getElementById("questionContainer").innerHTML = html;

})

.catch(error => {

    console.log(error);

    alert("Unable to load questions.");

});

// ==========================================
// Submit Validation
// ==========================================

document.getElementById("examForm")

.addEventListener("submit", function (e) {

    let cards = document.querySelectorAll(".question-card");

    let totalQuestions = cards.length;

    let answeredQuestions = 0;

    cards.forEach(card => {

        let checked = card.querySelector("input[type='radio']:checked");

        if (checked) {

            answeredQuestions++;

        }

    });

    if (answeredQuestions != totalQuestions) {

        e.preventDefault();

        alert("Please answer all questions before submitting.");

        return;

    }

    let confirmSubmit = confirm(
        "Are you sure you want to submit the examination?"
    );

    if (!confirmSubmit) {

        e.preventDefault();

        return;

    }

});

// ==========================================
// Prevent Refresh
// ==========================================

window.addEventListener("beforeunload", function (e) {

    e.preventDefault();

    e.returnValue = "";

});

// ==========================================
// Disable Browser Back
// ==========================================

history.pushState(null, null, location.href);

window.onpopstate = function () {

    history.go(1);

};

// ==========================================
// Auto Save Placeholder
// ==========================================

setInterval(function () {

    console.log("Auto Saving Answers...");

}, 30000);

// ==========================================
// Question Palette (Future)
// ==========================================

function jumpToQuestion(questionNo) {

    let questions = document.querySelectorAll(".question-card");

    if (questions[questionNo - 1]) {

        questions[questionNo - 1].scrollIntoView({

            behavior: "smooth"

        });

    }

}

// ==========================================
// Answer Counter
// ==========================================

document.addEventListener("change", function () {

    let answered = document.querySelectorAll(

        "input[type='radio']:checked"

    ).length;

    console.log(

        "Answered : " +

        answered

    );

});

// ==========================================
// Keyboard Shortcut
// ==========================================

document.addEventListener("keydown", function (e) {

    if (e.key === "Enter") {

        e.preventDefault();

    }

});

// ==========================================
// End exam.js
// ==========================================