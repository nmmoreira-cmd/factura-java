package seguridad;

public class ValidadorClave {

    private static final int LONGITUD_MINIMA = 12;

    public boolean esValida(String clave, String cedula) {
        if (clave == null) {
            return false;
        }
        if (clave.length() < LONGITUD_MINIMA) {
            return false;
        }
        if (!clave.chars().anyMatch(Character::isUpperCase)) {
            return false;
        }
        if (!clave.chars().anyMatch(Character::isDigit)) {
            return false;
        }
        return !clave.contains(cedula);
    }
}
