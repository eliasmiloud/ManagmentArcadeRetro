package models;

public class game {
	private String name;
	private int releaseDate;
	private int levelOfDifficulties;
	
	public game(String name, int releaseDate, int levelOfDifficulties) {
		super();
		this.name = name;
		this.releaseDate = releaseDate;
		this.levelOfDifficulties = levelOfDifficulties;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getReleaseDate() {
		return releaseDate;
	}

	public void setReleaseDate(int releaseDate) {
		this.releaseDate = releaseDate;
	}

	public int getLevelOfDifficulties() {
		return levelOfDifficulties;
	}

	public void setLevelOfDifficulties(int levelOfDifficulties) {
		this.levelOfDifficulties = levelOfDifficulties;
	}

	@Override
	public String toString() {
		return "game [name=" + name + ", releaseDate=" + releaseDate + ", levelOfDifficulties=" + levelOfDifficulties
				+ "]";
	}

	
}
