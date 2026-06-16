
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;


public class main {
    public static void main(String[] args) {

        DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate datahoje = LocalDate.now();
        
        System.out .print("Data: ");
        System.out.println(datahoje);

        
        LocalDateTime datahorahoje = LocalDateTime.now();

        System.out.print("Data hora: ");
        System.out.println(datahorahoje);

        System.out.println("-----------------");

        System.out.println("Horario de londres"); // É como se fosse horario padrão 
        Instant d03 = Instant.now();
        System.out.println(d03);

        System.out.println("----------------");
        System.out.print("Horario de agora: ");

        LocalTime hora = LocalTime.now();
        System.out.println(hora);

        System.out.println("-----------");

        LocalDate d04 = LocalDate.parse("2026-05-30");
        System.out.println(d04);

        LocalDateTime d05 = LocalDateTime.parse("2026-05-30T14:54:25");
        System.out.println("d05 = " + d05);

        Instant d06 = Instant.parse("2026-05-30T14:54:25Z");
        System.out.println("d06 = " + d06);

        Instant d07 = Instant.parse("2026-05-30T14:54:25-03:00");
        System.out.println("d07 = " + d07);

        LocalDate d08 = LocalDate.parse("30/05/2026", fmt1);
        System.out.println("d08 = "  + d08);
    }
}