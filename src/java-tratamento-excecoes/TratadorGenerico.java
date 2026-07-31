package pjAula11;

public class TratadorGenerico {
	public static void main(String[] args) {
		int valor = 100;
		try {
			if(valor < 100) {
				throw new Exception("Erro por não atender a expecificação");
			}
		}catch(Exception e) {
			System.out.println("Tratamento recebidi: " + e.getMessage());
		}
	}
}
