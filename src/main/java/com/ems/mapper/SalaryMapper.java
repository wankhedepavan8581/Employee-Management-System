package com.ems.mapper;


import org.springframework.stereotype.Component;

import com.ems.dto.SalaryDto;
import com.ems.entity.Salary;


@Component
public class SalaryMapper {


    /*
     * Converts Salary Entity to SalaryDto.
     *
     * Used while sending salary details
     * from backend to frontend.
     */
    public SalaryDto toDto(Salary salary) {


        if (salary == null) {
            return null;
        }


        return SalaryDto.builder()

                .salaryId(
                        salary.getSalaryId()
                )


                .employeeId(
                        salary.getEmployee() != null
                        ? salary.getEmployee().getEmployeeId()
                        : null
                )


                .basicSalary(
                        salary.getBasicSalary()
                )


                .bonus(
                        salary.getBonus()
                )


                /*
                 * Entity:
                 * deductions
                 *
                 * DTO:
                 * deduction
                 */
                .deduction(
                        salary.getDeductions()
                )


                .netSalary(
                        salary.getNetSalary()
                )


                .effectiveDate(
                        salary.getEffectiveDate()
                )


                .build();

    }





    /*
     * Converts SalaryDto to Salary Entity.
     *
     * Employee relationship is set in Service layer.
     */
    public Salary toEntity(SalaryDto dto) {


        if (dto == null) {
            return null;
        }


        Salary salary = new Salary();


        salary.setBasicSalary(
                dto.getBasicSalary()
        );


        salary.setBonus(
                dto.getBonus()
        );


        /*
         * DTO:
         * deduction
         *
         * Entity:
         * deductions
         */
        salary.setDeductions(
                dto.getDeduction()
        );


        salary.setNetSalary(
                dto.getNetSalary()
        );


        salary.setEffectiveDate(
                dto.getEffectiveDate()
        );


        return salary;

    }

}