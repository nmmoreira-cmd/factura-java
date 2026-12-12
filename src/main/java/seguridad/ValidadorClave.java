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
        if (!tieneMayuscula(clave)) {
            return false;
        }
        if (!tieneNumero(clave)) {
            return false;
        }
        return !contieneCedula(clave, cedula);
    }

    private boolean tieneMayuscula(String clave) {
        return clave.chars().anyMatch(Character::isUpperCase);
    }

    private boolean tieneNumero(String clave) {
        return clave.chars().anyMatch(Character::isDigit);
    }

    private boolean contieneCedula(String clave, String cedula) {
        return clave.contains(cedula);
    }
}
