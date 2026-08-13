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
					}
					if(choiQ==1){
						System.out.println("\t \t \t MERCI D'AOIR UTILISER NOTRE CALCULATRICE");
						ch=false;
						break;
					}
					break;
				case 1:
					System.out.println("Vous avez choisi l'addition ");
					double nb1 ,nb2,result;
					int choixs;
					Scanner sc1 =new Scanner(System.in); 
					System.out.println("Entre le Premier nombre ");
					nb1=sc.nextDouble();
					System.out.println("Entre le Deuxieme  nombre ");
					nb2=sc.nextDouble();
					result=nb1+nb2;
					System.out.println(nb1+" + "+nb2+" = "+result);
					System.out.println("Voulez vous faire une autre operation ?");
					System.out.println("Entre 1 pour oui et 0 pour non ");
					choixs=sc.nextInt();
					if(choixs==1) {
						continue;
					}
					if(choix==0) {
						System.out.println("Pour quitter aller sue le menus quitter (Toyche zero )");
						ch=false;
						break;
					}
					break;
				case 2:
					System.out.println("Vous avez choisi La Soustraction ");
					Scanner sc2 =new Scanner(System.in); 
					System.out.println("Entre le Premier nombre ");
					nb1=sc2.nextDouble();
					System.out.println("Entre le Deuxieme  nombre ");
					nb2=sc2.nextDouble();
					result=nb1-nb2;
					System.out.println(nb1+" - "+nb2+" = "+result);
					System.out.println("Voulez vous faire une autre operation ?");
					System.out.println("Entre 1 pour oui et 0 pour non ");
					choixs=sc.nextInt();
					if(choixs==1) {
						continue;
					}
					if(choix==0) {
						System.out.println("Pour quitter aller sue le menus quitter (Toyche zero )");
						ch=false;
						break;
					}
					break;
				case 3:
					System.out.println("Vous avez choisi La Multiplication ");
					Scanner sc3 =new Scanner(System.in); 
					System.out.println("Entre le Premier nombre ");
					nb1=sc3.nextDouble();
					System.out.println("Entre le Deuxieme  nombre ");
					nb2=sc3.nextDouble();
					result=nb1*nb2;
					System.out.println(nb1+" * "+nb2+" = "+result);
					System.out.println("Voulez vous faire une autre operation ?");
					System.out.println("Entre 1 pour oui et 0 pour non ");
					choixs=sc.nextInt();
					if(choixs==1) {
						continue;
					}
					if(choix==0) {
						System.out.println("Pour quitter aller sue le menus quitter (Toyche zero )");
						ch=false;
						break;
					}
					break;
					
				case 4:
					System.out.println("Vous avez choisi La DIVISION ");
					Scanner sc4 =new Scanner(System.in); 
					System.out.println("Entre le dividende  ");
					nb1=sc.nextDouble();
					System.out.println("Entre le diviseur ");
					nb2=sc.nextDouble();
					while(nb2==0){
						System.out.println(" la division par zero n'est pas prise en compte");
						System.out.println("essayer encore ");
						nb2=sc.nextDouble();
					}
					result=nb1/nb2;
					System.out.println(nb1+" + "+nb2+" = "+result);
					System.out.println("Voulez vous faire une autre operation ?");
					System.out.println("Entre 1 pour oui et 0 pour non ");
					choixs=sc.nextInt();
					if(choixs==1) {
						continue;
					}
					if(choix==0) {
						System.out.println("Pour quitter aller sue le menus quitter (Toyche zero )");
						ch=false;
						break;
					}
					break;
				case 5:
					System.out.println("Vous avez choisi le modulo");
					Scanner sc5=new Scanner(System.in); 
					System.out.println("Entre le Premier nombre ");
					nb1=sc.nextDouble();
					System.out.println("Entre le Deuxieme  nombre ");
					nb2=sc.nextDouble();
					
					while(nb2<0) {
						System.out.println("le nombre entrez est plus petiti que zero !");
						System.out.println("essayer encore");
						nb2=sc.nextDouble();
					}
					result=nb1%nb2;
					System.out.println(nb1+" + "+nb2+" = "+result);
					System.out.println("Voulez vous faire une autre operation ?");
					System.out.println("Entre 1 pour oui et 0 pour non ");
					choixs=sc.nextInt();
					if(choixs==1) {
						continue;
					}
					if(choix==0) {
						System.out.println("Pour quitter aller sue le menus quitter (Toyche zero )");
						ch=false;
						break;
					}
					break;
					
			}
		}
		
		
		
	}

}
