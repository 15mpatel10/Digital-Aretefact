
public class HoursCalculator 
{
    // Works out overtime hours
    public double calculateOvertime(double contractedHours, double hoursWorked)
    {
        if (hoursWorked > contractedHours)
        {
            return hoursWorked - contractedHours;
        }
        else
        {
            return 0;
        }
    }

    // Works out hours below contract
    public double calculateHoursBelowContract(double contractedHours, double hoursWorked)
    {
        if (hoursWorked < contractedHours)
        {
            return contractedHours - hoursWorked;
        }
        else
        {
            return 0;
        }
    }
}
