// =============================================
// Secure Online Examination
// Anti-Cheating Module
// =============================================

let warningCount = 0;

const MAX_WARNINGS = 3;

// -----------------------------
// Update Warning Counter
// -----------------------------

function addWarning(message) {

    warningCount++;

    document.getElementById("warningCount").innerHTML =
        warningCount + " / " + MAX_WARNINGS;

    alert(message);

    if (warningCount >= MAX_WARNINGS) {

        alert("Maximum violations reached.\nExam will be submitted.");

        document.getElementById("examForm").submit();

    }

}

// -----------------------------
// Disable Right Click
// -----------------------------

document.addEventListener("contextmenu", function (e) {

    e.preventDefault();

    addWarning("Right Click is disabled.");

});

// -----------------------------
// Disable Copy
// -----------------------------

document.addEventListener("copy", function (e) {

    e.preventDefault();

    addWarning("Copy is not allowed.");

});

// -----------------------------
// Disable Cut
// -----------------------------

document.addEventListener("cut", function (e) {

    e.preventDefault();

    addWarning("Cut is not allowed.");

});

// -----------------------------
// Disable Paste
// -----------------------------

document.addEventListener("paste", function (e) {

    e.preventDefault();

    addWarning("Paste is not allowed.");

});

// -----------------------------
// Disable Drag
// -----------------------------

document.addEventListener("dragstart", function (e) {

    e.preventDefault();

});

// -----------------------------
// Disable Text Selection
// -----------------------------

document.addEventListener("selectstart", function (e) {

    e.preventDefault();

});

// -----------------------------
// Disable Keyboard Shortcuts
// -----------------------------

document.addEventListener("keydown", function (e) {

    // F12

    if (e.key === "F12") {

        e.preventDefault();

        addWarning("Developer Tools are not allowed.");

    }

    // Ctrl + Shift + I

    if (e.ctrlKey && e.shiftKey && e.key === "I") {

        e.preventDefault();

        addWarning("Developer Tools are blocked.");

    }

    // Ctrl + Shift + J

    if (e.ctrlKey && e.shiftKey && e.key === "J") {

        e.preventDefault();

        addWarning("Developer Tools are blocked.");

    }

    // Ctrl + Shift + C

    if (e.ctrlKey && e.shiftKey && e.key === "C") {

        e.preventDefault();

        addWarning("Developer Tools are blocked.");

    }

    // Ctrl + U

    if (e.ctrlKey && (e.key === "u" || e.key === "U")) {

        e.preventDefault();

        addWarning("View Source is disabled.");

    }

    // Ctrl + C

    if (e.ctrlKey && (e.key === "c" || e.key === "C")) {

        e.preventDefault();

        addWarning("Copy is disabled.");

    }

    // Ctrl + V

    if (e.ctrlKey && (e.key === "v" || e.key === "V")) {

        e.preventDefault();

        addWarning("Paste is disabled.");

    }

    // Ctrl + X

    if (e.ctrlKey && (e.key === "x" || e.key === "X")) {

        e.preventDefault();

        addWarning("Cut is disabled.");

    }

    // Ctrl + P

    if (e.ctrlKey && (e.key === "p" || e.key === "P")) {

        e.preventDefault();

        addWarning("Printing is disabled.");

    }

    // Ctrl + S

    if (e.ctrlKey && (e.key === "s" || e.key === "S")) {

        e.preventDefault();

        addWarning("Saving page is disabled.");

    }

});

// -----------------------------
// Disable Image Drag
// -----------------------------

window.ondragstart = function () {

    return false;

};

// -----------------------------
// Disable Drop
// -----------------------------

window.ondrop = function () {

    return false;

};

// -----------------------------
// Prevent Opening Context Menu
// -----------------------------

window.oncontextmenu = function () {

    return false;

};

// =============================================
// End of proctor.js
// =============================================