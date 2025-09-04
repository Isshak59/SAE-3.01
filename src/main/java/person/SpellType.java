package main.java.person;

public enum SpellType {
    RAY_OF_FROST("Ray of Frost", 0, 0), // 3 tours de cooldown j'ai triché
    FROSTBITE("Frostbite", 0, 0); // cooldown 5 tours

    private final String name;
    private final int baseDamage;
    private final int cooldown;

    SpellType(String name, int baseDamage, int cooldown) { ///liste des spells
        this.name = name;
        this.baseDamage = baseDamage;
        this.cooldown = cooldown;
    }

    public String getName() {
        return name;
    }

    public int getBaseDamage() {
        return baseDamage;
    }

    public int getCooldown() {
        return cooldown;
    }
}
