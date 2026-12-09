public class MainConfiguracion {

    private static void probarPuerto(String texto) {
        System.out.println("Probando con texto: \"" + texto + "\"");
        try {
            int puerto = Configuracion.leerPuerto(texto);
            System.out.println("  -> Puerto válido devuelto: " + puerto);
        } catch (ConfiguracionException e) {
            System.out.println("  -> Mensaje (getMessage()): " + e.getMessage());
            Throwable causa = e.getCause();
            if (causa != null) {
                System.out.println("  -> Causa (getCause()): " + causa);
                System.out.println("  -> Tipo de causa: " + causa.getClass().getName());
            } else {
                System.out.println("  -> Causa (getCause()): null (sin causa)");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {

        probarPuerto("8080");

        probarPuerto("abc");

        probarPuerto("70000");
    }
}