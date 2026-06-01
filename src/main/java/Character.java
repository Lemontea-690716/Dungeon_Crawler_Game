/* Leamontea-690716
    29/5/2026
    for all characters
 */

public class Character extends livingThing {//character
    //private final String charaterType;
    //private final int charaterTypeInt; //character type
    private int hittingTime;//hitting, what state is it now
    private final static double [] hitArray = {0.8, 0.6, 0.4, 0.2};//markov chein
    private final Package privatePackage;//package
    public Character (String inputName,double inputHP, double inputMAX_HP, double inputCD, int inputAD, int inputArmor, int inputBH, String str, int inputX, int inputY){
        super(inputName,inputHP, inputMAX_HP, inputCD, inputAD, inputArmor, inputBH, str, inputX, inputY);//constructor, no return
        //this.charaterType = str;
        this.hittingTime = 0;//sign
        this.privatePackage = new Package();//sign

        /*switch (str){//switch for input
            case "moine"://switch for input
                this.charaterTypeInt = 1;//switch for input
                break;//switch for input
            case "soldat"://switch for input
                this.charaterTypeInt = 2;//switch for input
                break;//switch for input
            case "grades"://switch for input
                this.charaterTypeInt = 3;//switch for input
                break;//switch for input
            default: //switch for input
                this.charaterTypeInt = 0;//switch for input
                break;//switch for input
        }//switch for input
        */
    }//end

    public Character (){//overriden constructor, no return
        super ("None",0,0,0,0,0,0,null,45,47);//sign
        this.hittingTime = 0;//sign
        this.privatePackage = new Package();//sign
        //this.charaterTypeInt = -1;//sign
    }//sign

    
    public void attackTo (Monster o){//attack to Monster o, make him loose HP, no return
        if (this.isCriticalHit()){//i it is cricital hit
            //System.out.println("Step 1 : " + this.getHp());
            o.editHP(-this.getBasicHit() * //calculate critical hit
                (this.getCritDamage()  / 100) * //calculate critical hit
                (100 -  o.getArmor()) / 100);//calculate critical hit
        }//calculate critical hit
        else {//if not critical hit
            o.editHP(-this.getBasicHit() * (100 -  o.getArmor()) / 100);//if not critical hit
            //System.out.println("non critical hit " + this.getBasicHit() * (1 -  this.getArmor() / 100));
        }//if not critical hit
    }//end

    @Override //Override
    public boolean isCriticalHit (){//return boolean , calcualte is critical hit
        double a = Math.random();//random
        if (this.hittingTime >= hitArray.length - 1 || a > hitArray[this.hittingTime]) {//random part
            this.hittingTime = 0;//state to 0
            return true;//return true, it is acritical hit
        }//end of if
        else {//else
            this.hittingTime ++;//change state
            return false;//return false, it is not a critical hit
        }//end of else
    }//end

    public void pickUp (Weapon w){//pick up weapon, no return
        switchWeaponTO(w);//switch to weapon w
        this.editCritDamage(w.getCritDamage());//effect critifal hit
    }//end

    public void sortItemListByAlphaBet () {//sorting package items by alphabet
        for (int i = 0; i < this.privatePackage.size(); ++i){//sorting package items by alphabet
            for (int j = 0; j < this.privatePackage.size() - i; ++j){//sorting package items by alphabet
                if (this.privatePackage.get(j).getName().compareTo(this.privatePackage.get(j + 1).getName()) > 0){//sorting package items by alphabet
                    ClassOfItems temp = privatePackage.get(j);//sorting package items by alphabet
                    privatePackage.set(j, privatePackage.get(j + 1));//sorting package items by alphabet
                    privatePackage.set((j + 1), temp);//sorting package items by alphabet
                }//sorting package items by alphabet
            }//sorting package items by alphabet
        }//sorting package items by alphabet
    }//end

    public void sortItemListByAmount () {//no return, sort b amount
        this.privatePackage.sortInAmount();//sort
    }//end

    public void changeWeaponTo (Weapon o){//change weapon to, no return
        this.privatePackage.add(o);//add o to package 
        if (this.getName().equals(o.getType())) {//if this weapon can be used
            this.changeWeapon(o);//change
        }//end of if
    }//end

    public Package getPackage (){//access method, return Package
        return this.privatePackage;//return
    }//end

    public void pickUpClassItem (ClassOfItems o){//pick up ClassItem, no return
        this.privatePackage.add(o);//set
    }//end

    @Override
    public String toString (){
        return super.toString(); 
    }

    public String packageString (){
        return this.privatePackage.toString();
    }
}//end