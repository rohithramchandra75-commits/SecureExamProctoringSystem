// ==========================================
// Secure Online Examination
// Webcam Monitoring
// ==========================================

let webcamWarnings = 0;

const MAX_WEBCAM_WARNINGS = 3;

const video = document.getElementById("camera");

let webcamStream = null;

// ==========================
// Start Camera
// ==========================

function startCamera() {

    if (!navigator.mediaDevices || !navigator.mediaDevices.getUserMedia) {

        alert("Your browser does not support webcam.");

        return;

    }

    navigator.mediaDevices.getUserMedia({

        video: true,

        audio: false

    })

    .then(function(stream) {

        webcamStream = stream;

        video.srcObject = stream;

        console.log("Camera Started");

    })

    .catch(function(error) {

        console.log(error);

        alert("Camera Permission Denied.");

    });

}

// ==========================
// Camera Monitoring
// ==========================

setInterval(function() {

    if(video.srcObject == null){

        return;

    }

    let tracks = video.srcObject.getVideoTracks();

    if(tracks.length == 0){

        alert("Camera Disconnected");

    }

},5000);

// ==========================

startCamera();

// ==========================================