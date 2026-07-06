// ======================================
// Secure Online Exam
// Fullscreen Protection
// ======================================

let fullscreenViolations = 0;

const MAX_FULLSCREEN_WARNINGS = 3;

// ===========================
// Enter Fullscreen
// ===========================

function enterFullscreen() {

    const element = document.documentElement;

    if (element.requestFullscreen) {

        element.requestFullscreen();

    } else if (element.webkitRequestFullscreen) {

        element.webkitRequestFullscreen();

    } else if (element.msRequestFullscreen) {

        element.msRequestFullscreen();

    }

}

// Enter fullscreen after page loads

window.onload = function () {

    setTimeout(function () {

        enterFullscreen();

    }, 500);

};

// ===========================
// Detect Exit Fullscreen
// ===========================

document.addEventListener("fullscreenchange", checkFullscreen);

document.addEventListener("webkitfullscreenchange", checkFullscreen);

document.addEventListener("mozfullscreenchange", checkFullscreen);

document.addEventListener("MSFullscreenChange", checkFullscreen);

function checkFullscreen() {

    if (!document.fullscreenElement &&
        !document.webkitFullscreenElement &&
        !document.msFullscreenElement) {

        fullscreenViolations++;

        document.getElementById("warningCount").innerHTML =
            fullscreenViolations + " / 3";

        alert(
            "Fullscreen mode exited.\n" +
            "Warning " +
            fullscreenViolations +
            " of 3."
        );

        if (fullscreenViolations >= MAX_FULLSCREEN_WARNINGS) {

            alert("Exam submitted due to repeated fullscreen violations.");

            document.getElementById("examForm").submit();

            return;

        }

        setTimeout(function () {

            enterFullscreen();

        }, 1000);

    }

}

// ===========================
// Disable ESC Key
// ===========================

document.addEventListener("keydown", function (e) {

    if (e.key === "Escape") {

        e.preventDefault();

    }

});

// ===========================
// Focus Detection
// ===========================

window.addEventListener("blur", function () {

    console.log("Window Lost Focus");

});

window.addEventListener("focus", function () {

    console.log("Window Active");

});

// ======================================
// End fullscreen.js
// ======================================