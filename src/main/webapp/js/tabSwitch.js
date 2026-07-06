// ===========================================
// Secure Online Examination
// Tab Switching Protection
// ===========================================

let tabWarnings = 0;

const MAX_TAB_WARNINGS = 3;

// =============================
// Add Warning
// =============================

function addTabWarning(message){

    tabWarnings++;

    document.getElementById("warningCount").innerHTML =
        tabWarnings + " / " + MAX_TAB_WARNINGS;

    alert(message);

    if(tabWarnings >= MAX_TAB_WARNINGS){

        alert("Maximum tab switching violations reached.\nExam will now be submitted.");

        document.getElementById("examForm").submit();

    }

}

// =============================
// Detect Hidden Tab
// =============================

document.addEventListener("visibilitychange", function(){

    if(document.hidden){

        addTabWarning(
            "Tab switching is not allowed."
        );

    }

});

// =============================
// Window Lost Focus
// =============================

window.addEventListener("blur", function(){

    addTabWarning(
        "Leaving the examination window is prohibited."
    );

});

// =============================
// Window Minimized
// =============================

window.addEventListener("pagehide", function(){

    addTabWarning(
        "Page hidden. Examination violation detected."
    );

});

// =============================
// Browser Lost Focus
// =============================

window.onblur = function(){

    console.log("Focus Lost");

};

// =============================
// Browser Regained Focus
// =============================

window.onfocus = function(){

    console.log("Focus Returned");

};

// =============================
// Detect Full Page Hide
// =============================

document.addEventListener("mouseleave", function(e){

    if(e.clientY <= 0){

        console.log("Mouse left page");

    }

});

// ===========================================
// End of tabSwitch.js
// ===========================================