import java.util.Arrays;
import java.util.List;
public class WaterPokemon extends Pokemon {

    public WaterPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound);
    }

    @Override
    public String getType() {
        return "water";
    }

    public void surf(Pokemon name, Pokemon enemy) {
        enemy.setHp(enemy.getHp() - 25);
    }

    public void hydroPump(Pokemon name, Pokemon enemy) {
        enemy.setHp(enemy.getHp() - 35);
    }

    public void hydroCanon(Pokemon name, Pokemon enemy) {
        enemy.setHp(enemy.getHp() - 40);
    }

    public void rainDance(Pokemon name, Pokemon enemy) {
        enemy.setHp(enemy.getHp() - 20);
    }
    @Override
    public List<String> getAttacks() {
        return Arrays.asList("surf", "hydroPump", "hydroCanon", "rainDance");
    }
}