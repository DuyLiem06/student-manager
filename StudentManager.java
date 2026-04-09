import java.util.*;

public class StudentManager {
    private ArrayList<Student> list = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void addStudent() {
        System.out.print("Nhap ID: ");
        String id = sc.nextLine();

        System.out.print("Nhap ten: ");
        String name = sc.nextLine();

        System.out.print("Nhap diem: ");
        double marks = sc.nextDouble();
        sc.nextLine();

        list.add(new Student(id, name, marks));
        System.out.println("Them thanh cong!");
    }


    public void displayStudents() {
        for (Student s : list) {
            s.display();
        }
    }


    public void searchStudent() {
        System.out.print("Nhap ID can tim: ");
        String id = sc.nextLine();

        for (Student s : list) {
            if (s.getId().equals(id)) {
                s.display();
                return;
            }
        }
        System.out.println("Khong tim thay!");
    }


    public void deleteStudent() {
        System.out.print("Nhap ID can xoa: ");
        String id = sc.nextLine();

        list.removeIf(s -> s.getId().equals(id));
        System.out.println("Da xoa!");
    }

    public void editStudent() {
        System.out.print("Nhap ID can sua: ");
        String id = sc.nextLine();

        for (Student s : list) {
            if (s.getId().equals(id)) {
                System.out.print("Ten moi: ");
                s.setName(sc.nextLine());

                System.out.print("Diem moi: ");
                s.setMarks(sc.nextDouble());
                sc.nextLine();

                System.out.println("Cap nhat thanh cong!");
                return;
            }
        }
        System.out.println("Khong tim thay!");
    }


    public void sortStudents() {
        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - i - 1; j++) {
                if (list.get(j).getMarks() > list.get(j + 1).getMarks()) {
                    Collections.swap(list, j, j + 1);
                }
            }
        }
        System.out.println("Da sap xep!");
    }


    public void menu() {
        while (true) {
            System.out.println("\n1. Them");
            System.out.println("2. Hien thi");
            System.out.println("3. Tim kiem");
            System.out.println("4. Xoa");
            System.out.println("5. Sua");
            System.out.println("6. Sap xep");
            System.out.println("0. Thoat");

            System.out.print("Chon: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: displayStudents(); break;
                case 3: searchStudent(); break;
                case 4: deleteStudent(); break;
                case 5: editStudent(); break;
                case 6: sortStudents(); break;
                case 0: return;
                default: System.out.println("Sai lua chon!");
            }
        }
    }
}