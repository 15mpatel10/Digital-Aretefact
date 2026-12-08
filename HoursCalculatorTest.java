public class HoursCalculatorTest 
{
    public static void main(String[] args) 
    {
       HoursCalculator calculator = new HoursCalculator();

       // Validate overtime calculation
       double result = calculator.calculateOvertime(40,45);

       if (result == 5)

    {
            System.out.println("Overtime calculation test passed.");
        } 
        else 
        {
            System.out.println("Overtime calculation test failed.");
        }

        // Validate hours below contract
        double result2 = calculator.calculateHoursBelowContract(40,35);

        if (result2 == 5)

    {
            System.out.println("Hours below contract test passed.");
        } 
        else 
        {
            System.out.println("Hours below contract test failed.");
        }

         // Validate contracted hours achieved
        double result3 = calculator.calculateOvertime(40,40);

        if (result3 == 0)

    {
            System.out.println("Contracted hours achieved test passed.");
        } 
        else 
        {
            System.out.println("Contracted hours achieved test failed.");
        }

        // Validate hours worked equals contracted hours
        double result4 = calculator.calculateHoursBelowContract(40,40);

        if (result4 == 0)

    {
            System.out.println("Hours worked equals contracted hours test passed.");
        } 
        else 
        {
            System.out.println("Hours worked equals contracted hours test failed.");
    }
    }
}
    

