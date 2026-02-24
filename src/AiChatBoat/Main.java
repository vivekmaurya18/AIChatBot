package AiChatBoat;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            while (true) {

                System.out.println("\n1. Login");
                System.out.println("2. Register");
                System.out.println("3. Exit");

                System.out.print("Choose option: ");
                int choice = Integer.parseInt(sc.nextLine());

                if (choice == 1) {

                    User user = UserService.login(sc);

                    if (user != null) {

                        if (user.getRole().equals("admin")) {

                            System.out.println("1. Add Response");
                            System.out.println("2. Chat");

                            int adminChoice = Integer.parseInt(sc.nextLine());

                            if (adminChoice == 1) {
                                AdminService.addResponse(sc);
                            } else {
                                ChatService.startChat(user, sc);
                            }

                        } else {
                            ChatService.startChat(user, sc);
                        }
                    }

                } else if (choice == 2) {
                    UserService.register(sc);

                } else {
                    break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}