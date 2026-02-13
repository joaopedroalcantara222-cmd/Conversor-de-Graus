public class Conversor {
        public static void main(String[] args) {

            double temperaturaG = 13.4;
            double conversao = (temperaturaG * 1.8) + 32;

            String mensagem = String.format("""
            Temperatura em Graus Celcius: %f
            Temperatura em Fahrenheit: %f
            """, temperaturaG, conversao);

            System.out.println(mensagem);

            int ValorInteiroFahrenheit = (int) conversao;
            System.out.println("Valor inteiro em Fahrenheit: " + ValorInteiroFahrenheit);

        }
    }

