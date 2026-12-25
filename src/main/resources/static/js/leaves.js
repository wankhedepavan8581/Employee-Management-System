// src/main/resources/static/js/leave.js


document.addEventListener("DOMContentLoaded", function () {


    checkAuthentication();


    loadLeaves();


    loadEmployeesForLeave();


});







async function loadLeaves(){


    const tableBody =
        document.getElementById("leaveTableBody");



    if(!tableBody){

        return;

    }






    try{


        const response =
            await getRequest("/api/leaves");



        if(response.ok){



            const leaves =
                await response.json();





            tableBody.innerHTML = "";





            leaves.forEach(leave => {



                let statusClass =
                    "bg-warning";



                if(leave.status === "APPROVED"){

                    statusClass =
                        "bg-success";

                }



                if(leave.status === "REJECTED"){

                    statusClass =
                        "bg-danger";

                }







                const row = `



                <tr>



                    <td>

                        ${leave.id}

                    </td>





                    <td>

                        ${leave.employee?.firstName || ""}

                        ${leave.employee?.lastName || ""}

                    </td>





                    <td>

                        ${leave.leaveType || "-"}

                    </td>





                    <td>

                        ${leave.startDate || "-"}

                    </td>





                    <td>

                        ${leave.endDate || "-"}

                    </td>





                    <td>

                        ${leave.reason || "-"}

                    </td>





                    <td>


                        <span class="badge ${statusClass}">


                            ${leave.status || "PENDING"}


                        </span>


                    </td>





                    <td>



                        <button
                           onclick="approveLeave(${leave.id})"
                           class="btn btn-sm btn-success">


                            <i class="fa-solid fa-check"></i>


                        </button>





                        <button
                           onclick="rejectLeave(${leave.id})"
                           class="btn btn-sm btn-danger">


                            <i class="fa-solid fa-xmark"></i>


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
            "Leave loading error:",
            error
        );


    }



}









async function loadEmployeesForLeave(){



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









const leaveForm =
    document.getElementById("leaveForm");



if(leaveForm){



    leaveForm.addEventListener(
        "submit",
        async function(event){



            event.preventDefault();






            const leaveRequest = {



                employeeId:

                    document.getElementById("employee").value,



                leaveType:

                    document.getElementById("leaveType").value,



                startDate:

                    document.getElementById("startDate").value,



                endDate:

                    document.getElementById("endDate").value,



                reason:

                    document.getElementById("reason").value



            };







            try{



                const response =

                    await postRequest(
                        "/api/leaves",
                        leaveRequest
                    );





                if(response.ok){



                    showMessage(
                        "Leave request submitted successfully"
                    );



                    setTimeout(()=>{


                        window.location.href="/leave";


                    },1000);



                }




            }
            catch(error){


                console.error(error);


            }




        }
    );


}









async function approveLeave(id){



    await updateLeaveStatus(
        id,
        "APPROVED"
    );



}









async function rejectLeave(id){



    await updateLeaveStatus(
        id,
        "REJECTED"
    );



}









async function updateLeaveStatus(id,status){



    try{



        const response =

            await putRequest(
                "/api/leaves/" + id + "/" + status,
                {}
            );





        if(response.ok){



            showMessage(
                "Leave status updated"
            );



            loadLeaves();



        }




    }
    catch(error){


        console.error(error);


    }



}