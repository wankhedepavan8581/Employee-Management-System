// src/main/resources/static/js/dashboard.js


document.addEventListener("DOMContentLoaded", function(){


    checkAuthentication();


    loadDashboardData();


});







async function loadDashboardData(){


    const role = getRole();



    if(role === "ADMIN"){


        loadAdminDashboard();


    }
    else if(role === "HR"){


        loadHRDashboard();


    }
    else if(role === "EMPLOYEE"){


        loadEmployeeDashboard();


    }


}









async function loadAdminDashboard(){



    try{


        const employees =
            await getRequest("/api/employees");



        const departments =
            await getRequest("/api/departments");



        const salaries =
            await getRequest("/api/salaries");



        const leaves =
            await getRequest("/api/leaves");







        if(employees.ok){


            const data =
                await employees.json();


            const element =
                document.getElementById("employeeCount");


            if(element){

                element.innerText =
                    data.length;

            }


        }








        if(departments.ok){


            const data =
                await departments.json();


            const element =
                document.getElementById("departmentCount");


            if(element){

                element.innerText =
                    data.length;

            }


        }








        if(salaries.ok){


            const data =
                await salaries.json();


            const element =
                document.getElementById("salaryCount");


            if(element){

                element.innerText =
                    data.length;

            }


        }








        if(leaves.ok){


            const data =
                await leaves.json();


            const element =
                document.getElementById("leaveCount");


            if(element){

                element.innerText =
                    data.length;

            }


        }





    }
    catch(error){


        console.error(
            "Admin dashboard error:",
            error
        );


    }


}









async function loadHRDashboard(){



    try{


        const employees =
            await getRequest("/api/employees");



        const attendance =
            await getRequest("/api/attendance");



        const leaves =
            await getRequest("/api/leaves");



        const payroll =
            await getRequest("/api/payrolls");







        if(employees.ok){


            const data =
                await employees.json();



            const element =
                document.getElementById("employeeCount");



            if(element){

                element.innerText =
                    data.length;

            }


        }








        if(attendance.ok){


            const data =
                await attendance.json();



            const element =
                document.getElementById("attendanceCount");



            if(element){

                element.innerText =
                    data.length;

            }


        }








        if(leaves.ok){


            const data =
                await leaves.json();



            const element =
                document.getElementById("leaveCount");



            if(element){

                element.innerText =
                    data.length;

            }


        }








        if(payroll.ok){


            const data =
                await payroll.json();



            const element =
                document.getElementById("payrollCount");



            if(element){

                element.innerText =
                    data.length;

            }


        }





    }
    catch(error){


        console.error(
            "HR dashboard error:",
            error
        );


    }



}









async function loadEmployeeDashboard(){



    try{


        const employeeId =
            getEmployeeId();





        const attendance =
            await getRequest(
                "/api/attendance/employee/" + employeeId
            );





        const salary =
            await getRequest(
                "/api/salaries/employee/" + employeeId
            );





        const leaves =
            await getRequest(
                "/api/leaves/employee/" + employeeId
            );





        const payroll =
            await getRequest(
                "/api/payrolls/employee/" + employeeId
            );








        if(attendance.ok){


            const data =
                await attendance.json();



            const element =
                document.getElementById("myAttendance");



            if(element){

                element.innerText =
                    data.length;

            }


        }








        if(salary.ok){


            const data =
                await salary.json();



            const element =
                document.getElementById("mySalary");



            if(element){

                element.innerText =
                    formatCurrency(
                        data.netSalary
                    );

            }


        }








        if(leaves.ok){


            const data =
                await leaves.json();



            const element =
                document.getElementById("myLeaves");



            if(element){

                element.innerText =
                    data.length;

            }


        }








        if(payroll.ok){


            const data =
                await payroll.json();



            const element =
                document.getElementById("myPayroll");



            if(element){

                element.innerText =
                    formatCurrency(
                        data.netSalary
                    );

            }


        }





    }
    catch(error){


        console.error(
            "Employee dashboard error:",
            error
        );


    }



}