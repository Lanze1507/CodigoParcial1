// Clase principal
public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario(1, "usuario@correo.com", "Juanito Perez", "20 calle 8ta avenida", "123456789", "Administrador");
        System.out.println("usuario:");
        System.out.println("nombre: " + usuario.getNombre());
        System.out.println("correo: " + usuario.getCorreo());
        System.out.println();




                Diagnostico diagnostico = new Diagnostico("0909",
                "fractura de brazo",
                "diagnostico de imagen",
                "16/08/2025");
        System.out.println("diagnostico:");
        System.out.println("Codigo: " + diagnostico.getCodigo());
        System.out.println("Nombre del diagnostico: " + diagnostico.getNombreDiagnostico());
        System.out.println("tipo: " + diagnostico.getTipoDiagnostico());
        System.out.println("fecha: " + diagnostico.getFechaDiagnostico());
        System.out.println();




        Paciente paciente = new Paciente("1234567890123",
                "Maria lopez",
                "avenida 456",
                "312312434",
                "maria@correo.com");

        System.out.println("Paciente:");
        System.out.println("Nombre: " + paciente.getNombre());
        System.out.println("Correo: " + paciente.getCorreo());
        System.out.println("Telefono: " + paciente.getTelefono());



        Enfermedad enfermedad = new Enfermedad("67",
                "dengue",
                "fiebre");
        System.out.println("Enfermedad:");
        System.out.println("Codigo: " + enfermedad.getCodigo());
        System.out.println("Descripcion: " + enfermedad.getDescripcion());
        System.out.println("Sintomas: " + enfermedad.getSintomas());
    }
}