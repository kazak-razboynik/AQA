package practice_3;

public class GameSettings {
    // поля
    static int maxPlayers;
    final String gameName;
    int currentPlayers;

    // конструктор
    GameSettings(String newGameName, int newCurrentPlayers, int newMaxPlayers){
        this.gameName = newGameName;
        this.currentPlayers = newCurrentPlayers;
        this.maxPlayers = newMaxPlayers;
    }

    // метод устанавливающий максимальное кол-во игроков
    static public void setMaxPlayers(int newMaxPlayers){
        maxPlayers = newMaxPlayers;
    }

    // метод добавляющий 1 игрока к игре
    public void addPlayer(){
        this.currentPlayers++;
    }

    // метод выводит инфо игры (название, текущее и макс. кол-во игроков)
    public void printGameStatus(){
        System.out.println("Название: " + gameName);
        System.out.println("Текущее кол-во игроков: " + currentPlayers);
        System.out.println("Макс. кол-во игроков: " + maxPlayers);
    }
}
