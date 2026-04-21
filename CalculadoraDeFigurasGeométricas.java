//Dilan Correa
class DimensionInvalidaException extends Exception {
    public DimensionInvalidaException(String msg) { super(msg); }
}

abstract class Figura {
    abstract double calcularArea();
}

class Circulo extends Figura {
    private double radio;
    public Circulo(double radio) throws DimensionInvalidaException {
        if (radio <= 0) throw new DimensionInvalidaException("Radio debe ser mayor a 0"); 
        this.radio = radio;
    }
    @Override
    double calcularArea() { return Math.PI * Math.pow(radio, 2); }
}

class Actividad4 {
    public static void main(String[] args) {
        try {
            Figura f = new Circulo(-5);
            System.out.println("Área: " + f.calcularArea());
        } catch (DimensionInvalidaException e) {
            System.out.println("Error al crear figura: " + e.getMessage()); 
        }
    }
}