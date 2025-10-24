public class Games {
    private int gameId;
    private String title;
    private String genre;
    private double price;

    public Games(int gameId, String title, String genre, double price) {
        this.gameId = gameId;
        this.title = title;
        this.genre = genre;
        this.price = price;
    }

    public int getGameId() {
        return gameId;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public double getPrice() {
        return price;
    }

    public void setGameId(int gameId) {
        this.gameId = gameId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Game ID: " + gameId +
                "\nTitle: " + title +
                "\nGenre: " + genre +
                "\nPrice: $" + String.format("%.2f", price);
    }

    public void displayDetails() {
        System.out.println(toString());
    }
}