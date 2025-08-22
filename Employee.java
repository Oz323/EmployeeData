public class Employee {
    public String name;
    public int idNumber;
    public String department;
    public String position;
    public double salary;


    //Constructor with all fields
    public Employee(String name, int idNumber, String department, String position, double salary){
        this.name = name;
        this.idNumber = idNumber;
        this.department = department;
        this.position = position;
        this.salary = salary;
    }

    //no arg constructor
    public Employee(){
        this.name = "";
        this.idNumber = 0;
        this.department = "";
        this.position = "";
        this.salary = 0.0;
    }

    //Constructor name and idNumber only
    public Employee(String name, int idNumber){
        this.name = name;
        this.idNumber = idNumber;
        this.department = "";
        this.position = "";
        this.salary = 0.0;
    }
    //get and set parameters
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getIdNumber(){
        return idNumber;
    }
    public void setIdNumber(int idNumber){
        this.idNumber = idNumber;
    }
    public String getDepartment(){
        return department;
    }
    public void setDepartment(String department){
        this.department = department;
    }
    public String getPosition(){
        return position;
    }
    public void setPosition(String position){
        this.position = position;
    }
    public Double getSalary(){
        return salary;
    }
    public void setSalary(Double salary){
        this.salary = salary;
    }
    @Override
    public String toString(){
        return "Employee [Name= " + name + ", idNumber= " + idNumber +", Department= " + department +
                ", Position= " + position +", Salary= " + salary +"]";
    }
}
