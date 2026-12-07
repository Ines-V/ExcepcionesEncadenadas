public class ConfiguracionExcepcion extends Exception {
    public ConfiguracionExcepcion(String message) {
        super(message);
    }
    public ConfiguracionExcepcion(String mensaje, Throwable causa){
        super(mensaje, causa);
    }
}
