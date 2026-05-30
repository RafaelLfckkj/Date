
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;


public class main {
    public static void main(String[] args) {
        LocalDate datahoje = LocalDate.now();
        
        System.out.print("Data: ");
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

        LocalDateTime d06 = LocalDateTime.parse("2026-05-30T14:54:25Z");
        System.out.println("d06 = " + d06);
    }
}