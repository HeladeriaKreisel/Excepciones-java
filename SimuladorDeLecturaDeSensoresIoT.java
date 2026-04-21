//Dilan Correa
class ErrorLecturaException extends Exception {
    public ErrorLecturaException(String msg) { super(msg); }
}

class Sensor {
    public void leerDato() throws ErrorLecturaException {
        try {
            if (Math.random() < 0.20) throw new ErrorLecturaException("Fallo de conexión"); 
            System.out.println("Dato del sensor: " + Math.random());
        } finally {
            System.out.println("Cerrando conexión con sensor"); 
        }
    }
}

class Actividad5 {
    public static void main(String[] args) {
        Sensor s = new Sensor();
        try {
            s.leerDato();
        } catch (ErrorLecturaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}