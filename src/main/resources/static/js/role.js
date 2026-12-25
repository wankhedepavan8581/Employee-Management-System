// src/main/resources/static/js/role.js


document.addEventListener("DOMContentLoaded", function () {


    checkAuthentication();


    loadRoles();


});





async function loadRoles(){


    const tableBody =
        document.getElementById("roleTableBody");



    if(!tableBody){

        return;

    }





    try{


        const response =
            await getRequest("/api/roles");



        if(response.ok){



            const roles =
                await response.json();



            tableBody.innerHTML = "";




            roles.forEach(role => {



                const row = `


                <tr>



                    <td>

                        ${role.id}

                    </td>




                    <td>


                        <span class="role-badge role-${role.name.toLowerCase()}">

                            ${role.name}

                        </span>


                    </td>




                    <td>

                        ${role.description || "-"}

                    </td>




                    <td>



                        <a href="/roles/edit/${role.id}"
                           class="btn btn-sm btn-warning action-btn">


                            <i class="fa-solid fa-pen"></i>


                        </a>





                        <button
                           onclick="deleteRole(${role.id})"
                           class="btn btn-sm btn-danger action-btn">


                            <i class="fa-solid fa-trash"></i>


                        </button>




                    </td>



                </tr>


                `;




                tableBody.innerHTML += row;




            });



        }




    }
    catch(error){


        console.error(
            "Role loading error:",
            error
        );


    }



}








const roleForm =
    document.getElementById("roleForm");



if(roleForm){



    roleForm.addEventListener(
        "submit",
        async function(event){



            event.preventDefault();




            const role = {



                name:

                    document.getElementById("roleName").value,



                description:

                    document.getElementById("roleDescription").value



            };





            try{



                const response =

                    await postRequest(
                        "/api/roles",
                        role
                    );





                if(response.ok){



                    showMessage(
                        "Role created successfully"
                    );



                    setTimeout(()=>{


                        window.location.href="/roles";


                    },1000);



                }




            }
            catch(error){


                console.error(error);


            }




        }
    );


}









async function deleteRole(id){



    if(!confirm(
        "Are you sure you want to delete this role?"
    )){


        return;


    }






    try{



        const response =

            await deleteRequest(
                "/api/roles/" + id
            );





        if(response.ok){



            showMessage(
                "Role deleted successfully"
            );



            loadRoles();



        }




    }
    catch(error){



        console.error(error);



    }



}