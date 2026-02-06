//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Evidencia1Marcos {

    public static void main(String[] args) {

        Doctor d1 = new Doctor(
                "D1",
                "Dr. Jesus Cruz",
                "Cardiologia"
        );

        Paciente p1 = new Paciente(
                "P1",
                "Marcos Cervantes"
        );

        Cita cita1 = new Cita(
                "C1",
                "2026-02-01 10:00",
                "Consulta General",
                d1.getId(),
                p1.getId()
        );

        System.out.println(d1);
        System.out.println(p1);
        System.out.println(cita1);
    }
}




