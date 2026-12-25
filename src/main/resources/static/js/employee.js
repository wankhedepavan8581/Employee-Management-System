// src/main/resources/static/js/employee.js

document.addEventListener("DOMContentLoaded", function () {

    checkAuthentication();

    loadEmployees();

});



async function loadEmployees() {

    const tableBody =
        document.getElementById("employeeTableBody");


    if (!tableBody) {
        return;
    }


    try {

        const response =
            await getRequest("/api/employees");


        if (response.ok) {

            const employees =
                await response.json();


            tableBody.innerHTML = "";


            employees.forEach(employee => {


                const row = `

                <tr>

                    <td>${employee.id}</td>

                    <td>
                        ${employee.firstName || ""}
                        ${employee.lastName || ""}
                    </td>

                    <td>
                        ${employee.email || ""}
                    </td>

                    <td>
                        ${employee.department?.name || "-"}
                    </td>

                    <td>
                        ${employee.role?.name || "-"}
                    </td>

                    <td>

                        <span class="badge bg-success">

                            ${employee.status || "ACTIVE"}

                        </span>

                    </td>

                    <td>


                        <a href="/employees/details/${employee.id}"
                           class="btn btn-sm btn-primary action-btn">

                            <i class="fa-solid fa-eye"></i>

                        </a>



                        <a href="/employees/edit/${employee.id}"
                           class="btn btn-sm btn-warning action-btn">

                            <i class="fa-solid fa-pen"></i>

                        </a>



                        <button
                           onclick="deleteEmployee(${employee.id})"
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
    catch(error) {

        console.error(
            "Employee loading error:",
            error
        );

    }

}




const employeeForm =
    document.getElementById("employeeForm");



if(employeeForm){


    employeeForm.addEventListener(
        "submit",
        async function(event){


            event.preventDefault();


            const employee = {


                firstName:
                    document.getElementById("firstName").value,


                lastName:
                    document.getElementById("lastName").value,


                email:
                    document.getElementById("email").value,


                phone:
                    document.getElementById("phone").value,


                password:
                    document.getElementById("password").value,


                joiningDate:
                    document.getElementById("joiningDate").value


            };



            try{


                const response =
                    await postRequest(
                        "/api/employees",
                        employee
                    );



                if(response.ok){


                    showMessage(
                        "Employee created successfully"
                    );


                    setTimeout(()=>{

                        window.location.href="/employees";

                    },1000);


                }


            }
            catch(error){

                console.error(error);

            }


        }
    );

}




async function deleteEmployee(id){


    if(!confirm(
        "Are you sure you want to delete this employee?"
    )){
        return;
    }



    try{


        const response =
            await deleteRequest(
                "/api/employees/" + id
            );



        if(response.ok){


            showMessage(
                "Employee deleted successfully"
            );


            loadEmployees();


        }


    }
    catch(error){

        console.error(error);

    }

}