
public class Main {
    public static void main(String[] args) {
        Clinica clinica = new Clinica();

        Adulto a1 = new Adulto("Carlos López", 35, "10034567", "Masculino", "Ingeniero", true);
        AdultoMayor am1 = new AdultoMayor("Marta Pérez", 70, "33445566", "Femenino", "Hipertensión", true);
        Niño n1 = new Niño("Juanito Torres", 10, "55667788", "Masculino", "Laura Torres", "Colegio Central");
        Bebe b1 = new Bebe("Sofía Gómez", 1, "99887766", "Femenino", 8.5, 70.0, "María Gómez");

        clinica.agregarPaciente(a1);
        clinica.agregarPaciente(am1);
        clinica.agregarPaciente(n1);
        clinica.agregarPaciente(b1);

        clinica.mostrarPacientes();
    }
}
