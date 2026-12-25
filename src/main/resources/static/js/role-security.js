// src/main/resources/static/js/role-security.js


document.addEventListener("DOMContentLoaded", function(){


    protectPages();


});









function protectPages(){



    const loggedIn =

        isLoggedIn();





    const role =

        getRole();





    const path =

        window.location.pathname;








    if(!loggedIn){



        if(!path.includes("/login")){


            window.location.href =
                "/login";


        }


        return;


    }









    if(path.includes("/admin")){



        if(role !== "ADMIN"){



            redirectDashboard();


        }



    }









    if(path.includes("/hr")){



        if(role !== "HR" && role !== "ADMIN"){



            redirectDashboard();


        }



    }









    if(path.includes("/employee")){



        if(role !== "EMPLOYEE"){



            redirectDashboard();


        }



    }



}









function redirectDashboard(){



    const role =

        getRole();







    if(role === "ADMIN"){



        window.location.href =
            "/dashboard/admin";


    }
    else if(role === "HR"){



        window.location.href =
            "/dashboard/hr";


    }
    else if(role === "EMPLOYEE"){



        window.location.href =
            "/dashboard/employee";


    }
    else{


        window.location.href =
            "/login";


    }



}








function hasRole(requiredRole){



    return getRole() === requiredRole;



}