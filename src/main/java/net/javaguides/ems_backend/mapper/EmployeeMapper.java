package net.javaguides.ems_backend.mapper;

import net.javaguides.ems_backend.dto.EmployeeDto;
import net.javaguides.ems_backend.entity.Employee;

public class EmployeeMapper {

    public static EmployeeDto mapToEmployeeDto(Employee employee) {
        return new EmployeeDto(
                employee.getId(),
                employee.getFirstName(), // Fixed: Changed 'getfirstName' to 'getFirstName'
                employee.getLastName(),  // Fixed: Changed 'getlastName' to 'getLastName'
                employee.getEmail()
        );
    }

    public static Employee mapToEmployee(EmployeeDto employeeDto) {
        return new Employee(
                employeeDto.getId(),
                employeeDto.getFirstName(), // Fixed: Changed 'getfirstName' to 'getFirstName'
                employeeDto.getLastName(),  // Fixed: Changed 'getlastName' to 'getLastName'
                employeeDto.getEmail()
        );
    }
}
