//Dilan Correa
class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(String mensaje) { 
        super(mensaje); 
    }
}

class CuentaBancaria {
    private double saldo;   

    public CuentaBancaria(String titular, double saldo) {
        this.saldo = saldo;
    }

    public void retirar(double cantidad) throws SaldoInsuficienteException {
        // Validación de monto negativo 
        if (cantidad < 0) {
            throw new IllegalArgumentException("Monto negativo");
        }
        
        // Validación de saldo insuficiente 
        if (cantidad > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }
        
        saldo -= cantidad;
    }

    public double getSaldo() { 
        return saldo; // 
    }
}


class SistemaDeGestionBancaria {
    public static void main(String[] args) {
        try {
            CuentaBancaria miCuenta = new CuentaBancaria("Usuario", 1000.0);
            System.out.println("Saldo inicial: " + miCuenta.getSaldo());
            
            miCuenta.retirar(500.0);
            System.out.println("Saldo tras retiro: " + miCuenta.getSaldo());
            
            miCuenta.retirar(2000.0); 
            
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error de argumento: " + e.getMessage());
        }
    }
}