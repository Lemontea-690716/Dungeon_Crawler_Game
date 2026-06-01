/* Lemontea-690716
    29/May/2026
    Monster
 */

public class Monster extends livingThing {//Monster class
    private boolean isAngery;//will attack
    private final int angeryRange;//whe we enter this range, he will be angery
    private static final double [] hitArray = {0.8, 0.4, 0.2, 0.1};//Markow chein
    private int hittingTime;//state
    private final Package loot = new Package();

    public Monster (String inputName, double inputHP, double inputMAX_HP, double inputCD, int inputAD, int inputArmor, /*int inputID,*/ int inputBH, int h, String str, 
        int inputX, int inputY, int i){//constructor, no return
        super(inputName,inputHP,inputMAX_HP,inputCD, inputAD, inputArmor, /*inputID,*/ inputBH, str, inputX, inputY);//construct
        this.isAngery = false;//construct
        this.angeryRange = i;//construct
        hittingTime = 0;//construct
        if (inputName.equals("boss") || inputName.equals("Boss")){
            loot.add(new ClassOfItems("KEY",1));
        }
        if (inputName.equals("soiler1")){
            loot.add(new ClassOfItems("key",1));
        }
    }//end

    public void attackTo (Character o){//attack to Character o, no return type
        double damage;//damge
        if (this.isCriticalHit()){//if this hit is a critical hit
            damage = this.getBasicHit() * //calcualge damage
                (this.getCritDamage()  / 100) * //calcualge damage
                (100 - o.getArmor()) / 100;//calcualge damage
        }//end of if
        else {//if it is not a critical hit
            damage = this.getBasicHit() * (100 - o.getArmor()) / 100;//calcualte hig
        }//end of if
        o.editHP(-damage);//edit hp
    }//end 


    @Override 
    public boolean isCriticalHit (){//return boolean, determine is this a critical hit
        double a = Math.random();//random
        //System.out.println(this.getHitPause());
        //System.out.println(a > this.hitArray[this.getHitPause()]);
        if (this.hittingTime >= hitArray.length - 1 || a > hitArray[this.hittingTime]) {//calcualte is going to the next state
            this.hittingTime = 0;//state to 0
            return true;//return
        }//end of if
        else {//if it's not a cD
            this.hittingTime ++;//add state
            return false;//return false
        }//end 
    }//end

    public boolean isItAngery(){//return boolean, access method for is it angery
        return this.isAngery;//return 
    } //end

    public void changeIsAngry (){//change to angry,no return
        this.isAngery = true;//set the isAngery to ture
    }//end 

    public void notAngery (){//no return, chagne bakc to not angey
        this.isAngery = false;//set
    }//end
    
    public boolean anger (int inputX, int inputY){//is anger
        return (Math.abs(inputX - this.getX()) < this.angeryRange && Math.abs(inputY - this.getY()) < this.angeryRange);//deterime is character in his anery range
    }//end
    
    public int getAR (){//access mothof for getting angery range, return int
        return this.angeryRange;//return
    }//end

    public Package getLoot() {
        return this.loot;
    }

    @Override
    public String toString (){//toString, return String
        return super.toString() + " " + this.angeryRange;//return
    }//end of toString
}//end