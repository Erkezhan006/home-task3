package OCP;

public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee("John", 1000);

        SalaryCalculator calculator = new PermanentEmployeeSalaryCalculator();
        EmployeeSalaryService service = new EmployeeSalaryService(calculator);

        System.out.println("Salary: " + service.calculate(employee));
    }
}
