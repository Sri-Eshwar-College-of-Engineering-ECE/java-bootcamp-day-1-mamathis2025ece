
class Employee {
	int basicSalary = 30000;

    void calculateSalary()
    {
        int bonus = 5000;
        int totalSalary = basicSalary + bonus;

        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + totalSalary);
    }

    public static void main(String[] args)
    {
        Employee e = new Employee();
        e.calculateSalary();
    }

}
