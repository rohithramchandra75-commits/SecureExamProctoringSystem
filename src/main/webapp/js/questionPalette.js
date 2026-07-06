// ===============================================
// Question Palette Module
// ===============================================

window.addEventListener("load", function () {

    waitForQuestions();

});

function waitForQuestions() {

    let timer = setInterval(function () {

        let questions = document.querySelectorAll(".question-card");

        if (questions.length > 0) {

            clearInterval(timer);

            createPalette();

        }

    }, 300);

}

// ===============================================

function createPalette() {

    let panel = document.querySelector(".right-panel");

    let existing = document.getElementById("questionPalette");

    if (existing != null) {

        existing.remove();

    }

    let box = document.createElement("div");

    box.className = "palette-box";

    box.id = "questionPalette";

    box.innerHTML = "<h3>Question Palette</h3>";

    let grid = document.createElement("div");

    grid.className = "palette-grid";

    let questions = document.querySelectorAll(".question-card");

    questions.forEach(function (question, index) {

        let btn = document.createElement("button");

        btn.innerHTML = index + 1;

        btn.className = "palette-btn";

        btn.id = "palette-" + (index + 1);

        btn.onclick = function () {

            question.scrollIntoView({

                behavior: "smooth",

                block: "start"

            });

            highlightCurrent(index + 1);

        };

        grid.appendChild(btn);

    });

    box.appendChild(grid);

    panel.insertBefore(box, panel.firstChild);

    attachAnswerListener();

    highlightCurrent(1);

}

// ===============================================

function attachAnswerListener() {

    let radios = document.querySelectorAll("input[type='radio']");

    radios.forEach(function (radio) {

        radio.addEventListener("change", function () {

            let card = this.closest(".question-card");

            let cards = document.querySelectorAll(".question-card");

            let index = Array.from(cards).indexOf(card) + 1;

            let btn = document.getElementById("palette-" + index);

            btn.classList.remove("current-question");

            btn.classList.add("answered-question");

        });

    });

}

// ===============================================

function highlightCurrent(index) {

    document.querySelectorAll(".palette-btn")

        .forEach(function (button) {

            button.classList.remove("current-question");

        });

    let btn = document.getElementById("palette-" + index);

    if (btn != null && !btn.classList.contains("answered-question")) {

        btn.classList.add("current-question");

    }

}

// ===============================================

window.addEventListener("scroll", function () {

    let cards = document.querySelectorAll(".question-card");

    cards.forEach(function (card, index) {

        let rect = card.getBoundingClientRect();

        if (rect.top >= 100 && rect.top <= 350) {

            highlightCurrent(index + 1);

        }

    });

});

// ===============================================