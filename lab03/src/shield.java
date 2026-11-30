public class shield {
    double baseDefense;
    int level;

    void levelUp(){
        level++;
    }
    double defense(){
        return baseDefense * (1 +(0.05*level));
    }
    double shieldSpeedDecrease(double r){
        return r*(0.1+(0.08*level));
    }

    shield(double baseDefense,int level){
        this.baseDefense = baseDefense;
        this.level=level;
    }
    shield(double baseDefense){
        this(baseDefense,1);
    }
}
