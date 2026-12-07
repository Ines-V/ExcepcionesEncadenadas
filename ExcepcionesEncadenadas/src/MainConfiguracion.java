public class MainConfiguracion {
    public static void main(String[] args) {
        String[] pruebas={"8080","abc","70000"};

        for(String texto:pruebas) {
            try{
                int puerto=Configuracion.leerPuerto(texto);
                System.out.println("Texto: "+texto+". Puerto: "+puerto);
            }catch (ConfiguracionExcepcion e){
                System.out.println("Error: "+e.getClass());
                Throwable causa=e.getCause();
                if (causa != null) {
                    System.out.println("   Causa: " + causa + " (Tipo: " + causa.getClass().getSimpleName() + ")");
                } else {
                    System.out.println("   Causa: Sin causa");
                }
            }
        }

        /*
        ¿Qué es una excepción encadenada?
        Es una excepción junto a otra excepción.


        ¿Para qué sirve getCause()?
        Devuelve el Throwable de la excepción.


        ¿Qué información perderíamos si lanzásemos una nueva excepción sin conservar la causa?
        El motivo de la excepcion.


        ¿Por qué ConfiguracionException es comprobada?
        Porque al heredar de Exception.
         */
    }
}
