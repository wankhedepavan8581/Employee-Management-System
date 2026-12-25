// src/main/resources/static/js/salary.js


document.addEventListener("DOMContentLoaded", function () {


    checkAuthentication();


    loadSalaries();


    loadEmployeesForSalary();


});





async function loadSalaries(){


    const tableBody =
        document.getElementById("salaryTableBody");



    if(!tableBody){

        return;

    }





    try{


        const response =
            await getRequest("/api/salaries");



        if(response.ok){



            const salaries =
                await response.json();



            tableBody.innerHTML = "";




            salaries.forEach(salary => {



                const row = `



                <tr>



                    <td>

                        ${salary.id}

                    </td>




                    <td>

                        ${salary.employee?.firstName || ""}
                        ${salary.employee?.lastName || ""}

                    </td>




                    <td>

                        ₹ ${salary.basicSalary || 0}

                    </td>




                    <td>

                        ₹ ${salary.bonus || 0}

                    </td>




                    <td>

                        ₹ ${salary.deductions || 0}

                    </td>




                    <td>

                        <strong class="net-salary">

                            ₹ ${salary.netSalary || 0}

                        </strong>

                    </td>




                    <td>

                        ${salary.effectiveDate || "-"}

                    </td>




                    <td>



                        <a href="/salary/edit/${salary.id}"
                           class="btn btn-sm btn-warning action-btn">


                            <i class="fa-solid fa-pen"></i>


                        </a>





                        <button
                           onclick="deleteSalary(${salary.id})"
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
            "Salary loading error:",
            error
        );


    }



}









async function loadEmployeesForSalary(){



    const employeeSelect =
        document.getElementById("employee");



    if(!employeeSelect){

        return;

    }




    try{


        const response =
            await getRequest("/api/employees");



        if(response.ok){



            const employees =
                await response.json();




            employees.forEach(employee => {



                employeeSelect.innerHTML += `


                <option value="${employee.id}">


                    ${employee.firstName}
                    ${employee.lastName}


                </option>



                `;


            });



        }




    }
    catch(error){


        console.error(error);


    }




}








const salaryForm =
    document.getElementById("salaryForm");



if(salaryForm){



    salaryForm.addEventListener(
        "submit",
        async function(event){



            event.preventDefault();




            const salary = {



                employeeId:
                    document.getElementById("employee").value,



                basicSalary:
                    document.getElementById("basicSalary").value,



                bonus:
                    document.getElementById("bonus").value || 0,



                deductions:
                    document.getElementById("deductions").value || 0,



                effectiveDate:
                    document.getElementById("effectiveDate").value



            };





            try{



                const response =
                    await postRequest(
                        "/api/salaries",
                        salary
                    );





                if(response.ok){



                    showMessage(
                        "Salary added successfully"
                    );



                    setTimeout(()=>{


                        window.location.href="/salary";


                    },1000);



                }




            }
            catch(error){


                console.error(error);


            }




        }
    );


}









async function deleteSalary(id){



    if(!confirm(
        "Are you sure you want to delete this salary?"
    )){


        return;


    }





    try{


        const response =
            await deleteRequest(
                "/api/salaries/" + id
            );





        if(response.ok){



            showMessage(
                "Salary deleted successfully"
            );



            loadSalaries();



        }



    }
    catch(error){


        console.error(error);


    }



}