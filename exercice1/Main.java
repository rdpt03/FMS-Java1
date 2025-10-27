package exercice1;
import java.util.Scanner;

public class Main {
	public static void main(String[] args){
		//welcome
		System.out.println("bonjour et bienvenu dans mon programme java");
		
		//scanner
		Scanner sc = new Scanner(System.in);
		
		//nom
		System.out.println("Quel est votre nom?");
		String nomUtilisateur = sc.nextLine();
		
		System.out.println("salut "+nomUtilisateur);
		
		//prenom
		System.out.println("Quel est votre prenom?");
		String prenomUtilisateur = sc.nextLine();
		
		System.out.println("bienvenu " + nomUtilisateur + " " + prenomUtilisateur);
	}
}