// ==========================================
// Secure Online Examination
// Global Security Manager
// ==========================================

let totalWarnings = 0;

const MAX_WARNINGS = 3;

// ----------------------------
// Update Warning Counter
// ----------------------------

function updateWarningDisplay() {

    let warning = document.getElementById("warningCount");

    if (warning != null) {

        warning.innerHTML = totalWarnings + " / " + MAX_WARNINGS;

    }

}

// ----------------------------
// Add Security Warning
// ----------------------------

function addSecurityWarning(message) {

    totalWarnings++;

    updateWarningDisplay();

    alert(
        "SECURITY WARNING\n\n" +
        message +
        "\n\nWarning " +
        totalWarnings +
        " of " +
        MAX_WARNINGS
    );

    if (totalWarnings >= MAX_WARNINGS) {

        alert(
            "Maximum security violations reached.\n\nExam will now be submitted."
        );

        autoSubmitExam();

    }

}

// ----------------------------
// Auto Submit
// ----------------------------

function autoSubmitExam() {

    let form = document.getElementById("examForm");

    if (form != null) {

        form.submit();

    }

}

// ----------------------------
// Reset Warnings
// ----------------------------

function resetWarnings() {

    totalWarnings = 0;

    updateWarningDisplay();

}

// ----------------------------
// Page Loaded
// ----------------------------

window.addEventListener("load", function () {

    updateWarningDisplay();

});

// ==========================================
// End security.js
// ==========================================