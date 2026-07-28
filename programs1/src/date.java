import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class date {     //How to print date in specific format in java

    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();

        // Define your format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        // Format the date
        String formattedDate = now.format(formatter);

        System.out.println("Formatted Date: " + formattedDate);
    }
    
}