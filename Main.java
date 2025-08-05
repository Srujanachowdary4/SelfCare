
import java.io.*;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String userName = null;
        System.out.println("🔐 Welcome to the Self Care App!");
        System.out.println("1. Register 📝");
        System.out.println("2. Login 🔑");
        System.out.print("Choose an option: ");
        int authOption = sc.nextInt();
        sc.nextLine();

        boolean authenticated = false;
        while (!authenticated) {
            if (authOption == 1) {
                System.out.print("Enter a new username (Title Case): ");
                userName = sc.nextLine().trim();
                System.out.print("Set your password: ");
                String password = sc.nextLine();
                registerUser(userName, password);
                System.out.println("✅ Registered successfully! Please login now.");
                authOption = 2;
            } else if (authOption == 2) {
                System.out.print("Enter your username: ");
                userName = sc.nextLine().trim();
                System.out.print("Enter your password: ");
                String password = sc.nextLine();
                if (loginUser(userName, password)) {
                    System.out.println("✅ Login successful. Welcome " + userName + "!");
                    authenticated = true;
                } else {
                    System.out.println("❌ Incorrect username or password. Try again.");
                }
            } else {
                System.out.print("Invalid choice. Please choose 1 to Register or 2 to Login: ");
                authOption = sc.nextInt();
                sc.nextLine();
            }
        }

        String repeat;
        do {
            System.out.println("1. Skin Care 🧴");
            System.out.println("2. Hair Care 👩‍🦰");
            System.out.println("3. Body Care 🛁");
            System.out.println("4. Gut Care 🥣");
            System.out.println("5. View My Logs 📄");
            System.out.println("6. Clear My Logs 🧹");
            System.out.println("7. Exit 👋");


            System.out.print("\nChoose an option: ");
            int option = sc.nextInt();
            sc.nextLine();

            if (option == 5) {
                viewAllLogs(userName);
                System.out.print("\nDo you want to continue with a self-care section? 🤔 (yes/no): ");
                repeat = sc.nextLine().trim().toLowerCase();
                continue;
            }

            SelfCareArea area = null;
            switch (option) {
                case 1 : area = new SkinCare(userName);break;
                case 2 : area = new HairCare(userName);break;
                case 3 : area = new BodyCare(userName);break;
                case 4 : area = new GutCare(userName);break;
                case 6 : {
                    System.out.print("🗑 Do you want to delete your logs? (yes/no): ");
                    String confirm = sc.nextLine().trim().toLowerCase();
                    if (confirm.equals("yes")) {
                        clearUserLogs(userName);
                    }
                }
                case 7 : {
                    System.out.println("Thank you for using the Self Care App, See you soon! 👋");
                    break;
                }
                default : System.out.println("❌ Invalid choice. Please try again.");
            }

            if (area != null) {
                String issue = area.chooseSubCategory();
                area.suggestHomeRemedies();
                area.suggestMedicalRemedies();
                area.suggestFoods();
                saveUserSelection(userName, area.getClass().getSimpleName(), issue);
                System.out.print("\n📂 Do you want to view your previous logs for this section? (yes/no): ");
                String logChoice = sc.nextLine().trim().toLowerCase();
                if (logChoice.equals("yes")) {
                    viewAllLogs(userName);
                }
            }

            System.out.print("\nDo you want to try another self-care section? 🤔 (yes/no): ");
            repeat = sc.nextLine().trim().toLowerCase();
        } while (repeat.equals("yes"));

        System.out.println("Goodbye!We'll Be Waiting For You Take care 👋👋");
    }

    public static void saveUserSelection(String userName, String category, String issue) {
        try (FileWriter fw = new FileWriter("users_log.csv", true)) {
            fw.write(userName + "," + category + "," + issue + "\n");
        } catch (IOException e) {
            System.out.println("⚠ Error saving user selection: " + e.getMessage());
        }
    }

    public static void viewAllLogs(String userName) {
        String[] sections = {"SkinCare", "HairCare", "BodyCare", "GutCare"};
        boolean foundAny = false;

        for (String section : sections) {
            File file = new File(section + "_log.txt");
            if (!file.exists()) continue;

            try (Scanner reader = new Scanner(file)) {
                boolean found = false;
                while (reader.hasNextLine()) {
                    String line = reader.nextLine();
                    if (line.startsWith(userName + ":")) {
                        if (!found) {
                            System.out.println("\n📂 Logs from " + section + ":");
                            found = true;
                            foundAny = true;
                        }
                        System.out.println("➤ " + line);
                    }
                }
            } catch (IOException e) {
                System.out.println("⚠ Could not read logs from " + section + ": " + e.getMessage());
            }
        }

        if (!foundAny) {
            System.out.println("\n🚫 No logs found for user: " + userName);
        }
    }

    public static void clearUserLogs(String userName) {
        String[] sections = {"SkinCare", "HairCare", "BodyCare", "GutCare"};
        boolean logsDeleted = false;

        for (String section : sections) {
            File file = new File(section + "_log.txt");
            if (!file.exists()) continue;

            File tempFile = new File("temp_" + section + "_log.txt");

            try (
                    BufferedReader reader = new BufferedReader(new FileReader(file));
                    BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))
            ) {
                String line;
                boolean userFoundInFile = false;
                while ((line = reader.readLine()) != null) {
                    if (!line.startsWith(userName + ":")) {
                        writer.write(line);
                        writer.newLine();
                    } else {
                        userFoundInFile = true;
                    }
                }

                if (userFoundInFile) {
                    logsDeleted = true;
                }

            } catch (IOException e) {
                System.out.println("❌ Error processing logs: " + e.getMessage());
            }

            if (!file.delete() || !tempFile.renameTo(file)) {
                System.out.println("⚠ Failed to update logs for " + section);
            }
        }

        if (logsDeleted) {
            System.out.println("✅ Your logs have been deleted successfully!");
        } else {
            System.out.println("ℹ No logs found for this user.");
        }
    }
    public static void registerUser(String username, String password) {
        try (FileWriter fw = new FileWriter("users_db.txt", true)) {
            fw.write(username + ":" + password + "\n");
        } catch (IOException e) {
            System.out.println("⚠ Error registering user: " + e.getMessage());
        }
    }

    public static boolean loginUser(String username, String password) {
        try (BufferedReader br = new BufferedReader(new FileReader("users_db.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    String storedUser = parts[0].trim();
                    String storedPass = parts[1].trim();
                    if (storedUser.equals(username) && storedPass.equals(password)) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("⚠ Error reading user database: " + e.getMessage());
        }
        return false;
    }

}