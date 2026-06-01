import java.util.Arrays;
import java.util.List;
public class FirePokemon extends Pokemon {

    public FirePokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound);
    }

    @Override
    public String getType() {
        return "fire";
    }

    public void inferno(Pokemon name, Pokemon enemy) {
        enemy.setHp(enemy.getHp() - 40);
    }

    public void pyroBall(Pokemon name, Pokemon enemy) {
        enemy.setHp(enemy.getHp() - 30);
    }

    public void fireLash(Pokemon name, Pokemon enemy) {
        enemy.setHp(enemy.getHp() - 20);
    }

    public void flameThrower(Pokemon name, Pokemon enemy) {
        enemy.setHp(enemy.getHp() - 25);
    }
    @Override
    public List<String> getAttacks() {
        return Arrays.asList("inferno", "pyroBall", "fireLash", "flameThrower");
    }
}