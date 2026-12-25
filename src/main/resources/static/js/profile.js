// src/main/resources/static/js/profile.js


document.addEventListener("DOMContentLoaded", function(){


    checkAuthentication();


    loadProfile();



});









async function loadProfile(){



    const employeeId =

        getEmployeeId();





    if(!employeeId){

        return;

    }







    try{



        const response =

            await getRequest(
                "/api/employees/" + employeeId
            );







        if(response.ok){



            const employee =

                await response.json();








            const setValue =

                (id,value)=>{


                    const element =

                        document.getElementById(id);



                    if(element){


                        element.value =
                            value || "";


                    }


                };









            setValue(
                "employeeId",
                employee.id
            );



            setValue(
                "firstName",
                employee.firstName
            );



            setValue(
                "lastName",
                employee.lastName
            );



            setValue(
                "email",
                employee.email
            );



            setValue(
                "phone",
                employee.phone
            );



            setValue(
                "department",
                employee.department?.departmentName
            );



            setValue(
                "role",
                employee.role?.roleName
            );



            setValue(
                "address",
                employee.address?.city
            );





        }




    }
    catch(error){



        console.error(
            "Profile loading error:",
            error
        );



    }



}









const profileForm =

    document.getElementById("profileForm");








if(profileForm){



    profileForm.addEventListener(
        "submit",
        async function(event){



            event.preventDefault();








            const employeeId =

                document.getElementById(
                    "employeeId"
                ).value;








            const updateData = {



                phone:

                    document.getElementById(
                        "phone"
                    ).value,



                address:

                    document.getElementById(
                        "address"
                    ).value



            };








            try{



                const response =

                    await putRequest(

                        "/api/employees/" + employeeId,

                        updateData

                    );








                if(response.ok){



                    showMessage(
                        "Profile updated successfully"
                    );



                }
                else{


                    showMessage(
                        "Profile update failed",
                        "danger"
                    );


                }






            }
            catch(error){



                console.error(
                    "Profile update error:",
                    error
                );



            }





        }
    );


}