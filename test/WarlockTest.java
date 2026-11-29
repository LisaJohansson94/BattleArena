import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WarlockTest {

    private Warlock warlock;
    private Warrior target;


    @BeforeEach
    void setUp() {
        warlock = new Warlock();
        target = new Warrior();

    }

    @Test
    void WarlockSpecialAddsCurse() {
        warlock.useSpecial(target);

        int damage = warlock.tickDamage();
        assertEquals(10, damage);
    }

    @Test
    void CursesCanStack() {
        warlock.useSpecial(target);
        warlock.useSpecial(target);

        int damage = warlock.tickDamage();
        assertEquals(20, damage);

    }

    @Test
    void curseEndsAfterThreeRounds() {
        warlock.useSpecial(target);

        assertEquals(10, warlock.tickDamage()); //runda 1
        assertEquals(10, warlock.tickDamage()); // 2
        assertEquals(10, warlock.tickDamage());
        assertEquals(0, warlock.tickDamage()); //runda 4 förbannelsen är slut

    }

    @Test
    void noCurseGivesNoDamage() {
        assertEquals(0, warlock.tickDamage());                        //använder aldring sin special. tickDamage() räknar ihop skadan från förbannelserna i listan
    }                                                                          //Listan fylls bara när man anropar useSpecial

    @Test
    void curseDoesNoDirectDamage() {                                           //Special skadar inte direkt. Sparar bara en förbannelse
        warlock.useSpecial(target);                                            // Skadan kommer senare via tickDamage()
        assertEquals(target.getMaxHp(), target.getHp());
    }

}