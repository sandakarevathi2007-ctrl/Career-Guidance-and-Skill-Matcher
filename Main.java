
package careerguidance;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // Select Career Role
    public static String chooseRole(Scanner sc) {

        System.out.println("\n===== SELECT CAREER ROLE =====");
        System.out.println("1. Java Developer");
        System.out.println("2. Python Developer");
        System.out.println("3. Frontend Developer");
        System.out.println("4. Full Stack Developer");
        System.out.println("5. Database Developer");

        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                return "Java Developer";
            case 2:
                return "Python Developer";
            case 3:
                return "Frontend Developer";
            case 4:
                return "Full Stack Developer";
            case 5:
                return "Database Developer";
            default:
                System.out.println("Invalid career choice!");
                return null;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO studentDAO = new StudentDAO();
        SkillDAO skillDAO = new SkillDAO();
        StudentSkillDAO studentSkillDAO = new StudentSkillDAO();

        RecommendationDAO recommendationDAO =
                new RecommendationDAO();

        SkillProgressDAO progressDAO =
                new SkillProgressDAO();

        ProgressDashboardDAO dashboardDAO =
                new ProgressDashboardDAO();

        RoadmapProgressDAO roadmapProgressDAO =
                new RoadmapProgressDAO();

        RoadmapDashboardDAO roadmapDashboardDAO =
                new RoadmapDashboardDAO();

        StudentProfileDAO profileDAO =
                new StudentProfileDAO();

        CareerProgressReportDAO reportDAO =
                new CareerProgressReportDAO();

        while (true) {

            System.out.println("\n===== CAREER GUIDANCE SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // STUDENT REGISTRATION
                case 1:

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    Student student = new Student(
                            0, name, email, password
                    );

                    if (studentDAO.registerStudent(student)) {
                        System.out.println("Registration successful!");
                    } else {
                        System.out.println("Registration failed!");
                    }

                    break;

                // STUDENT LOGIN
                case 2:

                    System.out.print("Enter Email: ");
                    String loginEmail = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String loginPassword = sc.nextLine();

                    Student loggedIn =
                            studentDAO.loginStudent(
                                    loginEmail,
                                    loginPassword
                            );

                    if (loggedIn != null) {

                        System.out.println(
                                "\nWelcome, " + loggedIn.getName()
                        );

                        while (true) {

                            System.out.println("\n===== STUDENT MENU =====");
                            System.out.println("1. View Skills");
                            System.out.println("2. Select Skills");
                            System.out.println("3. View Career Recommendations");
                            System.out.println("4. View Saved Recommendations");
                            System.out.println("5. Track Skill Progress");
                            System.out.println("6. View Learning Dashboard");
                            System.out.println("7. Track Career Roadmap");
                            System.out.println("8. Logout");
                            System.out.println("9. View Student Profile");
                            System.out.println("10. View Career Progress Report");

                            System.out.print("Enter choice: ");

                            int studentChoice = sc.nextInt();
                            sc.nextLine();

                            // OPTION 1: VIEW SKILLS
                            if (studentChoice == 1) {

                                ArrayList<Skill> skills =
                                        skillDAO.getAllSkills();

                                System.out.println("\nAvailable Skills:");

                                for (Skill s : skills) {
                                    System.out.println(
                                            s.getSkillId() + ". "
                                            + s.getSkillName()
                                    );
                                }

                            }

                            // OPTION 2: SELECT SKILLS
                            else if (studentChoice == 2) {

                                ArrayList<Skill> skills =
                                        skillDAO.getAllSkills();

                                System.out.println("\nAvailable Skills:");

                                for (Skill s : skills) {
                                    System.out.println(
                                            s.getSkillId() + ". "
                                            + s.getSkillName()
                                    );
                                }

                                System.out.print(
                                        "Enter Skill ID to select: "
                                );

                                int skillId = sc.nextInt();
                                sc.nextLine();

                                if (studentSkillDAO.addStudentSkill(
                                        loggedIn.getStudentId(),
                                        skillId)) {

                                    System.out.println(
                                            "Skill added successfully!"
                                    );

                                    progressDAO.addProgress(
                                            loggedIn.getStudentId(),
                                            skillId
                                    );

                                } else {

                                    System.out.println(
                                            "Could not add skill. "
                                            + "Check the ID or whether "
                                            + "it was already selected."
                                    );
                                }

                            }

                            // OPTION 3: CAREER RECOMMENDATIONS
                            else if (studentChoice == 3) {

                                recommendationDAO.generateRecommendations(
                                        loggedIn.getStudentId()
                                );

                            }

                            // OPTION 4: SAVED RECOMMENDATIONS
                            else if (studentChoice == 4) {

                                recommendationDAO.viewSavedRecommendations(
                                        loggedIn.getStudentId()
                                );

                            }

                            // OPTION 5: SKILL PROGRESS
                            else if (studentChoice == 5) {

                                while (true) {

                                    System.out.println(
                                            "\n===== SKILL PROGRESS MENU ====="
                                    );

                                    System.out.println("1. Initialize Skill Progress");
                                    System.out.println("2. Update Skill Status");
                                    System.out.println("3. View Skill Progress");
                                    System.out.println("4. Back to Student Menu");

                                    System.out.print("Enter choice: ");

                                    int progressChoice = sc.nextInt();
                                    sc.nextLine();

                                    if (progressChoice == 1) {

                                        System.out.print("Enter Skill ID: ");

                                        int skillId = sc.nextInt();
                                        sc.nextLine();

                                        progressDAO.addProgress(
                                                loggedIn.getStudentId(),
                                                skillId
                                        );

                                    } else if (progressChoice == 2) {

                                        System.out.print("Enter Skill ID: ");

                                        int skillId = sc.nextInt();
                                        sc.nextLine();

                                        System.out.println("\nSelect Status:");
                                        System.out.println("1. Not Started");
                                        System.out.println("2. In Progress");
                                        System.out.println("3. Completed");

                                        System.out.print("Enter status choice: ");

                                        int statusChoice = sc.nextInt();
                                        sc.nextLine();

                                        String status;

                                        switch (statusChoice) {
                                            case 1:
                                                status = "Not Started";
                                                break;
                                            case 2:
                                                status = "In Progress";
                                                break;
                                            case 3:
                                                status = "Completed";
                                                break;
                                            default:
                                                System.out.println(
                                                        "Invalid status choice!"
                                                );
                                                continue;
                                        }

                                        progressDAO.updateProgress(
                                                loggedIn.getStudentId(),
                                                skillId,
                                                status
                                        );

                                    } else if (progressChoice == 3) {

                                        progressDAO.viewProgress(
                                                loggedIn.getStudentId()
                                        );

                                    } else if (progressChoice == 4) {

                                        break;

                                    } else {

                                        System.out.println("Invalid choice!");
                                    }
                                }

                            }

                            // OPTION 6: LEARNING DASHBOARD
                            else if (studentChoice == 6) {

                                dashboardDAO.viewDashboard(
                                        loggedIn.getStudentId()
                                );

                            }

                            // OPTION 7: CAREER ROADMAP TRACKING
                            else if (studentChoice == 7) {

                                while (true) {

                                    System.out.println(
                                            "\n===== CAREER ROADMAP MENU ====="
                                    );

                                    System.out.println("1. Initialize Career Roadmap");
                                    System.out.println("2. Update Roadmap Step Status");
                                    System.out.println("3. View Roadmap Progress");
                                    System.out.println("4. View Roadmap Dashboard");
                                    System.out.println("5. Back to Student Menu");

                                    System.out.print("Enter choice: ");

                                    int roadmapChoice = sc.nextInt();
                                    sc.nextLine();

                                    if (roadmapChoice == 1) {

                                        String roleName = chooseRole(sc);

                                        if (roleName != null) {
                                            roadmapProgressDAO.initializeRoadmap(
                                                    loggedIn.getStudentId(),
                                                    roleName
                                            );
                                        }

                                    } else if (roadmapChoice == 2) {

                                        String roleName = chooseRole(sc);

                                        if (roleName == null) {
                                            continue;
                                        }

                                        System.out.print("Enter Step Number: ");

                                        int stepNumber = sc.nextInt();
                                        sc.nextLine();

                                        System.out.println("\nSelect Status:");
                                        System.out.println("1. Not Started");
                                        System.out.println("2. In Progress");
                                        System.out.println("3. Completed");

                                        System.out.print("Enter status choice: ");

                                        int statusChoice = sc.nextInt();
                                        sc.nextLine();

                                        String status;

                                        switch (statusChoice) {
                                            case 1:
                                                status = "Not Started";
                                                break;
                                            case 2:
                                                status = "In Progress";
                                                break;
                                            case 3:
                                                status = "Completed";
                                                break;
                                            default:
                                                System.out.println(
                                                        "Invalid status choice!"
                                                );
                                                continue;
                                        }

                                        roadmapProgressDAO.updateStepStatus(
                                                loggedIn.getStudentId(),
                                                roleName,
                                                stepNumber,
                                                status
                                        );

                                    } else if (roadmapChoice == 3) {

                                        String roleName = chooseRole(sc);

                                        if (roleName != null) {
                                            roadmapProgressDAO.viewRoadmapProgress(
                                                    loggedIn.getStudentId(),
                                                    roleName
                                            );
                                        }

                                    } else if (roadmapChoice == 4) {

                                        String roleName = chooseRole(sc);

                                        if (roleName != null) {
                                            roadmapDashboardDAO.viewRoadmapDashboard(
                                                    loggedIn.getStudentId(),
                                                    roleName
                                            );
                                        }

                                    } else if (roadmapChoice == 5) {

                                        break;

                                    } else {

                                        System.out.println("Invalid choice!");
                                    }
                                }

                            }

                            // OPTION 8: LOGOUT
                            else if (studentChoice == 8) {

                                System.out.println(
                                        "Logged out successfully!"
                                );

                                break;

                            }

                            // OPTION 9: STUDENT PROFILE
                            else if (studentChoice == 9) {

                                profileDAO.viewStudentProfile(
                                        loggedIn.getStudentId()
                                );

                            }

                            // OPTION 10: CAREER PROGRESS REPORT
                            else if (studentChoice == 10) {

                                reportDAO.viewCareerProgressReport(
                                        loggedIn.getStudentId()
                                );

                            }

                            else {

                                System.out.println("Invalid choice!");
                            }
                        }

                    } else {

                        System.out.println(
                                "Invalid email or password!"
                        );
                    }

                    break;

                // EXIT
                case 3:

                    System.out.println(
                            "Thank you for using Career Guidance System!"
                    );

                    sc.close();
                    return;

                default:

                    System.out.println("Invalid choice!");
            }
        }
    }
}
