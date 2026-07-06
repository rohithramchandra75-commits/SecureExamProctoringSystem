window.onload = function () {

    fetch("../AnalyticsDataServlet")
        .then(response => response.json())
        .then(data => {

            // Dashboard Cards
            document.getElementById("students").innerHTML = data.totalStudents;
            document.getElementById("exams").innerHTML = data.totalExams;
            document.getElementById("questions").innerHTML = data.totalQuestions;
            document.getElementById("results").innerHTML = data.totalResults;

            // PASS / FAIL PIE CHART

            new Chart(document.getElementById("passChart"), {

                type: 'pie',

                data: {

                    labels: ['PASS', 'FAIL'],

                    datasets: [{

                        data: [data.passCount, data.failCount],

                        backgroundColor: [

                            '#198754',

                            '#dc3545'

                        ]

                    }]

                }

            });


            // STUDENTS PER EXAM

            new Chart(document.getElementById("examChart"), {

                type: 'bar',

                data: {

                    labels: data.examNames,

                    datasets: [{

                        label: "Students",

                        data: data.examCounts,

                        backgroundColor: '#0d6efd'

                    }]

                }

            });


        });

}