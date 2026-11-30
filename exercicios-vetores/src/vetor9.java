import java.util.Locale;
import java.util.Scanner;

public class vetor9 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int N = sc.nextInt();
		
		String[] comidas = new String[N];
		double[] precosDeCompra = new double[N];
		double[] precosDeVenda = new double[N];
		
		for (int i=0; i<N; i++) {
			comidas[i] = sc.next();
			precosDeCompra[i] = sc.nextDouble();
			precosDeVenda[i] = sc.nextDouble();
		}
		
		int quantidadeLucroMenorQue10 = 0;
		int quantidadeLucroEntre10e20 = 0;
		int quantidadeLucroMaiorQue20 = 0;
		
		
		
		for (int i=0; i<N; i++) {
			double valorLucro = precosDeVenda[i] - precosDeCompra[i];
			double porcentagemLucro = valorLucro * 100 / precosDeCompra[i];
				
			if(porcentagemLucro < 10.0) {
					quantidadeLucroMenorQue10++;
					System.out.println("Lucro abaixo de 10%: " + quantidadeLucroMenorQue10);
				} 
				
			if (porcentagemLucro >= 10.0 && porcentagemLucro <= 20.0) {
					quantidadeLucroEntre10e20++;
					System.out.println("Lucro entre 10% e 20%: " + quantidadeLucroEntre10e20);
				} 
				
			if (porcentagemLucro > 20.0) {
					quantidadeLucroMaiorQue20++;
					System.out.println("Lucro acima de 20%: " + quantidadeLucroMaiorQue20);
				}
		}
		
		sc.close();
		

	}

}
