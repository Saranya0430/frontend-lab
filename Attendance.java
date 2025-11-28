import java.io.*;

public class Attendance {
    public static void main(String[] args) {

        String data = "";
        try (BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\saran\\Documents\\attendance.txt"))) {
            data = br.readLine();
        } catch (Exception e) {
            e.printStackTrace();
        }

        data = data.replace(" ", "");
        int present = 0, absent = 0;
        int lPresent = 0, lAbsent = 0;
        int cPresent = 0, cAbsent = 0;

        for (char c : data.toCharArray()) {
            if (c == 'P') {
                present++;
                cPresent++;
                cAbsent = 0;
            } else {
                absent++;
                cAbsent++;
                cPresent = 0;
            }
            if (cPresent > lPresent) lPresent = cPresent;
            if (cAbsent > lAbsent) lAbsent = cAbsent;
        }

        System.out.println("Total: " + data.length());
        System.out.println("Present: " + present);
        System.out.println("Absent: " + absent);
        System.out.println("Longest P streak: " + lPresent);
        System.out.println("Longest A streak: " + lAbsent);
    }
}
