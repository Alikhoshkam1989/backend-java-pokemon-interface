import java.util.Arrays;
import java.util.List;
public class GrassPokemon extends Pokemon {

    public GrassPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound);
    }

    @Override
    public String getType() {
        return "grass";
    }

    public void leafStorm(Pokemon name, Pokemon enemy) {
        enemy.setHp(enemy.getHp() - 35);
    }

    public void solarBeam(Pokemon name, Pokemon enemy) {
        enemy.setHp(enemy.getHp() - 40);
    }

    public void leechSeed(Pokemon name, Pokemon enemy) {
        enemy.setHp(enemy.getHp() - 20);
    }

    public void leaveBlade(Pokemon name, Pokemon enemy) {
        enemy.setHp(enemy.getHp() - 25);
    }
    @Override
    public List<String> getAttacks() {
        return Arrays.asList("leafStorm", "solarBeam", "leechSeed", "leaveBlade");
    }
}