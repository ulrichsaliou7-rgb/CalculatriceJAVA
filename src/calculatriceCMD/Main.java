package calculatriceCMD;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
	
	public static void acceuil() {

		
		
	}

	public static void main(String [] args) {
		int choix=0;
		boolean ch=true;
		Scanner sc=new Scanner(System.in);
		
	
		while(ch) {
			System.out.println("*************** BIENVENUE DANS NOTRE CALCULATRICE JAVA EN LIGNE DE COMMANDE ***************");
			System.out.println("--------------------------------------------------------------------------------------------");
			System.out.println("\t \t \t Taper 1 pour l'addition");
			System.out.println("\t \t \t Taper 2 pour la Soustraction ");
			System.out.println("\t \t \t Taper 3 pour la Multiplication ");
			System.out.println("\t \t \t Taper 4 pour Division");
			System.out.println("\t \t \t Taper 5 pour Modulo");
			System.out.println("\t \t \t Taper 0 pour QUITTER ");
			System.out.println("--------------------------------------------------------------------------------------------");
			System.out.println("Entre ton choix de calcul");
			try {
				choix=sc.nextInt();
			}catch(InputMismatchException e) {
				int choix2;
				System.out.println("Le choix entrez n'est pas VALABLE!!!");
				System.out.println("Voulez vous essayer encore ? 0 pour NON  et 1 Pour OUI ");
				choix2=sc.nextInt();
				if(choix2==0) {
					System.out.println(" \t \t \t MERCI D'AOIR UTILISER NOTRE CALCULATRICE ");
					ch=false;
					break;
				}
				if (choix2==1) {
					continue;
				}	
				
			}
			switch(choix) {
			case 0:
				System.out.println("Voulez Vous vraiment quitter notre CALculatrice ?");
				int choiQ;
				System.out.println(" 0 pour NON  et 1 Pour OUI ");
				choiQ=sc.nextInt();
				if(choiQ==0) {
					continue;
				}else {
					break;
				}
				
			}
		}
		
		
		
	}

}
