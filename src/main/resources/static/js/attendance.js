// src/main/resources/static/js/attendance.js


document.addEventListener("DOMContentLoaded", function () {


    checkAuthentication();


    loadAttendance();


    loadEmployeesForAttendance();


});






async function loadAttendance(){


    const tableBody =
        document.getElementById("attendanceTableBody");



    if(!tableBody){

        return;

    }






    try{


        const response =
            await getRequest("/api/attendance");



        if(response.ok){



            const attendanceList =
                await response.json();




            tableBody.innerHTML = "";




            attendanceList.forEach(attendance => {



                let statusClass =
                    "status-present";



                if(attendance.status === "ABSENT"){

                    statusClass =
                        "status-absent";

                }



                if(attendance.status === "LEAVE"){

                    statusClass =
                        "status-leave";

                }






                const row = `



                <tr>



                    <td>

                        ${attendance.id}

                    </td>





                    <td>

                        ${attendance.employee?.firstName || ""}

                        ${attendance.employee?.lastName || ""}

                    </td>





                    <td>

                        ${attendance.date || "-"}

                    </td>





                    <td>


                        <span class="status-badge ${statusClass}">


                            ${attendance.status}


                        </span>


                    </td>





                    <td>

                        ${attendance.checkIn || "-"}

                    </td>





                    <td>

                        ${attendance.checkOut || "-"}

                    </td>





                    <td>



                        <button
                           onclick="deleteAttendance(${attendance.id})"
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
            "Attendance loading error:",
            error
        );


    }




}









async function loadEmployeesForAttendance(){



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









const attendanceForm =
    document.getElementById("attendanceForm");



if(attendanceForm){



    attendanceForm.addEventListener(
        "submit",
        async function(event){



            event.preventDefault();




            const attendance = {



                employeeId:

                    document.getElementById("employee").value,



                date:

                    document.getElementById("attendanceDate").value,



                status:

                    document.getElementById("status").value,



                checkIn:

                    document.getElementById("checkIn").value,



                checkOut:

                    document.getElementById("checkOut").value,



                remarks:

                    document.getElementById("remarks").value



            };






            try{


                const response =

                    await postRequest(
                        "/api/attendance",
                        attendance
                    );





                if(response.ok){



                    showMessage(
                        "Attendance marked successfully"
                    );



                    setTimeout(()=>{


                        window.location.href="/attendance";


                    },1000);



                }



            }
            catch(error){


                console.error(error);


            }





        }
    );


}








async function deleteAttendance(id){



    if(!confirm(
        "Delete this attendance record?"
    )){


        return;


    }






    try{


        const response =

            await deleteRequest(
                "/api/attendance/" + id
            );





        if(response.ok){



            showMessage(
                "Attendance deleted successfully"
            );



            loadAttendance();



        }




    }
    catch(error){


        console.error(error);


    }



}