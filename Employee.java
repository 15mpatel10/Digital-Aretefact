public class Employee {
    //Employee Information
    private String employeeName;
    private double contractedHours;
    private double hoursWorked;

    // Saves employee details
    public Employee(String employeeName, double contractedHours, double hoursWorked)
{
    this.employeeName = employeeName;
    this.contractedHours = contractedHours;
    this.hoursWorked = hoursWorked;
}
    // Gets employee name
    public String getEmployeeName()
    {
        return employeeName;
    }

    // Gets contracted hours
    public double getContractedHours()
    {
        return contractedHours;
    }

    // Gets hours worked
    public double getHoursWorked()
    {
        return hoursWorked;
    }

    // Changes employee name
    public void setEmployeeName(String employeeName)
    {
        this.employeeName = employeeName;
    }
    
    // Changes contracted hours
    public void setContractedHours(double contractedHours)
    {
        this.contractedHours = contractedHours;
    }

    // Changes hours worked
    public void setHoursWorked(double hoursWorked)
    {
        this.hoursWorked = hoursWorked;
    }






}
