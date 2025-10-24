//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        GameSystem system = new GameSystem();


        system.addGame(new Game(1, "Medieval 2"));
        system.addGame(new Game(2, "Fortnite"));

        system.addPlayer(new Player(101, "Jones", 10));
        system.addPlayer(new Player(102, "Mikkel", 20));

        system.displayAllGames();
        system.displayAllPlayers();


        system.updatePlayerScore(101, 50);
        system.displayAllPlayers();


        Game g = system.findGameById(2);
        if (g != null) {
            System.out.println("Found game: " + g.getTitle());
        } else {
            System.out.println("Game not found.");
        }
    }
}

class GameSystem {
    private Game[] games = new Game[100];
    private Player[] players = new Player[100];
    private int gameCount = 0;
    private int playerCount = 0;

    public void addGame(Game game) {
        if (gameCount < games.length) {
            games[gameCount++] = game;
        } else {
            System.out.println("Game list is full.");
        }
    }

    public void addPlayer(Player player) {
        if (playerCount < players.length) {
            players[playerCount++] = player;
        } else {
            System.out.println("Player list is full.");
        }
    }

    public void displayAllGames() {
        System.out.println("All Games:");
        for (int i = 0; i < gameCount; i++) {
            Game g = games[i];
            if (g != null) {
                System.out.println("Game ID " + g.getGameID() + ", Title: " + g.getTitle());
            }
        }
    }

    public void displayAllPlayers() {
        System.out.println("All Players:");
        for (int i = 0; i < playerCount; i++) {
            Player p = players[i];
            if (p != null) {
                p.display();
            }
        }
    }

    public void updatePlayerScore(int playerId, int newScore) {
        Player player = findPlayerById(playerId);
        if (player != null) {
            player.setScore(newScore);
            System.out.println("Score updated for player " + player.getName());
        } else {
            System.out.println("Player not found.");
        }
    }

    public Game findGameById(int gameId) {
        for (int i = 0; i < gameCount; i++) {
            Game g = games[i];
            if (g != null && g.getGameID() == gameId) {
                return g;
            }
        }
        return null;
    }

    public Player findPlayerById(int playerId) {
        for (int i = 0; i < playerCount; i++) {
            Player p = players[i];
            if (p != null && p.getPlayerId() == playerId) {
                return p;
            }
        }
        return null;
    }
}

class Game {
    private int gameID;
    private String title;

    public Game(int gameID, String title) {
        this.gameID = gameID;
        this.title = title;
    }

    public int getGameID() {
        return gameID;
    }

    public String getTitle() {
        return title;
    }
}

class Player {
    private int playerId;
    private String name;
    private int score;

    public Player(int playerId, String name, int score) {
        this.playerId = playerId;
        this.name = name;
        this.score = score;
    }

    public int getPlayerId() {
        return playerId;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void display() {
        System.out.println("Player ID " + playerId + ", Name: " + name + ", Score: " + score);
    }
}