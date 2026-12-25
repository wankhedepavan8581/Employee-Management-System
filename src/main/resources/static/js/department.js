// src/main/resources/static/js/department.js


document.addEventListener("DOMContentLoaded", function () {


    checkAuthentication();


    loadDepartments();


});





async function loadDepartments(){


    const tableBody =
        document.getElementById("departmentTableBody");



    if(!tableBody){

        return;

    }




    try{


        const response =
            await getRequest("/api/departments");



        if(response.ok){



            const departments =
                await response.json();



            tableBody.innerHTML = "";




            departments.forEach(department => {



                const row = `


                <tr>


                    <td>
                        ${department.id}
                    </td>



                    <td>

                        <i class="fa-solid fa-building text-primary me-2"></i>

                        ${department.name}

                    </td>



                    <td>

                        ${department.description || "-"}

                    </td>



                    <td>

                        ${department.createdDate || "-"}

                    </td>



                    <td>


                        <a href="/departments/edit/${department.id}"
                           class="btn btn-sm btn-warning action-btn">


                            <i class="fa-solid fa-pen"></i>


                        </a>




                        <button
                           onclick="deleteDepartment(${department.id})"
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
            "Department loading error:",
            error
        );


    }



}








const departmentForm =
    document.getElementById("departmentForm");



if(departmentForm){



    departmentForm.addEventListener(
        "submit",
        async function(event){



            event.preventDefault();




            const department = {



                name:
                    document.getElementById("departmentName").value,



                description:
                    document.getElementById("description").value



            };





            try{



                const response =
                    await postRequest(
                        "/api/departments",
                        department
                    );




                if(response.ok){



                    showMessage(
                        "Department created successfully"
                    );



                    setTimeout(()=>{


                        window.location.href="/departments";



                    },1000);



                }




            }
            catch(error){


                console.error(error);


            }




        }
    );


}









async function deleteDepartment(id){



    if(!confirm(
        "Are you sure you want to delete this department?"
    )){


        return;


    }





    try{



        const response =
            await deleteRequest(
                "/api/departments/" + id
            );




        if(response.ok){



            showMessage(
                "Department deleted successfully"
            );



            loadDepartments();



        }





    }
    catch(error){



        console.error(error);



    }



}