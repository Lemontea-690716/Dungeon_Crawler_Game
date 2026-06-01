public class Weapon extends Item {
    private final String weaponType;
    private final double critDamage;

    public Weapon (String inputName, /*String inputImage,*/ int inputCD, String inputType){
        super(inputName/* ,inputImage*/);
        this.critDamage = inputCD;
        this.weaponType = inputType;
    }

    
    public double  getCritDamage (){
        return this.critDamage;
    }

    public String getType (){
        return this.weaponType;
    }
}