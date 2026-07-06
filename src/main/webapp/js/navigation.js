// ===============================================
// Previous / Next Navigation Module
// ===============================================

let currentQuestion = 0;

window.addEventListener("load", function () {

    waitForNavigation();

});

function waitForNavigation() {

    let timer = setInterval(function () {

        let questions = document.querySelectorAll(".question-card");

        if (questions.length > 0) {

            clearInterval(timer);

            initializeNavigation();

        }

    }, 300);

}

// ===============================================

function initializeNavigation() {

    let questions = document.querySelectorAll(".question-card");

    questions.forEach(function (question, index) {

        if (index == 0) {

            question.style.display = "block";

        } else {

            question.style.display = "none";

        }

    });

    createNavigationBar();

    updateQuestionNumber();

}

// ===============================================

function createNavigationBar() {

    let form = document.getElementById("examForm");

    let nav = document.createElement("div");

    nav.className = "navigation-bar";

    nav.innerHTML = `

        <button type="button" id="prevBtn">
            ← Previous
        </button>

        <span id="questionNumber">
            Question 1
        </span>

        <button type="button" id="nextBtn">
            Next →
        </button>

    `;

    form.insertBefore(nav, document.querySelector(".submit-btn").parentElement);

    document.getElementById("prevBtn").onclick = previousQuestion;

    document.getElementById("nextBtn").onclick = nextQuestion;

}

// ===============================================

function previousQuestion() {

    let questions = document.querySelectorAll(".question-card");

    if (currentQuestion == 0)
        return;

    questions[currentQuestion].style.display = "none";

    currentQuestion--;

    questions[currentQuestion].style.display = "block";

    questions[currentQuestion].scrollIntoView({

        behavior: "smooth"

    });

    updateQuestionNumber();

}

// ===============================================

function nextQuestion() {

    let questions = document.querySelectorAll(".question-card");

    if (currentQuestion == questions.length - 1)
        return;

    questions[currentQuestion].style.display = "none";

    currentQuestion++;

    questions[currentQuestion].style.display = "block";

    questions[currentQuestion].scrollIntoView({

        behavior: "smooth"

    });

    updateQuestionNumber();

}

// ===============================================

function updateQuestionNumber() {

    let questions = document.querySelectorAll(".question-card");

    document.getElementById("questionNumber").innerHTML =

        "Question " +

        (currentQuestion + 1) +

        " / " +

        questions.length;

    let prev = document.getElementById("prevBtn");

    let next = document.getElementById("nextBtn");

    prev.disabled = currentQuestion == 0;

    next.disabled = currentQuestion == questions.length - 1;

}

// ===============================================