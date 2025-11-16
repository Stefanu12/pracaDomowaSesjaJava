import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    private static LocalDateTime start = null;
    private static final String FILE = "sesje.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int wybor = 0;

        while (wybor != 4) {
            System.out.println("\n1. Rozpocznij sesję");
            System.out.println("2. Zakończ sesję");
            System.out.println("3. Pokaż historię");
            System.out.println("4. Wyjdź");
            System.out.print("Wybierz: ");

            wybor = Integer.parseInt(scanner.nextLine());

            if (wybor == 1) startSession();
            else if (wybor == 2) endSession();
            else if (wybor == 3) showHistory();
        }
    }

    private static void startSession() {
        if (start != null) throw new IllegalStateException("Sesja już trwa!");
        start = LocalDateTime.now();
        System.out.println("Sesja rozpoczęta.");
    }

    private static void endSession() {
        if (start == null) throw new IllegalStateException("Nie rozpoczęto sesji!");

        LocalDateTime end = LocalDateTime.now();
        long minutes = Duration.between(start, end).toMinutes();

        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String tekst = "[" + end.format(f) + "] Sesja trwała: " + minutes + " minut";

        FileWriter fw = null;
        try {
            fw = new FileWriter(FILE, true);
            fw.write(tekst + System.lineSeparator());
            System.out.println("Zapisano sesję.");
        } catch (IOException e) {
            System.out.println("Błąd zapisu do pliku.");
        } finally {
            System.out.println("Operacja zakończona.");
            try { if (fw != null) fw.close(); } catch (IOException ignored) {}
        }

        start = null;
    }

    private static void showHistory() {
        File plik = new File(FILE);

        if (!plik.exists()) {
            try {
                plik.createNewFile();
                System.out.println("Brak zapisanych sesji.");
            } catch (IOException e) {
                System.out.println("Błąd tworzenia pliku.");
            } finally {
                System.out.println("Operacja zakończona.");
            }
            return;
        }

        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(FILE));
            String linia;
            boolean puste = true;

            while ((linia = br.readLine()) != null) {
                System.out.println(linia);
                puste = false;
            }

            if (puste) System.out.println("Brak zapisanych sesji.");

        } catch (IOException e) {
            System.out.println("Błąd odczytu.");
        } finally {
            System.out.println("Operacja zakończona.");
            try { if (br != null) br.close(); } catch (IOException ignored) {}
        }
    }
}
