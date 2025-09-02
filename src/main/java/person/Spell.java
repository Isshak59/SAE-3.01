package main.java.person;


import java.util.List;

public class Spell {
    private SpellType type;
    private int currentCooldown;

    public Spell(SpellType type) {
        this.type = type;
        this.currentCooldown = 0;
    }

    public boolean canCast() {
        return currentCooldown == 0;
    }

    public void cast(Person caster, List<Enemy> targets) {
        if (!canCast()) {
            System.out.println(type.getName() + " est en cooldown :( (" + currentCooldown + " tours restants)");
            return;
        }

        if (type == SpellType.RAY_OF_FROST) {
            Enemy target = targets.get(0); // un seul ennemi
            target.takeDamage(caster.getStatistique().getDamage() * 0.3);
            // target.paralyze(1); // paralysé 1 tour à créer pour enemy
            System.out.println("Vous lancez Ray of Frost sur " + target.getType());
        } else if (type == SpellType.FROSTBITE) {
            for (Enemy enemy : targets) {
                int dmg = (int) (caster.getStatistique().getDamage() * 3.0);
                enemy.takeDamage(dmg);
                System.out.println("Vous lancez Frostbite sur " + enemy.getType() + " (" + dmg + " dégâts)");
            }
        }

        currentCooldown = type.getCooldown();
    }

    public void endTurn() {
        if (currentCooldown > 0)
            currentCooldown--;
    }

    public SpellType getType() {
        return type;
    }
}
