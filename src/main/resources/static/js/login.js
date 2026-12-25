// src/main/resources/static/js/login.js

document.addEventListener("DOMContentLoaded", () => {


    if (isLoggedIn()) {

        const user = getUser();

        if (user && user.role === "ADMIN") {

            window.location.href = "/admin/dashboard";

        }
        else if (user && user.role === "HR") {

            window.location.href = "/hr/dashboard";

        }
        else if (user && user.role === "EMPLOYEE") {

            window.location.href = "/employee/dashboard";

        }

        return;
    }



    const form = document.getElementById("loginForm");

    const email = document.getElementById("email");

    const password = document.getElementById("password");

    const loginText = document.getElementById("loginText");

    const loginSpinner = document.getElementById("loginSpinner");

    const loginAlert = document.getElementById("loginAlert");

    const togglePassword = document.getElementById("togglePassword");



    togglePassword.addEventListener("click", () => {


        if (password.type === "password") {


            password.type = "text";


            togglePassword.innerHTML =
                '<i class="fa-solid fa-eye-slash"></i>';


        } else {


            password.type = "password";


            togglePassword.innerHTML =
                '<i class="fa-solid fa-eye"></i>';

        }

    });




    form.addEventListener("submit", async (e) => {


        e.preventDefault();



        loginAlert.classList.add("d-none");

        loginAlert.innerHTML = "";



        loginText.textContent = "Signing In...";

        loginSpinner.classList.remove("d-none");



        const payload = {


            email: email.value.trim(),

            password: password.value


        };



        try {


            const response = await fetch(BASE_URL + "/auth/login", {


                method: "POST",


                headers: {

                    "Content-Type": "application/json"

                },


                body: JSON.stringify(payload)


            });



            const result = await response.json();




            if (response.ok) {



                saveToken(result.token);



                if (result.user) {


                    saveUser(result.user);



                    const role = result.user.role;



                    if (role === "ADMIN") {


                        window.location.href =
                            "/admin/dashboard";


                    }
                    else if (role === "HR") {


                        window.location.href =
                            "/hr/dashboard";


                    }
                    else if (role === "EMPLOYEE") {


                        window.location.href =
                            "/employee/dashboard";


                    }


                }


                return;

            }





            loginAlert.classList.remove("d-none");


            loginAlert.innerHTML =
                result.message || "Invalid email or password.";



        } catch (error) {



            loginAlert.classList.remove("d-none");


            loginAlert.innerHTML =
                "Unable to connect to the server.";



        } finally {



            loginText.textContent = "Login";


            loginSpinner.classList.add("d-none");


        }


    });


});