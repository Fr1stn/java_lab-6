import java.util.Scanner;

class Main {
    void main() {
        Reader[] arr = new Reader[5];
        Scanner in = new Scanner(System.in);
        Scanner on = new Scanner(System.in);
        for (int i = 0; i < 5; i++) {
            System.out.println("Введите ФИО:");
            String fio = in.nextLine();
            System.out.println("Введите номер билета:");
            int ticket = on.nextInt();
            System.out.println("Введите факультет:");
            String fac = in.nextLine();
            System.out.println("Введите дату рождения:");
            int birthdate = on.nextInt();
            System.out.println("Введите номер читателя:");
            String num = in.nextLine();

            arr[i] = new Reader(fio, ticket, fac, birthdate, num);

            System.out.println("Введите кол-во взятых книг:");
            int n = on.nextInt();

            String[] books = new String[n];

            for (int k = 0; k <= n - 1; k++) {
                System.out.println("Введите, какую книгу взяли:");
                books[k] = in.nextLine();
            }

            arr[i].takeBook(n);
            arr[i].takeBook(n, books);
            arr[i].returnBook(n);
            arr[i].returnBook(n, books);
            System.out.println();
        }
    }
}

class Reader {
    String fio;
    int ticket;
    String fac;
    int birthdate;
    String num;

    Reader(String fio, int ticket, String fac, int birthdate, String num) {
        this.fio = fio;
        this.ticket = ticket;
        this.fac = fac;
        this.birthdate = birthdate;
        this.num = num;
    }

    void takeBook(int n) {
        System.out.println(fio + " взял " + n + " книги.");
    }

    void takeBook(int n, String... books) {
        System.out.print(fio + " взял книги: ");
        for (int i = 0; i < n; i++) {
            System.out.print(books[i]);
            if (i < n - 1) {
                System.out.print(", ");
            }
        }
    }

    void returnBook(int n) {
        System.out.println(fio + " вернул " + n + " книги.");
    }

    void returnBook(int n, String... books) {
        System.out.print(fio + " вернул книги: ");
        for (int i = 0; i < n; i++) {
            System.out.print(books[i]);
            if (i < n - 1) {
                System.out.print(", ");
            }
        }
    }
}
