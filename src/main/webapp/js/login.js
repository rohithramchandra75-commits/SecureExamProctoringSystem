document.getElementById("loginForm").addEventListener("submit", function(event){

let email=document.getElementById("email").value.trim();

let password=document.getElementById("password").value.trim();

if(email==""){

alert("Enter Email");

event.preventDefault();

return;

}

if(password==""){

alert("Enter Password");

event.preventDefault();

return;

}

});