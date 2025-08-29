import java.util.Random;
import java.util.Scanner;
public class Jokenpo {
	public static void main(String[] args) {
		Random gk = new Random();
		int jh = gk.nextInt(3);
		Scanner entra = new Scanner(System.in);
		String maquina ="";
		int playerp = 0;
		int robotp = 0;
		if(jh == 0){
		    maquina = "pedra";
		} else if(jh == 1){
		    maquina = "papel";
		} else if(jh == 2){
		    maquina = "tesoura";
		}
		System.out.println("pedra, papel ou tesoura!");
		for(int i = 0; i<3; i++){
		System.out.println("Escolha um: ");
		String opcao = entra.nextLine();
		if(opcao.equals("papel") && maquina.equals("papel")){
		    System.out.println("Escolha do robo: " + maquina);
		    System.out.println("Empate!");
		} else if(opcao.equals("pedra") && maquina.equals("pedra")){
		    System.out.println("Escolha do robo: " + maquina);
		    System.out.println("Empate!");
		} else if(opcao.equals("tesoura") && maquina.equals("tesoura")){
		    System.out.println("Escolha do robo: " + maquina);
		    System.out.println("Empate!");
		} else if(opcao.equals("pedra") && maquina.equals("papel")){
		    System.out.println("Escolha do robo: " + maquina);
		    System.out.println("Voce perdeu!");
		    System.out.println("+1 ponto para o robo!");
		    robotp++;
		} else if(opcao.equals("tesoura") && maquina.equals("pedra")){
		    System.out.println("Escolha do robo: " + maquina);
		    System.out.println("Voce perdeu!");
		    System.out.println("+1 ponto para o robo!");
		    robotp++;
		} else if(opcao.equals("papel") && maquina.equals("tesoura")){
		    System.out.println("Escolha do robo: " + maquina);
		    System.out.println("Voce perdeu!");
		    System.out.println("+1 ponto para o robo!");
		    robotp++;
		} else if(opcao.equals("tesoura") && maquina.equals("papel")){
		    System.out.println("Escolha do robo: " + maquina);
		    System.out.println("Voce ganhou!");
		    System.out.println("+1 ponto!");
		    playerp++;
		} else if(opcao.equals("pedra") && maquina.equals("tesoura")){
		    System.out.println("Escolha do robo: " + maquina);
		    System.out.println("Voce ganhou!");
		    System.out.println("+1 ponto!");
		    playerp++;
		}  else if(opcao.equals("papel") && maquina.equals("pedra")){
		    System.out.println("Escolha do robo: " + maquina);
		    System.out.println("Voce ganhou!");
		    System.out.println("+1 ponto!");
		    playerp++;
		}
		}
		System.out.println("pontuacao final" + "\nPlayer: " + playerp + "\nRobo: " + robotp);
	}
}
