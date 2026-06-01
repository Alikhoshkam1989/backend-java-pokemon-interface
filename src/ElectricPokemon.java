import java.util.Arrays;
import java.util.List;
public class ElectricPokemon extends Pokemon {

    public ElectricPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound);
    }

    @Override
    public String getType() {
        return "electric";
    }

    public void thunderPunch(Pokemon name, Pokemon enemy) {
        enemy.setHp(enemy.getHp() - 25);
    }

    public void electroBall(Pokemon name, Pokemon enemy) {
        enemy.setHp(enemy.getHp() - 30);
    }

    public void thunder(Pokemon name, Pokemon enemy) {
        enemy.setHp(enemy.getHp() - 40);
    }

    public void voltTackle(Pokemon name, Pokemon enemy) {
        enemy.setHp(enemy.getHp() - 35);
    }
    @Override
    public List<String> getAttacks() {
        return Arrays.asList("thunderPunch", "electroBall", "thunder", "voltTackle");
    }}