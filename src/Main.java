import Entities.Color;
import Entities.Game;
import Entities.Player;

import java.util.ArrayDeque;
import java.util.Deque;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Player p1=new Player(1,"Akshat", Color.White);
        Player p2=new Player(2,"Kritin", Color.Black);
        Deque<Player> players= new ArrayDeque<>();
        players.add(p1);
        players.add(p2);
        Game game = Game.getInstance(players);
        game.setBoard();
        game.startGame();
    }
}