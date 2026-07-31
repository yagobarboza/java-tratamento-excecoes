package pjAula11;

public class Calculadora {
	public static void main(String[] args) {
		int divisor = 10;
		String dividendo = "A";
		
		try {
			System.out.println(divisor/Integer.parseInt(dividendo));
		}catch(ArithmeticException e) {
			System.out.println("Erro ao realizar divisão por zero. Verifique!");
		}catch(NumberFormatException e) {
			System.out.println("O valor informado do dividendo não é um número.");
		}
	}
}
