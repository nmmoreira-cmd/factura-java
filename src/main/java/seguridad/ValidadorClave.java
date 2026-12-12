package seguridad;

public class ValidadorClave {

    public boolean esValida(String clave, String cedula) {
        if (clave.length() < 12) {
            return false;
        }
        if (!clave.chars().anyMatch(Character::isUpperCase)) {
            return false;
        }
        return clave.chars().anyMatch(Character::isDigit);
    }
}
