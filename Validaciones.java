import java.util.Scanner;

public class Validaciones {

    public int ValidarEntero(Scanner sc) {

        if (!sc.hasNextInt()) {
            System.out.println("Por favor digite un numero");
            sc.nextLine();
            return ValidarEntero(sc);
        }

        int numero = sc.nextInt();
        sc.nextLine();
        return numero;
    }

    public Double ValidarDecimal(Scanner sc) {

        if (!sc.hasNextDouble()) {
            System.out.println("Por favor digite un numero");
            sc.nextLine();
            return ValidarDecimal(sc);
        }

        Double numero = sc.nextDouble();
        sc.nextLine();
        return numero;
    }

    public int ValidarRango(int n1, int n2, int numero, Scanner sc) {

        Validaciones m = new Validaciones();

        if (numero < n1 || numero > n2) {
            System.out.println("Por favor ingrese un rango de :" + n1 + " hasta " + n2);
            numero = m.ValidarEntero(sc);
            return ValidarRango(n1, n2, numero, sc);
        }

        return numero;
    }

    public boolean ValidarTexto(String texto) {

        return texto.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+");
    }

    public String PedirTexto(Scanner sc) {

        String texto = sc.nextLine();

        if (!ValidarTexto(texto)) {
            System.out.println("No se permiten numeros ni caracteres especiales");
            return PedirTexto(sc);
        }

        return texto;
    }

    public int ValidarCedula(Scanner sc) {

        int cedulaE = ValidarEntero(sc);
        String cedulaAux = cedulaE + "";
        cedulaAux = cedulaAux.trim();

        if (cedulaAux.length() < 7 || cedulaAux.length() > 11) {
            System.out.println("error ingrese de 7 a 11 digitos");
            return ValidarCedula(sc);
        }

        return cedulaE;
    }

    public String ValidarTelefono(Scanner sc) {

        String telefono = sc.nextLine();

        if (!telefono.matches("[0-9]+")) {
            System.out.println("Por favor digite solo numeros");
            return ValidarTelefono(sc);
        }

        return telefono;
    }

    public String ValidarSerial(Scanner sc) {

        String serial = sc.nextLine();

        if (serial.equals("")) {
            System.out.println("El serial no puede estar vacio");
            return ValidarSerial(sc);
        }

        return serial;
    }
}