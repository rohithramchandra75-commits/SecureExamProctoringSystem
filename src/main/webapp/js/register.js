document.getElementById("registerForm").addEventListener("submit", function(event) {

    let fullName = document.getElementById("fullName").value.trim();
    let email = document.getElementById("email").value.trim();
    let password = document.getElementById("password").value;
    let confirmPassword = document.getElementById("confirmPassword").value;

    // Full Name Validation
    if (fullName === "") {
        alert("Please enter your Full Name.");
        event.preventDefault();
        return;
    }

    // Email Validation
    let emailPattern = /^[^ ]+@[^ ]+\.[a-z]{2,3}$/;

    if (!email.match(emailPattern)) {
        alert("Please enter a valid Email Address.");
        event.preventDefault();
        return;
    }

    // Password Length Validation
    if (password.length < 6) {
        alert("Password must contain at least 6 characters.");
        event.preventDefault();
        return;
    }

    // Confirm Password Validation
    if (password !== confirmPassword) {
        alert("Passwords do not match.");
        event.preventDefault();
        return;
    }

});