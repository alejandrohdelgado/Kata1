package ulpgc.software.kata1;

import java.time.LocalDate;

public class main {
    public static void main(String[] args) {
        Person alejandro = new Person("Alejandro", LocalDate.of(2004, 02, 16));
        System.out.println(alejandro);
    }
}
