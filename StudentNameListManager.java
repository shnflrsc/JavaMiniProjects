
import java.util.Scanner;
import java.util.ArrayList;

public class StudentNameListManager {
    
    static Scanner input = new Scanner(System.in);
    static ArrayList<String> studentNames = new ArrayList<>();
    
    public static void main(String[] args) {
        mainMenu();
    }
    
    public static void mainMenu() {
		
        char choice;
        
        do {
			
			clearScreen();
            
            System.out.println("================================================");
            System.out.println("           STUDENT NAME LIST MANAGER");
            System.out.println("================================================");
            
            System.out.println("[D] Display all students");
            System.out.println("[A] Add students");
            System.out.println("[R] Remove student");
            System.out.println("[E] Exit");
            
            System.out.print("\nEnter choice: ");
            choice = input.nextLine().toLowerCase().charAt(0);
            
            switch (choice) {
                case 'd' -> {
					clearScreen();
					
					System.out.println("================================================");
					System.out.println("              DISPLAY ALL STUDENTS");
					System.out.println("================================================");
					
                    displayAllStudents();
					pause();
                }
                case 'a' -> {
					clearScreen();
                    addStudents();
                }
                case 'r' -> {
					clearScreen();
                    removeStudent();
                }
                case 'e' -> {}
                default -> {
					System.out.println("Invalid choice.");
					pause();
					clearScreen();
				}
            }
            
        } while (choice != 'e');
        
    }
    
    public static void displayAllStudents() {
        
        if (!studentNames.isEmpty()) {
            String[] name;

            for (int i = 0; i < studentNames.size(); i++) {
                name = studentNames.get(i).split(",");
                System.out.printf("Student %d: %s, %s\n", (i + 1), name[0], name[1]);
            }
        } else {
            System.out.println("Please add students first.");
        }
    }
    
    public static void addStudents() {
        
        int loops;
        String name;
        
        System.out.println("================================================");
        System.out.println("                  ADD STUDENTS");
        System.out.println("================================================");
        
        do {
            try {
                System.out.print("How many students to add (0 to cancel): ");
                loops = Integer.parseInt(input.nextLine());
                
                if (loops >= 0) {
                    break;
                } else {
                    System.out.println("Number of students should be more than 0.");
                }
                
            } catch (NumberFormatException e) {
                System.out.println("Invalid number of students");
            }
        } while (true);
        
        if (loops != 0) {
			for (int i = 1; i <= loops; i++) {
            
			do {
				System.out.printf("Enter student %d (LAST NAME, First Name M.I.): ", i);
				name = input.nextLine();
				
				if (name.split(",").length == 2) {
					break;
				} else {
					System.out.println("Last name and first name with M.I. must be separated by comma.");
				}
			} while (true);
            
            studentNames.add(name);
			}
        
			System.out.println();
			displayAllStudents();
		
			pause();
		} else {
			System.out.println("Adding students cancelled.");
			pause();
		}
    }
    
    public static void removeStudent() {
        
		System.out.println("================================================");
        System.out.println("                 REMOVE STUDENT");
        System.out.println("================================================");
		
        if (!studentNames.isEmpty()) {
            int number;

			displayAllStudents();

            do {
                try {
                    System.out.print("\nEnter number of student to remove (0 to cancel): ");
                    number = Integer.parseInt(input.nextLine());

                    if (number > studentNames.size()) {
                        System.out.println("Invalid student number.");
                    } else if (number < 0) {
                        System.out.println("Invalid student number.");
                    } else {
                        break;
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Invalid student number.");
                }
            } while (true);

            if (number != 0) {
				studentNames.remove((number - 1));

				if (!studentNames.isEmpty()) {
					displayAllStudents();
				} else {
					System.out.println("There are no students left.");
				}
			} else {
				System.out.println("Remove student cancelled.");
			}
        } else {
            System.out.println("There are no students to remove.");
        }
        
		pause();
    }
	
	public static void clearScreen() {
		try {
			if (System.getProperty("os.name").contains("Windows")) {
				new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
			} else {
				new ProcessBuilder("clear").inheritIO().start().waitFor();
			}
		} catch (Exception e) {
			for (int i = 0; i < 50; i++) {
				System.out.println();
			}
		}
	}
	
	public static void pause() {
		System.out.print("\nPress enter to continue.");
		input.nextLine();
	}
}
