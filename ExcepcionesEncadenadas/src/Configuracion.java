public class Configuracion {
    public static int leerPuerto(String texto) throws ConfiguracionExcepcion{
        int puerto;

        try{
            puerto=Integer.parseInt(texto);
        }catch (NumberFormatException e){
            throw new ConfiguracionExcepcion("Error: " +texto, e);
        }
        if(puerto<1 || puerto>65535){
            throw new ConfiguracionExcepcion("Rango entre 1 y 65535");
        }
        return puerto;
    }
}
