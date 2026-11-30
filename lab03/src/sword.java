public class sword {
    int level;
    double baseDamage;

    void levelUp(){
        level++;
    }
    double damage(){
        return baseDamage * (1+(0.1*level));
    }
    double swordSpeedDecrease(double r){
        return r * (0.1+(0.04*level));
    }

    sword(double baseDamage,int level){
        this.baseDamage = baseDamage;
        this.level=level;
    }

    sword(double baseDamage){
        this(baseDamage,1);
    }

}
