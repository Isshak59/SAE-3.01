package main.java.person;

import main.java.utils.io;

import java.util.ArrayList;
import java.util.List;
import main.java.utils.Couleur;;

public class Boss extends Person {
    // private final String[] allowedStatsToAdd = { "Health", "Damage", "Defense",
    // "Dodge_Chance", "Drop_Luck" };
    private final double SPELL_DROP_LUCK = 2;

    private int points;
    private List<Spell> spells = new ArrayList<Spell>();

    public Boss() {
        super();
    }

    public Boss(String username, int hpmax, int niveau, Stats statistique) {
        super(username, hpmax, niveau, statistique);
        super.setExperience(0);
    }

    public int getPoints() {
        return this.points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    // public void setExperience(int experience) {
    // int currentLvl = this.getNiveau();
    // super.setExperience(experience);
    // while (super.getNiveau() <= super.getExperience()) {
    // if (currentLvl != this.getNiveau()) {
    // // add points when lvl up
    // points += (this.getNiveau() - currentLvl);
    // // random number between 0 and 100
    // int randomSpellIndex = (int) (Math.random() * 100);
    // if (randomSpellIndex < SPELL_DROP_LUCK) {
    // // add a spell (jsp comment ca marche zbi)
    // SpellType random_spell = SpellType.values()[(int) (Math.random() *
    // SpellType.values().length)];
    // spells.add(new Spell(random_spell));
    // }
    // }
    // }
    // }

    public void setExperience(double experience) {
        int currentLvl;
        do {
            currentLvl = super.getNiveau();
            super.setExperience(experience);
            if (super.getNiveau() > currentLvl) {
                points += (super.getNiveau() - currentLvl);
                int randomSpellIndex = (int) (Math.random() * 100);
                if (randomSpellIndex < SPELL_DROP_LUCK) {
                    SpellType random_spell = SpellType.values()[(int) (Math.random() * SpellType.values().length)];
                    spells.add(new Spell(random_spell));
                    Couleur.printVert("Félicitations ! Vous avez appris un nouveau sort : " + random_spell.getName());
                    io.promptEnter();
                }
            }
        } while (super.getExperience() >= super.getNiveau());
    }

    /**
     * Function to add stat to the boss using name must match with : {
     * "Health","Damage","Defense",
     * "Dodge_Chance","Drop_Luck"
     *
     * @param amount
     * @param name
     * @return
     * @throws IllegalStateException
     * @throws IllegalArgumentException
     */
    public boolean addStat(int amount, String name) throws IllegalStateException, IllegalArgumentException {
        if (getStatistique() == null) {
            throw new IllegalStateException("Statistique is not initialized");
        }
        boolean canUp = this.points >= amount;
        if (canUp) {
            this.points -= amount;
            switch (name) {
                case "Health":
                    getStatistique().setHealing(getStatistique().getHealth() + amount);
                    break;
                case "Damage":
                    getStatistique().setDamage(getStatistique().getDamage() + amount);
                    break;
                case "Defense":
                    getStatistique().setDefense(getStatistique().getDefense() + amount);
                    break;
                case "Dodge_Chance":
                    getStatistique().setDodgeChance(getStatistique().getDodgeChance() + amount);
                    break;
                case "Drop_Luck":
                    getStatistique().setDropLuck(getStatistique().getDropLuck() + amount);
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

    public void personnaliser() {
        int niveau = this.getNiveau();
        while (niveau > 0) {
            System.out.println("\nPoints restants : " + niveau);
            System.out.println("Choisis un attribut à augmenter :");
            Couleur.printRouge("1. Dégâts (" + getStatistique().getDamage() + ")");
            Couleur.printBleu("2. Défense (" + getStatistique().getDefense() + ")");
            Couleur.printVert("3. PV (" + this.getHp() + ")");
            Couleur.printViolet("4. Esquive (" + getStatistique().getDodgeChance() + ")");
            System.out.print("Ton choix : ");
            int choix = io.readInt(List.of(1, 2, 3, 4));
            int nbPoint;
            do {
                System.out.print("Combien de points à dépenser ? ");
                nbPoint = io.readInt(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20));

            } while (niveau - nbPoint < 0);

            niveau -= nbPoint;

            if (choix == 1) {
                getStatistique().setDamage(getStatistique().getDamage() + nbPoint);
            } else if (choix == 2) {
                getStatistique().setDefense(getStatistique().getDefense() + nbPoint);
            } else if (choix == 3) {
                this.setHp(this.getHp() + nbPoint);
            } else if (choix == 4) {
                getStatistique().setDodgeChance(getStatistique().getDodgeChance() + nbPoint * 0.05); // +5% esquive
            } else {
                System.out.println("Choix invalide !");
                continue;
            }

        }

        System.out.println("\nPersonnalisation terminée !");
    }

}
