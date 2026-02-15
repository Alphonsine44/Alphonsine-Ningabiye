package za.ac.cput.domain;

public class Employee {
    private String employeeNumber;
    private String firstName;
    private String lastName;

    Employee(){
    }

    public Employee(String employeeNumber,String firstName,String lastName) {
        this.employeeNumber=employeeNumber;
        this.firstName=firstName;
        this.lastName = lastName;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public void setLastName(String lastName){
        this.lastName=lastName;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeNumber='" + employeeNumber + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';
    }
    public static void main(String[] args) {
        Employee emp1= new Employee("1","Alpho","nico");
        Employee emp2= new Employee("2","popo","alpo");



        System.out.println(emp1.toString());
        System.out.println(emp2.toString());
    }

    }
