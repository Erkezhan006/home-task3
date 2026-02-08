package OCP;

public class EmployeeSalaryService {
    private SalaryCalculator salaryCalculator;

    public EmployeeSalaryService(SalaryCalculator salaryCalculator) {
        this.salaryCalculator = salaryCalculator;
    }

    public double calculate(Employee employee) {
        return salaryCalculator.calculateSalary(employee);
    }
}
