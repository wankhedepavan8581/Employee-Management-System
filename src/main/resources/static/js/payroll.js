// src/main/resources/static/js/payroll.js


document.addEventListener("DOMContentLoaded", function () {


    checkAuthentication();


    loadPayrolls();


    loadEmployeesForPayroll();


    calculateNetSalary();


});






async function loadPayrolls(){


    const tableBody =
        document.getElementById("payrollTableBody");



    if(!tableBody){

        return;

    }






    try{


        const response =
            await getRequest("/api/payrolls");



        if(response.ok){



            const payrolls =
                await response.json();




            tableBody.innerHTML = "";





            payrolls.forEach(payroll => {



                const row = `



                <tr>



                    <td>

                        ${payroll.id}

                    </td>





                    <td>

                        ${payroll.employee?.firstName || ""}

                        ${payroll.employee?.lastName || ""}

                    </td>





                    <td>

                        ${payroll.month || "-"}

                    </td>





                    <td>

                        ₹ ${payroll.basicSalary || 0}

                    </td>





                    <td>

                        ₹ ${payroll.bonus || 0}

                    </td>





                    <td>

                        ₹ ${payroll.deductions || 0}

                    </td>





                    <td>


                        <strong class="net-salary">

                            ₹ ${payroll.netSalary || 0}

                        </strong>


                    </td>





                    <td>


                        <span class="badge bg-success">


                            ${payroll.status || "GENERATED"}


                        </span>


                    </td>





                    <td>




                        <a href="/payroll/details/${payroll.id}"
                           class="btn btn-sm btn-primary action-btn">


                            <i class="fa-solid fa-eye"></i>


                        </a>





                        <button
                           onclick="deletePayroll(${payroll.id})"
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
            "Payroll loading error:",
            error
        );


    }



}









async function loadEmployeesForPayroll(){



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









function calculateNetSalary(){



    const basic =
        document.getElementById("basicSalary");



    const bonus =
        document.getElementById("bonus");



    const deduction =
        document.getElementById("deductions");



    const net =
        document.getElementById("netSalary");





    if(!basic || !bonus || !deduction || !net){


        return;


    }






    [basic, bonus, deduction].forEach(input => {



        input.addEventListener(
            "input",
            function(){



                net.value =


                    Number(basic.value || 0)

                    +

                    Number(bonus.value || 0)

                    -

                    Number(deduction.value || 0);



            }

        );



    });



}









const payrollForm =
    document.getElementById("payrollForm");



if(payrollForm){



    payrollForm.addEventListener(
        "submit",
        async function(event){



            event.preventDefault();





            const payroll = {



                employeeId:

                    document.getElementById("employee").value,



                month:

                    document.getElementById("payrollMonth").value,



                basicSalary:

                    document.getElementById("basicSalary").value,



                bonus:

                    document.getElementById("bonus").value || 0,



                deductions:

                    document.getElementById("deductions").value || 0,



                netSalary:

                    document.getElementById("netSalary").value



            };







            try{


                const response =

                    await postRequest(
                        "/api/payrolls",
                        payroll
                    );





                if(response.ok){



                    showMessage(
                        "Payroll generated successfully"
                    );



                    setTimeout(()=>{


                        window.location.href="/payroll";


                    },1000);



                }



            }
            catch(error){


                console.error(error);


            }




        }
    );


}









async function deletePayroll(id){



    if(!confirm(
        "Delete this payroll?"
    )){


        return;


    }






    try{


        const response =

            await deleteRequest(
                "/api/payrolls/" + id
            );





        if(response.ok){



            showMessage(
                "Payroll deleted successfully"
            );



            loadPayrolls();



        }



    }
    catch(error){


        console.error(error);


    }



}