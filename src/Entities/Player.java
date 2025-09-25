package Entities;

import java.awt.*;

public class Player {
    int playerId;
    String playerName;
    Color color;
    public Player(int playerId, String playerName, Color color) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.color = color;
    }
    public int getPlayerId() {
        return playerId;
    }
    public String getPlayerName() {
        return playerName;
    }
    public Color getColor() {
        return color;
    }
    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }
    public void setColor(Color color) {
        this.color = color;
    }

}
