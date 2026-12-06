import java.util.Arrays;

public class MainClass {

    Employee employee1 = new Employee("Arman", 213000, 13);
    Employee employee2 = new Employee("Taron", 2130000, 15);
    Employee employee3 = new Employee("Tosya", 250000, 8);
    Employee employee4 = new Employee("Mart", 21555, 4);
    Employee employee5 = new Employee("Mart2", 77777, 1);
    Employee employee6 = new Employee("Businessicem", 777777, 10);

    //массив объектов
    Employee [] allEmployees = new Employee[] {employee1, employee2, employee3, employee4, employee5, employee6};

    Employee [] employeesFromIt = new Employee[] {employee1, employee2, employee3};
    Employee [] employeesFromElectric = new Employee[] {employee4, employee5};
    Employee [] employeesFromBusiness = new Employee[] {employee6};


    Department departmentIt = new Department("IT", employeesFromIt);
    Department departmentElectric = new Department("Electric", employeesFromElectric);
    Department departmentFromBusiness = new Department("Business", employeesFromBusiness);

    Department [] allDepartmentsInCompany = new Department[] {departmentIt, departmentElectric, departmentFromBusiness};

    Company company = new Company("Armans Group", allDepartmentsInCompany);

    static MainClass mainObject = new MainClass();



    public static void main(String[] args) {
        //mainObject.allStructureOfCompany();
        //System.out.println(mainObject.employeeWithMostSalary());
        //System.out.println(mainObject.departmentWithMostAverageSalary());
        //System.out.println(mainObject.countOfAllEmployees());
        //System.out.println(mainObject.mostExperience());
        //mainObject.employeesWithSalaryMoreThanAverageInCompany();
        //System.out.println(mainObject.departmentWithMostEmployees());
        System.out.println(mainObject.companyMonthSalaryToPay());
    }

    void allStructureOfCompany () {
        System.out.println(company.getName());

        for (Department department: allDepartmentsInCompany) {
            System.out.println(department.getName());
        }
        for (Employee emp: allEmployees) {
            System.out.println(emp.getName());
        }
    }

    double employeeWithMostSalary () {
        double maxSalary = 0;
        for (Employee emp: allEmployees) {
            if (emp.getSalary() > maxSalary) {
                maxSalary = emp.getSalary();
            }
        }
        return maxSalary;
    }

    double departmentWithMostAverageSalary () {
        double sumOfITDepartment = 0;
        double sumOfElectricDepartment = 0;
        double sumOfBusinessDepartment = 0;

        for (int i = 0; i < employeesFromIt.length; i++) {
            sumOfITDepartment += employeesFromIt[i].getSalary();
        }
        double avgSumOfITDepartment = sumOfITDepartment/employeesFromIt.length;

        for (int i = 0; i < employeesFromElectric.length; i++) {
            sumOfElectricDepartment += employeesFromElectric[i].getSalary();
        }
        double avgSumOfElectricDepartment = sumOfElectricDepartment/employeesFromElectric.length;

        for (int i = 0; i < employeesFromBusiness.length; i++) {
            sumOfBusinessDepartment += employeesFromBusiness[i].getSalary();
        }
        double avgSumOfBusinessDepartment = sumOfBusinessDepartment/employeesFromBusiness.length;

        double maxAvgSalary = 0;
        double [] allAverageSalariesInDepartments = new double[] {avgSumOfITDepartment, avgSumOfElectricDepartment, avgSumOfBusinessDepartment};
        for (double avgSalary: allAverageSalariesInDepartments) {
            if (avgSalary > maxAvgSalary) {
                maxAvgSalary = avgSalary;
            }
        }
        return maxAvgSalary;
    }

    int countOfAllEmployees () {
        return allEmployees.length;
    }

    String mostExperience () {
        int mostExperience = 0;
        String employeeNameWithMostExperience = "";
        for (Employee employee: allEmployees) {
            if (employee.experience > mostExperience) {
                mostExperience = employee.getExperience();
                employeeNameWithMostExperience = employee.getName();
            }
        }
        return employeeNameWithMostExperience;
    }

    void employeesWithSalaryMoreThanAverageInCompany () {
        double sumSalaryInCompany = 0;
        for (Employee employee: allEmployees) {
            sumSalaryInCompany += employee.getSalary();
        }
        double avgSalaryInCompany = sumSalaryInCompany/allEmployees.length;

        for (Employee employee: allEmployees) {
            if (employee.getSalary() > avgSalaryInCompany) {
                System.out.println(employee.getName() + " " + employee.getSalary() + " " + employee.getExperience());
            }
        }
    }

    String departmentWithMostEmployees () {
        int mostCountOfEmployeesInDepartment = 0;
        String departmentWithMostEmployeesInCompany = "";
        for (int i = 0; i < allDepartmentsInCompany.length; i++) {
            if (allDepartmentsInCompany[i].getEmployees().length > mostCountOfEmployeesInDepartment) {
                mostCountOfEmployeesInDepartment = allDepartmentsInCompany[i].getEmployees().length;
                departmentWithMostEmployeesInCompany = allDepartmentsInCompany[i].getName();
            }
        }
        return departmentWithMostEmployeesInCompany;
    }

    double companyMonthSalaryToPay () {
        double companyMonthSalary = 0;
        for (Employee employee: allEmployees) {
            companyMonthSalary += employee.getSalary();
        }
        return companyMonthSalary;
    }

}
