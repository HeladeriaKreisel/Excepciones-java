//Dilan Correa
class EmailInvalidoException extends Exception {
    public EmailInvalidoException(String mensaje) { super(mensaje); }
}

class PasswordDebilException extends Exception {
    public PasswordDebilException(String mensaje) { super(mensaje); }
}

class Usuario {
    public void validarDatos(String email, String password) throws EmailInvalidoException, PasswordDebilException {
        // El email debe contener un "@" y un "." 
        if (!email.contains("@") || !email.contains(".")) throw new EmailInvalidoException("Email inválido");
        // Al menos 8 caracteres y un número 
        if (password.length() < 8 || !password.matches(".*\\d.*")) throw new PasswordDebilException("Password débil");
    }
}

class Actividad2 {
    public static void main(String[] args) {
        Usuario user = new Usuario();
        try {
            user.validarDatos("test@mailcom", "123");
        } catch (EmailInvalidoException e) { 
            System.out.println("Fallo en email: " + e.getMessage());
        } catch (PasswordDebilException e) { 
            System.out.println("Fallo en password: " + e.getMessage());
        }
    }
}