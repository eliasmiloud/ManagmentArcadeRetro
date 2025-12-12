import java.util.Scanner;

import models.game;
import service.gameServices;

public class ManagmentArcadeRetroApplication {

	public static void main(String[] args) {
		

		
		Scanner scanner = new Scanner(System.in);
		gameServices gameServices = new gameServices();
		
		boolean isRunning = true;
		
		while(isRunning) {
		System.out.println("1) Aggungere un gioco arcade: ");
		System.out.println("2) Visualizzare lista completa: ");
		System.out.println("3) cerca il gioco: ");
		System.out.println("4) che difficoltà è il gioco? ");
		System.out.println("5) Esci");
		
		String choose = scanner.nextLine();
		
		
		
		
		if(choose.equals("1")) {
			
			System.out.println("inserisci il nome del gioco arcade: ");
			String name = scanner.nextLine();
			System.out.println("inserisci la data di uscita del gioco arcade: ");
			int releaseDate = scanner.nextInt();
			scanner.nextLine();
			System.out.println("inserisci la difficolta del gioco arcade: ");
			int levelOfDifficulties = scanner.nextInt();
			scanner.nextLine();
			
			gameServices.insertGames(name, releaseDate, levelOfDifficulties);
		}
		else if(choose.equals("2")) {
			
			gameServices.printList();
		}
		
		else if(choose.equals("3")) 
		{
			System.out.println("quale gioco vuoi cercare? ");
			String find = scanner.nextLine();
			gameServices.searchGames(find);
			
		}
		
		else if(choose.equals("4")) 
		{
			gameServices.gamesDifficulties();

		}
		else if(choose.equals("5"))
		{
			
			isRunning= false;
		}
		else
		{
			System.out.println("ha fatto una scelta sbagliata");
		}
		
		}
		scanner.close();
		System.out.println("il programma è terminato");
		System.exit(0);
	}

}
