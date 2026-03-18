/**
 * 
 * @author daw106
 * @version 1.0
 */
public class Tarjeta {
	int tarjeta[][];
	String nombre;
	String color;
	
	/**
	 * muestra infromacion sobre una tarjeta
	 * @param cTipo gruada el tipo de tarjeta en una variable de caracter
	 * @param iFil guarda el numero en forma de entero
	 * @param iCols guarda en forma de entero
	 * @param sNombre recoje el nombre en forma de string
	 * @return devuelve un String que contiene el color al nombre y el numero de posiciones
	 */

	public String Fidelizacion(char cTipo, int iFil, int iCols, String sNombre) {
		tarjeta = new int[iFil][iCols];
		color = "";
		nombre = sNombre;
		if (cTipo == 'B') {
			color = "bronce";
		} else if (cTipo == 'P') {
			color = "plata";
		} else if (cTipo == 'O') {
			color = "oro";
		} else {
			color = "blanco";
		}
		int iNumPos = 0;
		for (int i = 0; i < iFil; i++) {
			for (int j = 0; j < iCols; j++) {
				iNumPos++;
				tarjeta[i][j] = iNumPos;
			}
		}
		return "La tarjeta de color " + color + " de " + sNombre + " tiene " + iNumPos + " posiciones";
	}
}
