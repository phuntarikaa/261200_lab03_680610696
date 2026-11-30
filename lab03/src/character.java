public class character {
    double mana;
    double hp;
    double basespeed;
    int level;
    sword sword;
    shield shield;

    static int characterCount = 0;

    int maxHP() {
        return 100 + (10 * level);
    }

    int maxMana() {
        return 50 + (2 * level);
    }

    void levelUp() {
        level++;
    }

    double maxRunSpeed() {
        double speed = basespeed * (0.1 + (0.03 * level));
        if (sword != null) {
            speed -= sword.swordSpeedDecrease(basespeed);
        }
        if (shield != null) {
            speed -= shield.shieldSpeedDecrease(basespeed);
        }
        if (speed <= 0) {
            return 0;
        } else {
            return speed;
        }
    }

    void equipSword(sword s) {
        if (sword != null) {
            IO.println("You already have a sword.");
            return;
        }
        sword = s;
    }

    void equipShield(shield s) {
        if (shield != null) {
            IO.println("You already have a shield.");
            return;
        }
        shield = s;
    }

    void unequipSword() {
        sword = null;
    }

    void unequipShield() {
        shield = null;
    }

    void attackBy(sword attacker) {
        double dmg = attacker.damage();
        if (shield != null) {
            dmg -= shield.defense();
        }
        if (dmg < 0) dmg = 0;
        hp -= dmg;
        if (hp < 0) hp = 0;
        IO.println("took " + dmg + " damage , Hp : " + hp + "/" + maxHP());
    }

    character(int level, double baseSpeed, sword sword, shield shield) {
        this.level = level;
        this.basespeed = baseSpeed;
        this.sword = sword;
        this.shield = shield;
        this.hp = maxHP();
        this.mana = maxMana();
        characterCount++;
    }

    character(int level, double baseSpeed) {
        this(level, baseSpeed, null, null);
    }

    public static void main(String[] args) {

        character knight = new character(5, 10, new sword(20, 2), new shield(8, 1));

        character enemy = new character(3, 8);
        sword enemySword = new sword(30);   // level เริ่มต้น 1

        IO.println("maxHP : " + knight.maxHP());
        IO.println("maxMana : " + knight.maxMana());
        IO.println("run speed : " + knight.maxRunSpeed());

        knight.sword.levelUp();
        knight.shield.levelUp();

        IO.println("sword damage: " + knight.sword.damage());
        IO.println("shield defense: " + knight.shield.defense());

        knight.equipSword(new sword(50));
        knight.equipShield(new shield(50));
        enemy.equipShield(new shield(50));

        knight.attackBy(enemySword);
        knight.unequipShield();
        knight.attackBy(enemySword);

        knight.unequipSword();
        IO.println("run speed : " + knight.maxRunSpeed());

        knight.levelUp();
        IO.println("knight level: " + knight.level + ", maxHP: " + knight.maxHP());
        IO.println("character count: " + character.characterCount);
    }
}
