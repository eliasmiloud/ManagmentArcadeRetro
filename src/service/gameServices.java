package service;

import java.util.ArrayList;

import models.game;

public class gameServices {
	
	private ArrayList<game> games = new ArrayList<game>();
	
	public void insertGames(String n, int r, int l) 
	{
		game games1 = new game(n, r, l);
		this.games.add(games1);
	}
	
	public void printList()
	{
		for (int i = 0; i < this.games.size(); i++) 
		{
			System.out.println(this.games.get(i));
		}
	}
	
	public void searchGames(String search) 
	{
		for (int i = 0; i < this.games.size(); i++)
		{
			if(this.games.get(i).getName().equals(search))
			{
				System.out.println(this.games.get(i));
			}
		}
	}
	public void gamesDifficulties()
	{
		for (int i = 0; i < this.games.size(); i++) 
		{
			if(this.games.get(i).getLevelOfDifficulties() >= 4)
			{
				System.out.println("il gioco ha un livello di difficolta elevato");
				
			}else
			{
				System.out.println("il gioco non ha un livello di difficolta elevato");
			}
		}
	}
}
