import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LockerRoom room = null;

        while (room == null && scanner.hasNextLine()) {
            try {
                int n = Integer.parseInt(scanner.nextLine().trim());
                if (!scanner.hasNextLine()) {
                    break;
                }
                String[] sizes = scanner.nextLine().trim().split("\\s+");
                if (sizes.length != n) {
                    System.out.println("Error: expected " + n + " sizes");
                    continue;
                }

                LockerRoom newRoom = new LockerRoom(n);
                for (int i = 0; i < n; i++) {
                    newRoom.addLocker(Integer.parseInt(sizes[i]));
                }
                room = newRoom;
            } catch (NumberFormatException e) {
                System.out.println("Error: enter whole numbers");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        if (room == null) {
            return;
        }
        System.out.print(room.getStatus());

        while (scanner.hasNextLine()) {
            String[] words = scanner.nextLine().trim().split("\\s+");

            try {
                if (words[0].equals("put") && words.length == 3) {
                    Student student = new Student(words[1], Integer.parseInt(words[2]));
                    Locker l = room.put(student);
                    System.out.println(words[1] + " -> locker " + l.getNumber() + " (" + l.getSize() + " l)");
                } else if (words[0].equals("take") && words.length == 2) {
                    Locker l = room.take(words[1]);
                    System.out.println(words[1] + " took the bag from locker " + l.getNumber());
                } else if (words[0].equals("where") && words.length == 2) {
                    Locker l = room.find(words[1]);
                    System.out.println(words[1] + ": locker " + l.getNumber());
                } else if (words[0].equals("status") && words.length == 1) {
                    System.out.print(room.getStatus());
                } else if (words[0].equals("report") && words.length == 1) {
                    System.out.print(room.getReport());
                } else if (words[0].equals("exit") && words.length == 1) {
                    break;
                } else {
                    System.out.println("Error: unknown command");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: a bag size must be a whole number");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}