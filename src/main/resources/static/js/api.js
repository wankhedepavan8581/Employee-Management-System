// src/main/resources/static/js/api.js


const BASE_URL = "http://localhost:8080";


const TOKEN_KEY = "ems_jwt_token";


const USER_KEY = "ems_logged_in_user";





function saveToken(token) {

    localStorage.setItem(
        TOKEN_KEY,
        token
    );

}





function getToken() {

    return localStorage.getItem(
        TOKEN_KEY
    );

}





function removeToken() {

    localStorage.removeItem(
        TOKEN_KEY
    );

    localStorage.removeItem(
        USER_KEY
    );

}





function saveUser(user) {

    localStorage.setItem(
        USER_KEY,
        JSON.stringify(user)
    );

}





function getUser() {

    const user =
        localStorage.getItem(USER_KEY);


    return user
        ? JSON.parse(user)
        : null;

}





function isLoggedIn() {

    return getToken() !== null;

}





function getHeaders(isJson = true) {


    const headers = {};



    if(isJson){

        headers["Content-Type"] =
            "application/json";

    }





    const token = getToken();



    if(token){

        headers["Authorization"] =
            `Bearer ${token}`;

    }



    return headers;

}







async function getRequest(url) {


    return await fetch(
        BASE_URL + url,
        {

            method:"GET",

            headers:getHeaders(false)

        }
    );


}







async function postRequest(url,data) {


    return await fetch(
        BASE_URL + url,
        {

            method:"POST",

            headers:getHeaders(),

            body:JSON.stringify(data)

        }
    );


}







async function putRequest(url,data) {


    return await fetch(
        BASE_URL + url,
        {

            method:"PUT",

            headers:getHeaders(),

            body:JSON.stringify(data)

        }
    );


}







async function deleteRequest(url) {


    return await fetch(
        BASE_URL + url,
        {

            method:"DELETE",

            headers:getHeaders(false)

        }
    );


}








function checkAuthentication(){


    if(!isLoggedIn()){


        window.location.href =
            "/login";


    }


}








function getLoggedUser(){


    return getUser();


}








function getRole(){


    const user =
        getUser();



    return user
        ? user.role
        : null;


}








function getEmployeeId(){


    const user =
        getUser();



    return user
        ? user.employeeId
        : null;


}








function showMessage(message){


    alert(message);


}








function logout(){


    removeToken();


    window.location.href =
        "/login";


}