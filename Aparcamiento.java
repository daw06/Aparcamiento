/**
 * 
 * @author daw106
 * @version 1.0
 */
public class Aparcamiento {
	/**
	 * Este metodo gestiona un aparcamiento
	 * @param tipoVehiculo solo recoge dos valores validos que son moto y coche
	 * @param horas recoge las horas que siempre tienen que ser mayores que 0
	 * @param plazasDisponibles recoge las olazas disponibles que tienen que ser mayor o igual que 0
	 * @return devuuelve un string si es valido y si no lo es devuelve otro segun el error que tenga
	 */

    public static String gestionarAcceso(String tipoVehiculo, int horas, int plazasDisponibles) {
        if (!tipoVehiculo.equals("coche") && !tipoVehiculo.equals("moto")) {
            return "Tipo de vehículo no permitido";
        }

        if (plazasDisponibles < 0) {
            return "Error en el número de plazas disponibles";
        }

        if (horas <= 0) {
            return "Número de horas no válido";
        }

        int precio;

        if (tipoVehiculo.equals("coche")) {
            precio = horas * 2;
        } else { // moto
            precio = horas * 1;
        }

        return "Acceso permitido. Precio total: " + precio + "€";
    }

}