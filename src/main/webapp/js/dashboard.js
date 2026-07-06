window.onload = function(){

fetch("../DashboardStatsServlet")

.then(function(response){

return response.json();

})

.then(function(data){

document.getElementById("examCount").innerHTML=data.exams;

document.getElementById("studentCount").innerHTML=data.students;

document.getElementById("questionCount").innerHTML=data.questions;

document.getElementById("resultCount").innerHTML=data.results;

})

.catch(function(error){

console.log(error);

});

}