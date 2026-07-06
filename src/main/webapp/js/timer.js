// ======================================
// Secure Online Examination Timer
// ======================================

let timerStarted = false;

let totalSeconds = 0;

function startExamTimer(minutes){

    if(timerStarted){

        return;

    }

    timerStarted = true;

    totalSeconds = minutes * 60;

    updateTimer();

    let interval = setInterval(function(){

        totalSeconds--;

        updateTimer();

        // Warning when only 5 minutes remain

        if(totalSeconds == 300){

            alert("Warning!\nOnly 5 minutes remaining.");

        }

        // Time Up

        if(totalSeconds <= 0){

            clearInterval(interval);

            alert("Time is up!\nExam will be submitted automatically.");

            document.getElementById("examForm").submit();

        }

    },1000);

}

function updateTimer(){

    let minutes = Math.floor(totalSeconds/60);

    let seconds = totalSeconds%60;

    if(minutes<10){

        minutes="0"+minutes;

    }

    if(seconds<10){

        seconds="0"+seconds;

    }

    document.getElementById("timer").innerHTML=

    minutes+":"+seconds;

}