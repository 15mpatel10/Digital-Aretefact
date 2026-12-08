import java.util.Scanner;
public class Main 
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner (System.in);

        //create calculator to work out employee hours
        HoursCalculator calculator = new HoursCalculator();

        //Store Employee Records
        Employee[] employees = new Employee[10];

        //Count number of empolyees added
        int employeeCount = 0;

        //controls whether the app is running
        boolean running = true;

        //continue displaying the menu until user exits
        while (running==true)
        {
            displayMenu();

        int select = scanner.nextInt();

        //Decide what happens depending on the users selection
        switch (select)
        {
            case 1:

            //Collect employee information
            scanner.nextLine();

            System.out.println("Enter Employee Name: ");
            String employeeName = scanner.nextLine();

            //Check that the input for employees name is valid
            while (employeeName.equals(""))

                {
                    System.out.println("Employee name cannot be empty. Please enter employee name.");
                    employeeName = scanner.nextLine();
                }
            
            //Collect employee contracted hours
            System.out.println("Enter Contracted Hours: ");
            double contractedHours = scanner.nextDouble();

            //Check input is not negative for contracted hours
            while (contractedHours < 0)
            {
                System.out.println("Contracted hours cannot be negative. Please enter contracted hours.");
                contractedHours = scanner.nextDouble();
            }

            //Check input is not 0
            while (contractedHours == 0)
            {
                System.out.println("Contracted hours cannot be 0. Please enter contracted hours.");
                contractedHours = scanner.nextDouble();

            }

            //Collect employee hours worked
            System.out.println("Enter Hours Worked: ");
            double hoursWorked = scanner.nextDouble();

             //Check input is not negative for hours worked
             while (hoursWorked < 0)
             {
                 System.out.println("Hours worked cannot be negative. Please enter hours worked.");
                 hoursWorked = scanner.nextDouble();
             }
           
            //Create employee based on input from user
            Employee employee = new Employee(employeeName, contractedHours, hoursWorked);

            //Save employee details in the array
            if (employeeCount < employees.length)
            {
                employees[employeeCount] = employee;
                employeeCount++;

                System.out.println("Employee saved successfully.");
            }
            else
            {
                System.out.println("Employee list is full. Cannot save more employees.");
            }


            //Display employee information
            System.out.println();
            System.out.println("=====EMPLOYEE DETAILS=====");

            System.out.println("Employee Name: " + employee.getEmployeeName());
            System.out.println("Contracted Hours: " + employee.getContractedHours());
            System.out.println("Hours Worked: " + hoursWorked);

            //Calculate employee hours based on input from user
            double overtimeHours = calculator.calculateOvertime(contractedHours, hoursWorked);
            double hoursBelowContract = calculator.calculateHoursBelowContract(contractedHours, hoursWorked);


            // Display the results based on input from the user
            if (overtimeHours > 0)
            {
                System.out.println("Overtime Hours: " + overtimeHours);
                System.out.println("STATUS: OVERTIME RECORDED");
            }
            else if (hoursBelowContract > 0)
            {
                System.out.println("Hours Below Contract: " + hoursBelowContract);
                System.out.println("STATUS: BELOW CONTRACTED HOURS");
            }
            else
            {
                System.out.println("Overtime Hours: 0");
                System.out.println("Hours Below Contract: 0");
                System.out.println("STATUS: CONTRACTED HOURS ACHIEVED");
            }

            break;

            case 2:
            //Display employee records when user selects option 2
            System.out.println();
            System.out.println("===== RECORD OF ALL EMPLOYEES=====");

            for (int i = 0; i < employeeCount; i++)

            {
                System.out.println("Employee Name: " + employees[i].getEmployeeName());
                System.out.println("Contracted Hours: " + employees[i].getContractedHours());
                System.out.println("Hours Worked: " + employees[i].getHoursWorked());
            }

            break;

            case 3:

            //Stop the application
            running = false;

            System.out.println("Thank you for using the Staff Hours Calculator");

            break;

            default:
                System.out.println("Invalid Selection, Please choose 1 or 2");
            break;
        }
    }//end of while loop

    scanner.close();

    }//end of main method

    //display main menu

    public static void displayMenu()

{
        System.out.println();
        System.out.println("=======================");
        System.out.println("STAFF HOURS CALCULATOR");
        System.out.println("=======================");

        System.out.println("1. CALCULATE WORKING HOURS");
        System.out.println("2. VIEW ALL EMPLOYEES");
        System.out.println("3. EXIT");

        System.out.println("PLEASE SELECT FROM THE MENU: ");

}

}//end of main class
