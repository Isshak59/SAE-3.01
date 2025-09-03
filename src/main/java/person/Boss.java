package main.java.person;

import java.util.ArrayList;
import java.util.List;

public class Boss extends Person {
    // private final String[] allowedStatsToAdd = { "Health", "Damage", "Defense",
    // "Dodge_Chance", "Drop_Luck" };
    private final double SPELL_DROP_LUCK = 2;

    private Stats statistique;
    private int points;
    private List<Spell> spells = new ArrayList<Spell>();

    public Boss(int hpmax, int niveau, Stats statistique) {
        super("BOSS [WIP AUTORISER L'USER DE METTRE LE SIEN]", hpmax, niveau, statistique);
    }

    public Stats getStatistique() {
        return statistique;
    }

    public void setStatistique(Stats statistique) {
        this.statistique = statistique;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public void setExperience(int experience) {
        int currentLvl = super.getNiveau();
        super.setExperience(experience);
        if (currentLvl != super.getNiveau()) {
            // add points when lvl up
            points += super.getNiveau() - currentLvl;
            // random number between 0 and 100
            int randomSpellIndex = (int) (Math.random() * 100);
            if (randomSpellIndex < SPELL_DROP_LUCK) {
                // add a spell (jsp comment ca marche zbi)
                SpellType random_spell = SpellType.values()[(int) (Math.random() * SpellType.values().length)];
                spells.add(new Spell(random_spell));
            }
        }
    }

    /**
     * FUcntion to add stat to the boss using name ( name must match with : {
     * "Health", "Damage", "Defense",
     * // "Dodge_Chance", "Drop_Luck" } )
     * 
     * @param amount
     * @param name
     * @return
     * @throws IllegalStateException
     * @throws IllegalArgumentException
     */
    public boolean addStat(int amount, String name) throws IllegalStateException, IllegalArgumentException {
        if (statistique == null) {
            throw new IllegalStateException("Statistique is not initialized");
        }
        boolean canUp = this.points >= amount;
        if (canUp) {
            this.points -= amount;
            switch (name) {
                case "Health":
                    statistique.setHealth(statistique.getHealth() + amount);
                    break;
                case "Damage":
                    statistique.setDamage(statistique.getDamage() + amount);
                    break;
                case "Defense":
                    statistique.setDefense(statistique.getDefense() + amount);
                    break;
                case "Dodge_Chance":
                    statistique.setDodgeChance(statistique.getDodgeChance() + amount);
                    break;
                case "Drop_Luck":
                    statistique.setDropLuck(statistique.getDropLuck() + amount);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid stat name: " + name);
            }
        }
        return canUp;
    }

    public void useSpell(List<Enemy> enemies) {
        if (spells.isEmpty()) {
            System.out.println(" Vous n'avez encore appris aucun sort ");
            return;
        }

        System.out.println("\n=== VOS SORTS DU BOSS ===");
        for (int i = 0; i < spells.size(); i++) {
            Spell s = spells.get(i);
            String status = s.canCast() ? " disponible" : " cooldown (" + s.getType().getCooldown() + ")";
            System.out.println((i + 1) + ". " + s.getType().getName() + " - " + status);
        }
        System.out.println((spells.size() + 1) + ". Annuler");
        System.out.print(" Choisis un sort à lancer : ");

        List<Integer> possibleChoices = new ArrayList<>();
        for (int i = 1; i <= spells.size() + 1; i++) {
            possibleChoices.add(i);
        }

        int choice = main.java.utils.io.readInt(possibleChoices);

        if (choice == spells.size() + 1) {
            System.out.println("Le boss ne lance pas de sort...");
            return;
        }

        Spell chosen = spells.get(choice - 1);

        if (!chosen.canCast()) {
            System.out.println(chosen.getType().getName() + " est encore en recharge !");
            return;
        }

        if (chosen.getType() == SpellType.RAY_OF_FROST) {
            if (enemies.isEmpty()) {
                System.out.println(" Aucun ennemi à attaquer !");
                return;
            }
            chosen.cast(this, List.of(enemies.get(0)));
        } else {
            chosen.cast(this, enemies);
        }
    }

}
