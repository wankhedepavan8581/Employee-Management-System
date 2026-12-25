// src/main/resources/static/js/app.js

document.addEventListener("DOMContentLoaded", function () {


    const sidebarToggle =
        document.getElementById("sidebarToggle");


    const sidebar =
        document.getElementById("sidebar");



    if (sidebarToggle && sidebar) {


        sidebarToggle.addEventListener("click", function () {


            if (window.innerWidth <= 992) {


                sidebar.classList.toggle("active");


            } else {


                sidebar.classList.toggle("collapsed");


            }


        });


    }



    loadUserDetails();



});



function loadUserDetails(){


    const userName =
        document.getElementById("loggedInUserName");



    if(userName){


        const user = getUser();



        if(user && user.name){


            userName.innerText = user.name;


        }
        else if(user && user.email){


            userName.innerText = user.email;


        }


    }


}



function checkAuthentication(){


    if(!isLoggedIn()){


        window.location.href="/login";


    }


}



function showMessage(message,type="success"){


    const alertBox =
        document.createElement("div");



    alertBox.className =
        `alert alert-${type} position-fixed top-0 end-0 m-3 shadow`;



    alertBox.style.zIndex="9999";



    alertBox.innerText=message;



    document.body.appendChild(alertBox);



    setTimeout(()=>{


        alertBox.remove();


    },3000);



}