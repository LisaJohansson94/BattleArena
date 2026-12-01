import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BattleTest {

    private Warrior player;
    private Hulk opponent;
    private Battle battle;

    @BeforeEach
    void setUp() {
        player = new Warrior();
        opponent = new Hulk();
        battle = new Battle(player, "Test", new Scanner(""));
    }


    @Test
    void ResolvesWinnerForPlayerAndComputer() {
        var player = new Archer();
        var battle = new Battle(player, player.getName(), null);

        assertEquals(player.getName(), battle.resolveWinner());

        player.takeDamage(999);

        assertEquals("Datorn", battle.resolveWinner());

    }

    @Test
    void attackDamagesOpponent() {
        battle.performAction(player, opponent, ActionType.ATTACK);
        assertTrue(opponent.getHp() >= 84 && opponent.getHp() <= 92);
    }

    @Test
    void blockReducesDamage() {
        battle.performAction(opponent, player, ActionType.BLOCK);
        battle.performAction(player, opponent, ActionType.ATTACK);
        assertTrue(opponent.getHp() >= 89 && opponent.getHp() <= 97);
    }

    @Test
    void specialIsNotBlocked() {
        battle.performAction(opponent, player, ActionType.BLOCK);
        battle.performAction(player, opponent, ActionType.SPECIAL);
        assertEquals(75, opponent.getHp());
    }

    @Test
    void healActionRestoresHp() {
        player.takeDamage(30);
        battle.performAction(player, opponent, ActionType.HEAL);
        assertEquals(100, player.getHp());
    }

}