package com.ems.mapper;

import org.springframework.stereotype.Component;

import com.ems.dto.PayrollDto;
import com.ems.entity.Payroll;

@Component
public class PayrollMapper {

    /*
     * Converts Payroll Entity to PayrollDto.
     *
     * Used when sending payroll details
     * from backend to frontend.
     */
    public PayrollDto toDto(Payroll payroll) {

        if (payroll == null) {
            return null;
        }

        return PayrollDto.builder()

                .payrollId(
                        payroll.getPayrollId()
                )

                /*
                 * Convert Employee object
                 * into employeeId.
                 */
                .employeeId(
                        payroll.getEmployee() != null
                                ? payroll.getEmployee().getEmployeeId()
                                : null
                )

                .payrollMonth(
                        payroll.getPayrollMonth()
                )

                .payrollYear(
                        payroll.getPayrollYear()
                )

                .basicSalary(
                        payroll.getBasicSalary()
                )

                .bonus(
                        payroll.getBonus()
                )

                .deductions(
                        payroll.getDeductions()
                )

                .grossSalary(
                        payroll.getGrossSalary()
                )

                .netSalary(
                        payroll.getNetSalary()
                )

                .generatedDate(
                        payroll.getGeneratedDate()
                )

                .paymentStatus(
                        payroll.getPaymentStatus()
                )

                .build();

    }

    /*
     * Converts PayrollDto to Payroll Entity.
     *
     * Employee relationship is not set here.
     *
     * Because DTO contains only employeeId.
     *
     * Service layer will set:
     *
     * payroll.setEmployee(employee);
     */
    public Payroll toEntity(PayrollDto dto) {

        if (dto == null) {
            return null;
        }

        Payroll payroll = new Payroll();

        payroll.setPayrollMonth(
                dto.getPayrollMonth()
        );

        payroll.setPayrollYear(
                dto.getPayrollYear()
        );

        payroll.setBasicSalary(
                dto.getBasicSalary()
        );

        payroll.setBonus(
                dto.getBonus()
        );

        payroll.setDeductions(
                dto.getDeductions()
        );

        payroll.setGrossSalary(
                dto.getGrossSalary()
        );

        payroll.setNetSalary(
                dto.getNetSalary()
        );

        payroll.setGeneratedDate(
                dto.getGeneratedDate()
        );

        payroll.setPaymentStatus(
                dto.getPaymentStatus()
        );

        return payroll;

    }

}