// src/main/resources/static/js/auth.js


document.addEventListener("DOMContentLoaded", function(){



    const loginForm =
        document.getElementById("loginForm");



    if(loginForm){



        loginForm.addEventListener(
            "submit",
            loginUser
        );


    }



});








async function loginUser(event){



    event.preventDefault();





    const email =
        document.getElementById("email").value;





    const password =
        document.getElementById("password").value;








    const loginData = {


        email: email,


        password: password



    };








    try{



        const response =

            await fetch(
                BASE_URL + "/auth/login",
                {

                    method:"POST",

                    headers:{

                        "Content-Type":
                            "application/json"

                    },

                    body:
                        JSON.stringify(loginData)

                }

            );








        if(response.ok){



            const data =
                await response.json();







            /*
              Expected backend response:

              {
                token:"",
                employeeId:"",
                role:"",
                name:"",
                email:""
              }

            */







            saveToken(
                data.token
            );








            saveUser({

                employeeId:
                    data.employeeId,

                role:
                    data.role,

                name:
                    data.name,

                email:
                    data.email

            });









            if(data.role === "ADMIN"){



                window.location.href =
                    "/dashboard/admin";



            }
            else if(data.role === "HR"){



                window.location.href =
                    "/dashboard/hr";



            }
            else if(data.role === "EMPLOYEE"){



                window.location.href =
                    "/dashboard/employee";



            }








        }
        else{


            showMessage(
                "Invalid email or password",
                "danger"
            );


        }





    }
    catch(error){



        console.error(
            "Login error:",
            error
        );



        showMessage(
            "Server error",
            "danger"
        );



    }



}