public class ConversaoDeTipos {
    public static void main(String[] args) {

        int numero = 10;
        double d = numero;

        //int  int2 = (int) d2;
        double d2 = 10.5;
        int int2 = (int) d2;

        Integer numeroInteger = 10;
        String numeroString = numeroInteger.toString();

        String numeroString2 = "1234";
        Integer numeroInteger2 = Integer.parseInt(numeroString2);

        Double numeroDouble = 10.0;
        String numeroDoubleString = numeroDouble.toString();

        Long numeroLong = 10L;
         String numeroStringLong = numeroLong.toString();

        System.out.println(d);
        System.out.println(int2);
        System.out.println(numeroInteger + " | " + numeroString);
        System.out.println(numeroInteger2 + " | " + numeroString2);
        System.out.println(numeroDoubleString + " | " + numeroDouble);
        System.out.println(numeroLong + " | " + numeroStringLong);


    }
}
