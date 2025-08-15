/*
Final Project
Ron Hassan

 */

//these are my imports
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.*;

//this is the beginning of my main method
public class FinalProject {
    public static void main(String[] args) {
        //here's my scanner for user input
        //this will end up holding their selection
        Scanner userSelection = new Scanner(System.in);
        //this array list is going to hold all the students staff and faculty
        ArrayList<Person> people = new ArrayList<>();
        //initialize user selection to zero so the wild happens at least once
        int userSel = 0;
        //might need this to count how many times the loop happens.
        int loopCounter = 0;

        //prints out the beginning of the message for user selection
        //it's outside the wild because this part doesn't get repeated
        System.out.println("\t\t\tWelcome to my Personal Management Program\n\n");
        System.out.println("Choose one of the options\n");

        //my while loop for user selection continues until the user picks eight to exit
        while (userSel != 8) {
            System.out.println("1- Enter the information a faculty");
            System.out.println("2- Enter the information of a student");
            System.out.println("3- Print tuition invoice for a student");
            System.out.println("4- Print faculty information");
            System.out.println("5- Enter the information of a staff member");
            System.out.println("6- Print the information of a staff member");
            System.out.println("7- Delete a person");
            System.out.println("8- Exit Program\n");
            System.out.print("\tEnter your selection: ");

            //takes in input to determine which case will happen.
            //if user input something where  the try catch stops it from crashing
            // and sets number to 99 so the wild just repeats again
            try {
                userSel = userSelection.nextInt();
            }catch (Exception e){
                userSel = 99;
            }

            //all the user selections are just handled by if statements for the corresponding number
            //this one is if statement number one
            if (userSel == 1) {

                //declared references to variables
                boolean idF;
                String currentName;
                String currentFID;
                String currentRank;
                String currentDepartment;
                //if I don't use these nextLine things throughout the code after taking int
                //the code will read a null character as the next input
                userSelection.nextLine();

                //prompts user  for faculty name
                System.out.println("Enter the faculty info: ");
                System.out.print("\t\tName of faculty: ");

                //I didn't really want to limit what the user could put as a name
                currentName = userSelection.nextLine();
                //do while loops will just keep repeating the prompted question until the user gives a valid input
                do {
                    System.out.print("\t\tID: ");
                    currentFID = userSelection.nextLine();
                    //this method checks the ID to make sure it's in the correct format
                    //it's just a bunch of if statements checking each element of the ID string lol
                    if (!Faculty.idChecker(currentFID)) {
                        System.out.println("Invalid ID format. Must be LetterLetterDigitDigitDigitDigit");
                        idF = false;
                        //checks if ID number is already being used
                    } else if (Person.idExists(people, currentFID)) {
                        System.out.println("This ID already in use. Please try again");
                        idF = false;
                    } else {
                        idF = true;
                    }
                } while (!idF);

                //another do while loop for validating rank
                do {
                    System.out.print("\t\tRank: ");
                    currentRank  = userSelection.nextLine();
                    if (!Faculty.rankChecker(currentRank)) {
                        System.out.println("\"" +currentRank +"\"" + " is invalid");
                    }
                    //method to check if Frank is legit or not
                } while (!Faculty.rankChecker(currentRank));

                //another do while loop this unchecking the department is a valid department
                do {
                    System.out.print("\t\tDepartment: ");
                    currentDepartment = userSelection.nextLine();
                    if (!Faculty.departmentChecker(currentDepartment)) {
                        System.out.println("\"" +currentDepartment +"\"" + " is invalid");
                    }
                } while (!Faculty.departmentChecker(currentDepartment));

                //creates new faculty object with the four parameters given from user
                Faculty faculty = new Faculty(currentName, currentFID  , currentRank, currentDepartment);
                people.add(faculty);

                System.out.println("Faculty added!");
                //selection to does the same thing a selection one but for students
            } else if (userSel == 2) {
                //I initialize the variables to be problematic so that the user has to change them
                //otherwise they won't fulfill the requirements for the while loops
                boolean idS;
                String currentName;
                String currentID;
                double gpa = 50000.0;
                int creditTaken = -20 ;
                userSelection.nextLine();

                System.out.println("Enter the student info: ");
                System.out.print("\t\tName of Student: ");
                currentName = userSelection.nextLine();

                //this do while loop use the same ID checker method as above
                do {
                    System.out.print("\t\tID: ");
                    currentID = userSelection.nextLine();
                    if (!Student.idChecker(currentID)) {
                        System.out.println("Invalid ID format. Must be LetterLetterDigitDigitDigitDigit");
                        idS = false;
                        //checks if ID number is already being used
                    } else if (Person.idExists(people, currentID)) {
                        System.out.println("This ID already in use. Please try again");
                        idS = false;
                    } else {
                        idS = true;
                    }
                } while (!idS);

                //while loop for GPA range and try catch block for GPA is double
                while (gpa < 0.0 || gpa > 4.0) {
                    System.out.print("\t\tGPA: ");
                    try {
                        gpa = userSelection.nextDouble();
                        if (gpa < 0.0) {
                            System.out.println("No one is that dumb (Not even you). Please enter a gpa between 0.0 and 4.0.");
                        }//I wasn't sure what to stop the GPA limit at so I assume 5.0 if they are honors or something
                        if (gpa > 5.0){
                            System.out.println("No one is that smart. Please enter gpa between 0.0 and 4.0.");
                        }
                    } catch (Exception e) {
                        System.out.println("Your GPA must be a number! Try again.");
                        userSelection.next();
                    }
                }

                //does not let the input be less than zero
                while (creditTaken < 0) {
                    System.out.print("\t\tCredit hours: ");
                    try {
                        creditTaken = userSelection.nextInt();
                        if (creditTaken < 0) {
                            System.out.println("Please enter a positive amount of credits in whole numbers.");
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid amount of credits. Try again.");
                        userSelection.next(); // Consume the invalid input
                    }
                }

                // creates new student object
                Student student = new Student(currentName, currentID, gpa, creditTaken);
                people.add(student);
                System.out.println("Student added!\n");

                //selection number three just prints the tuition invoice from a method in the student class
            } else if (userSel == 3) {
                userSelection.nextLine();
                String studentToSearchFor;
                System.out.print("\t\tEnter the student’s ID is:");

                studentToSearchFor = userSelection.nextLine();
                //Boolean flag to know to break out of loop if I found the person were looking for
                boolean found = false;

                //for loop searches through the length of the array and looks for an instance of student
                for (int i = 0; i < people.size(); i++) {
                    if (people.get(i) instanceof Student) {
                        //if a student is found it sets my student looker to the student
                        Student studentLooker = (Student) people.get(i);
                        //lastly a checks if the student looker is equal to the student I was looking for
                        //if it does, it uses the print method that I overrided?... Overrode? overwrote?
                        //the print the student invoice in the format
                        if (studentLooker.getId().equals(studentToSearchFor)) {
                            System.out.println("Here is the tuition invoice for " + studentToSearchFor + ":");
                            studentLooker.print();
                            found = true;
                            break;
                        }
                    }
                }

                //if the Boolean flag was still false this happens
                if (!found) {
                    System.out.println("No student matched!\n");
                }

                //selection four is the same kind of print method thing as above for student but for faculty
            } else if (userSel == 4) {
                userSelection.nextLine();
                System.out.print("\t\tEnter the Faculty's ID: ");
                String facultyId = userSelection.nextLine();
                boolean found = false;

                //tried using the enhanced for loop to make Michael to cleaner
                //ngl it was kind of confusing to use
                for (Object ting : people) {
                    if (ting instanceof Faculty) {
                        Faculty personnel = (Faculty) ting;
                        if (personnel.getId().equals(facultyId)) {
                            personnel.print();
                            found = true;
                            break;
                        }
                    }
                }

                //same kind of print statement when found flag is still false
                if (!found) {
                    System.out.println("No faculty member matched!");
                }

                //selection number 5 lets you input information for staff member
                //it functions almost the exact same way as selection 1 and 2
            } else if (userSel == 5) {

                //initialize references to all the variables needed for this selection
                boolean idST;
                String currentName;
                String currentSID;;
                String currentSDepartment;
                String currentStatus;
                userSelection.nextLine();

                System.out.println("Enter the staff info: ");
                System.out.print("\t\tName of staff member: ");

                //takes in any string input as name
                currentName = userSelection.nextLine();

                //same ID check method I used for
                do {
                    System.out.print("\t\tID: ");
                    currentSID = userSelection.nextLine();
                    if (!Staff.idChecker(currentSID)) {
                        System.out.println("Invalid ID format. Must be LetterLetterDigitDigitDigitDigit");
                        idST = false;
                        //checks if ID number is already being used
                    } else if (Person.idExists(people, currentSID)) {
                        System.out.println("This ID already in use. Please try again");
                        idST = false;
                    } else {
                        idST = true;
                    }
                } while (!idST);


                //same do while loop used before
                do {
                    System.out.print("\t\tDepartment: ");
                    currentSDepartment = userSelection.nextLine();
                    if (!Staff.departmentChecker(currentSDepartment)) {
                        System.out.println("\"" +currentSDepartment +"\"" + " is invalid");
                    }
                } while (!Staff.departmentChecker(currentSDepartment));


                //this one just takes in the P or the F
                //when printing I wrote code inside the default getter to have it print out full-time or part-time
                //so basically it stored as just the letter until it gets printed
                do {
                    System.out.print("\t\tStatus, Enter P for Part Time, or Enter F for Full Time: ");
                    currentStatus = userSelection.nextLine();
                    if (!Staff.statusChecker(currentStatus)) {
                        System.out.println("\"" +currentStatus +"\"" + " is invalid");
                    }
                } while (!Staff.statusChecker(currentStatus));


                //builds staff object
                Staff staff = new Staff (currentName, currentSID, currentSDepartment, currentStatus);

                //adds object to the people array
                people.add(staff);
                //prompts user that the staff member has been added successfully
                System.out.println("Staff added!");

                // selection six use of the same print method as selection 3 and 4
            } else if (userSel == 6) {
                userSelection.nextLine();
                System.out.print("\t\tEnter the Staff's ID: ");
                String staffId = userSelection.nextLine();
                boolean found = false;

                //I copy pasted this for loop from my selection number 4 code
                for (Object ting : people) {
                    if (ting instanceof Staff) {
                        Staff personnel = (Staff) ting;
                        if (personnel.getId().equals(staffId)) {
                            personnel.print();
                            found = true;
                            break;
                        }
                    }
                }

                //same if found flag used
                if (!found) {
                    System.out.println("No staff member matched!\n");
                }

                //section number seven deletes a person
            } else if (userSel == 7) {
                //takes in user input for the string ID of the person to be deleted
                //if user messes up this input at all person will be found
                userSelection.nextLine();
                System.out.print("\t\tEnter the ID of the person to delete: ");
                String personId = userSelection.nextLine();
                boolean exists = false;
                //try catch for this for loop
                //throws exception if something weird happens while searching the array for the ID
                try {
                    for (int i = 0; i < people.size(); i++) {
                        Person dude = people.get(i);
                        if (dude.getId().equals(personId)) {
                            //removes person from the array list
                            people.remove(i);
                            //let's user no removal was successful
                            System.out.println("Person removed successfully.\n");
                            //same style of Boolean flag
                            exists = true;
                            //breaks out of loop when person is successfully deleted
                            break;
                        }
                    }

                    //if flag is still false, that means the for loop completed without ever finding the person to delete
                    //so it prints this no such person statement
                    if (!exists) {
                        System.out.println("Sorry no such person exists.\n");
                    }
                    //throws will when not valid ID is entered
                } catch (Exception e) {
                    System.out.println("An error occurred. Please ensure you enter a valid ID.");
                }
                //finally selection number 8 that exits the main  while loop
            } else if (userSel == 8) {
                String reportChoice;
                //do while loop prompts the user if they want to make a reporter not
                do {
                System.out.print("Would you like to create the report? (Y/N): ");
                //eats the null character after taking integer
                userSelection.nextLine();
                //sets user input equal to variable
                reportChoice  =  userSelection.nextLine();
                try{
                    //changes it to lowercase for ease of comparing
                    reportChoice = reportChoice.toLowerCase();
                }catch (Exception e){
                    System.out.println("you entered something weird.");
                }
                //if anything besides the letter Y or N is inputted prompts the user to make the correction and repeats the loop
                    if (!reportChoice.equals("y") && !reportChoice.equals("n")) {
                        System.out.println("YOU CAN ONLY ENTER THE LETTER Y OR THE LETTER N");
                    }
                    //keeps repeating the loop until the condition is met
                }while (!reportChoice.equals("y") && !reportChoice.equals("n"));

                //if statement activates if the letter Y was selected
                if (reportChoice.equalsIgnoreCase("y")) {
                    //prompts the user for how they want the students sorted
                    System.out.print("Would like to sort your students by descending gpa or name (1 for gpa, 2 for name): ");
                    int sortStyle = 0;
                    //another flag
                    boolean isInt = false;
                    while (!isInt) {
                        //try catch block for taking in integer of how you want students sorted
                        try {
                            sortStyle = userSelection.nextInt();
                            userSelection.nextLine();
                            if (sortStyle == 1) {
                                isInt = true;
                            }else if (sortStyle ==2){
                                isInt = true;
                            }else {
                                //if you didn't pick number one or two prompts user to try again
                                isInt = false;
                                System.out.println("You did not pick 1 or 2");
                                System.out.println("Try again: ");
                                //still needs to clear the no character for this while loop
                                userSelection.nextLine();
                            }
                            //this catch block does the same prompt for user to pick one or two
                            //this is more if they didn't put in integer and it throws an exception
                        } catch (Exception e) {
                            System.out.println("You did not pick 1 or 2");
                            System.out.println("Try again: ");
                            userSelection.nextLine();
                        }
                    }//try catch block for printing to the text file
                    //most all of this code is strongly based off my homework 5 from this class
                    try (PrintWriter writer = new PrintWriter("report.txt")) {
                        String date = new SimpleDateFormat("MM/dd/yyyy").format(new Date());
                        String reportHeader = "\t\t\tReport created on " + date + "\n";
                        writer.println(reportHeader);
                        writer.println("\t\t\t***********************");
                        writer.println("Faculty Members");
                        writer.println("-------------------------");

                        // Writing Faculty members using another enhanced for loop again
                        //just goes to each instance of faculty and prints their lines into the text document
                        for (Object ting : people) {
                            if (ting instanceof Faculty) {
                                Faculty fPerson = (Faculty) ting;
                                writer.println(fPerson.getFullName());
                                writer.println("ID: " + fPerson.getId());
                                writer.println(fPerson.getRank() + ", " + fPerson.getDepartment());
                                writer.println();
                            }
                        }//prompts text document section for staff members
                        writer.println("Staff Members");
                        writer.println("-------------------");

                        //enhance for loop again this time for staff members
                        for (Object ting : people) {
                            if (ting instanceof Staff) {
                                Staff staffMember = (Staff) ting;
                                //prints all staff members parts into the text document
                                writer.println(staffMember.getFullName());
                                writer.println("ID: " + staffMember.getId());
                                writer.println(staffMember.getDepartment() + ", " + staffMember.getStatus());
                                writer.println();
                            }
                        }
                        //made a new array to hold the students after they are sorted
                        ArrayList<Student> studentList = new ArrayList<>();
                        //this one moves any instance of student into the new array
                        for (Object ting : people) {
                            if (ting instanceof Student) {
                                studentList.add((Student) ting);
                            }
                        }

                        //this part took me a long time to figure out how to use
                        //if they chose sort style 1 use collection sort to sort them by GPA reversed
                        if (sortStyle == 1) {
                            Collections.sort(studentList, Comparator.comparingDouble(Student::getGpa).reversed());
                            //if they didn't choose sort style1 then uses sort style 2
                            //same thing of using collections comparator
                        } else {
                            Collections.sort(studentList, Comparator.comparing(Person::getFullName));
                        }

                        //prompts for printing into the text what sort style was used
                        writer.println("Students (Sorted by " + (sortStyle == 1 ? "gpa" : "name") + " in descending order)");
                        writer.println("-----------");

                        //enhanced for loop prints each kid from our new array list
                        for (Student kid : studentList) {
                            writer.println(kid.getFullName());
                            writer.println("ID: " + kid.getId());
                            writer.println("Gpa: " + kid.getGpa());
                            writer.println("Credit hours: " + kid.getCreditstaken());
                            writer.println(); // For an empty line
                        }

                        System.out.println("Report created and saved on your hard drive!");
                        //if there was an error at all in the text document making this is the catch for it
                    } catch (IOException e) {
                        System.out.println("An error occurred while writing the report.");
                    }
                }
                //this says goodbye lol
                System.out.println("Goodbye!");

                //this is the prompt for if anything besides the numbers 1 through 8 was used in the selection while loop
            } else {
                System.out.println("\n\n");
                System.out.println("Invalid entry! Please try again..");
                userSelection.nextLine();
                System.out.println("\n\n");
            }

        }

    }


}
//this next section holds all my classes
//abstract class person, as requested
abstract class Person{
    private String id;
    private String fullName;

    //basic setters and getters
    //I have the IDE generate most of the setters and getters even if they weren't used
    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    //this enhanced for loop will search through the person array and check if the ID already exists
    public static boolean idExists(ArrayList<Person> people, String id) {
        for (Person person : people) {
            if (person.getId().equalsIgnoreCase(id)) {
                return true;
            }
        }
        return false;
    }

    //the print method to be inherited by other classes
    public abstract void print();
}

//Class for students
class Student extends Person{
    //mi variables
    private double gpa;
    private int creditstaken;
    //setters and getters
    public double getGpa() {
        return gpa;
    }
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    public int getCreditstaken() {
        return creditstaken;
    }
    public void setCreditstaken(int creditstaken) {
        this.creditstaken = creditstaken;
    }

    //I didn't really use the default constructor
    public Student() {
        // default constructor
        System.out.println("Student");
    }
    //method I made to check the ID validity
    //it just returns false if the character (or int) at the corresponding section is and what is supposed to be
    public static boolean idChecker(String id) {
        // Check if the length of the ID is not exactly 6 characters
        if (id.length() != 6) {
            return false;
        }
        char looking = id.charAt(0);
        if (!Character.isLetter(looking)){
            return false;
        }
        looking = id.charAt(1);
        if (!Character.isLetter(looking)){
            return false;
        }
        looking = id.charAt(2);
        if (!Character.isDigit(looking)){
            return false;
        }
        looking = id.charAt(3);
        if (!Character.isDigit(looking)){
            return false;
        }
        looking = id.charAt(4);
        if (!Character.isDigit(looking)){
            return false;
        }
        looking = id.charAt(5);
        if (!Character.isDigit(looking)){
            return false;
        }
        // If all checks pass, return true and breaks the loop
        return true;
    }

    //constructor I made the set variables for my objects
    //note that full name and ID have to be called in a method because they are inherited
    public Student(String fullName, String id, double gpa, int creditsTaken) {
        this.setFullName(fullName);
        this.setId(id);
        this.gpa = gpa;
        this.creditstaken = creditsTaken;
    }

    // Tuition calculator Method
    //I decided to override this print method to just print the tuition invoice since I didn't know what else to override it with
    //and it's pretty much the only thing I was printing besides when outputting students to the text document
    @Override
    public void print() {
        //sets the default discount to 0
        //this is really just for printing in the invoice at the end for how much discount was received
        double smartyPantsDiscount = 0.0;
        double tuitionRate = 236.45;
        double administrativeFee = 52;
        double totalPayment = (tuitionRate * this.creditstaken) + administrativeFee;
        //checks if the GPA is high enough to get the discount
        if (this.gpa >= 3.85) {
            totalPayment = totalPayment * 0.75;
            //makes variable for printing how much discount was received
            smartyPantsDiscount = ((tuitionRate * this.creditstaken) + administrativeFee) * 0.25;
        }
        System.out.println("---------------------------------------------------------------------------");
        System.out.println(this.getFullName() + "\t\t" + this.getId());
        System.out.println("Credit Hours: " + this.creditstaken + " ($236.45/credit hour)");
        System.out.println("Fees: $" + String.format("%.2f", administrativeFee));
        System.out.print("Total payment (after discount): $" + String.format("%.2f", totalPayment));
        System.out.println("\t\t ($" + String.format("%.2f", smartyPantsDiscount) + " discount applied)");
        System.out.println("---------------------------------------------------------------------------");
    }

}
//abstract class for employee
//this class is going to end up being inherited by staff and faculty
abstract class Employee extends Person{
    //variable for department ends up being inherited by both staff and faculty
    private String department;
    //setters and getters
    //capitalizes the first letter of the department if it's not null
    //this would only happen after the department has been checked if it's a real department in the first place
    public String getDepartment() {
        if (department != null && department.length() > 0) {
            return Character.toUpperCase(department.charAt(0)) + department.substring(1).toLowerCase();
        }
        return department;
    }
    //this method gets called by faculty and staff because they can't access department string directly
    public void setDepartment(String department) {
        this.department = department;
    }

    //department validation
    //besides department validation this method also does the capitalizing of the first letter of the department
    public static boolean departmentChecker(String department) {
        //sets the receive department to lowercase
        department = department.toLowerCase();

        //since there's only three departments I just have it check directly with each of those
        if (department.equals("mathematics")) {
            return true;
        } else if (department.equals("engineering")) {
            return true;
        } else if (department.equals("english")) {
            return true;
            //if it aint one of those 3 then returns false
        } else {
            return false;
        }
    }
}
//class for faculty objects
class Faculty extends Employee{
    //variable
    private String rank;
    //setters and getters
    //in this class I decided to handle the need for first letter uppercase in the getter itself
    public String getRank() {
        return Character.toUpperCase(rank.charAt(0)) + rank.substring(1).toLowerCase();
    }
    //setter ended up not being really useful because I used a different constructor and this one's not being inherited
    public void setRank(String rank) {
        this.rank = rank;
    }

    //speaking of the constructor here it is
    public Faculty(String fullName, String id, String rank, String department) {
        this.setFullName(fullName);
        this.setId(id);
        this.rank = rank;
        this.setDepartment(department);
    }

    //another overridden print method this one for faculty
    //this method gets called when option number 4 is selected by user
    @Override
    public void print() {
        System.out.println("---------------------------------------------------------------------------");
        System.out.println( getFullName()+  "\t\t" + getId());
        System.out.println( getDepartment() + " Department, " + getRank());
        System.out.println("---------------------------------------------------------------------------");
    }

    //same ID checker method used in student and staff
    public static boolean idChecker(String id) {
        // Check if the length of the ID is not exactly 6 characters
        if (id.length() != 6) {
            return false;
        }
        char looking = id.charAt(0);
        if (!Character.isLetter(looking)){
            return false;
        }
        looking = id.charAt(1);
        if (!Character.isLetter(looking)){
            return false;
        }
        looking = id.charAt(2);
        if (!Character.isDigit(looking)){
            return false;
        }
        looking = id.charAt(3);
        if (!Character.isDigit(looking)){
            return false;
        }
        looking = id.charAt(4);
        if (!Character.isDigit(looking)){
            return false;
        }
        looking = id.charAt(5);
        if (!Character.isDigit(looking)){
            return false;
        }
        // If all checks pass, return true
        return true;
    }
    //checks user input for rank is correct
    public static boolean rankChecker(String rank) {
        //only two ranks available both in lowercase
        //takes user input puts it to lowercase
        rank = rank.toLowerCase();
        //checks against each rank directly
        if (rank.equals("professor")){
            return true;
        }else if (rank.equals("adjunct")){
            return true;
        }else{
            return false;
        }
    }
}
//class for staff members
class Staff extends Employee{
    //variables
    private String status;
    //setter and getter
    //I used the default getter to set conditions for printing out full-time or part-time
    public String getStatus() {
        //if user entered F this return the word full-time instead of "f"
        if (status.equalsIgnoreCase("f")) {
            return "Full Time";
            //same thing here for P
        } else if (status.equalsIgnoreCase("p")) {
            return "Part Time";
        } else {
            //full-time and part-time are the only options
            //but I kept getting weird warnings if I didn't have a return in this method
            //so I left this here
            return status;
        }
    }

    //another unused setter... so sad...
    public void setStatus(String status) {
        this.status = status;
    }
    //other constructor I made to build my staff objects
    public Staff(String fullName, String id, String department, String status) {
        this.setFullName(fullName);
        this.setId(id);
        this.status = status;
        this.setDepartment(department);
    }
    //same ID checker method copied and pasted from my above class
    public static boolean idChecker(String id) {
        // Check if the length of the ID is not exactly 6 characters
        if (id.length() != 6) {
            return false;
        }
        char looking = id.charAt(0);
        if (!Character.isLetter(looking)){
            return false;
        }
        looking = id.charAt(1);
        if (!Character.isLetter(looking)){
            return false;
        }
        looking = id.charAt(2);
        if (!Character.isDigit(looking)){
            return false;
        }
        looking = id.charAt(3);
        if (!Character.isDigit(looking)){
            return false;
        }
        looking = id.charAt(4);
        if (!Character.isDigit(looking)){
            return false;
        }
        looking = id.charAt(5);
        if (!Character.isDigit(looking)){
            return false;
        }
        // If all checks pass, return true
        return true;
    }

    //this method is for validating the status inputted by user's letter f  or the letter p
    public static boolean statusChecker(String status) {
        status = status.toLowerCase();

        //checks if it's an F or P anything else it returns false
        if (status.equals("f")) {
            return true;
        } else if (status.equals("p")) {
            return true;
        } else {
            return false;
        }
    }
    //my final overridden print method for printing out staff info if user selects option 6
    @Override
    public void print() {
        System.out.println("---------------------------------------------------------------------------");
        System.out.println(getFullName()+ "\t\t" + getId());
        System.out.println(getDepartment() +" Department, " + getStatus());
        System.out.println("---------------------------------------------------------------------------");
    }
}