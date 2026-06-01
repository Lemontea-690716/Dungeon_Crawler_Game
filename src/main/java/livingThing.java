/* Arther : Lemontea-690716
    abstract class for character and monster
    5/29
*/
import java.awt.image.BufferedImage;//header
import java.io.File;//header
import java.io.IOException;//header
import javax.imageio.ImageIO;//header

public abstract class livingThing {//header
    private final String NAME;//name
    private double healthPoint;//field
    private final double MAX_HP;//field
    private double critDamage;//field
    private final int attackRange;//field
    private int armor;//field
    private final String imagePath;//field
    private final int basicHit;////fieldfield
    private int x;//field
    private int y;//field
    private final BufferedImage skin;//field
    private Weapon weapon;//field

    public livingThing  (String inputName, double inputHP,  double inputMAX_HP, double inputCD, int inputAD, int inputArmor,  int InputBH, String inputImagePath, 
        int inputX, int inputY){//constructor
        this.NAME = inputName;//sign field
        this.healthPoint = inputHP;//sign field
        this.critDamage = inputCD;//sign field
        this.attackRange = inputAD;//sign field
        this.MAX_HP = inputMAX_HP;//sign field
        this.armor = inputArmor;//sign field
        this.basicHit = InputBH;//sign field
        this.x = inputX;//sign field
        this.y = inputY;//sign field
        this.skin = loadSkin(inputImagePath);//sign field
        this.imagePath = inputImagePath;//sign field
    }//sign field

    private BufferedImage loadSkin (String path){//load skin (didn't be used), return BufferdImage
        if (path == null) {//if the path is null
            return null;//return rull
        }//end of if 
        try {//try
            // 从文件系统或资源文件夹读取
            return ImageIO.read(new File(path));//return
        } catch (IOException e) {//catch
            System.out.println("Wrong: can't load skin " + path);//output image can't be finded
            return null;//return null
        }//end of catch
    }//end of method

    public String getName () {//access method for get name, return String
        return this.NAME;//access method for get name, return String
    }//access method for get name, return String

    public double getHp () {//access methd of get Hp, return double
        return this.healthPoint;//return
    }//end

    public int getBasicHit (){//access method ofr basi hit, return int
        return this.basicHit;//return 
    }//end

    public void editCritDamage (double a){//edit method for crit damage, no return
        this.critDamage = a;//set cd to the input
    }//end

    public double getCritDamage (){//access methdo for crit damage, return double
        return this.critDamage;//return
    }//end

    public double getArmor (){//access method for armor, return double
        return this.armor;//return armor
    }//end

    public void editHP (double amount) {//edit method for hp, no return
        this.healthPoint += amount;//edit method for hp, no return
        if (this.healthPoint > this.MAX_HP){//edit method for hp, no return
            this.healthPoint = MAX_HP;//edit method for hp, no return
        }//edit method for hp, no return
    }//edit method for hp, no return

    public void maxHp (){
        this.healthPoint = MAX_HP;
    }

    public void hit (double amount){//dit hp, no return
        this.healthPoint -= amount;//dit hp, no return
        if (this.healthPoint < 0) this.healthPoint = 0;//dit hp, no return
    }//dit hp, no return


    public void addCloth (int add){//no return, add armor
        this.armor += add;//add armor
    }//end

    public void moveUp (){//move , no return 
        this.x--;//move , no return 
    }//move , no return 

    public void moveDown (){//move , no return 
        this.x++;//move , no return 
    }//move , no return 

    public void moveLeft (){//move , no return 
        this.y--;//move , no return 
    }//move , no return 

    public void moveRight (){//move , no return 
        this.y++; //move , no return 
    }//move , no return 

    public void moveTo (int x0, int y0){//no return type, move livingThing to
        this.x = x0;//move
        this.y = y0; //move by change coodidion
    }//end

    /*public void attack (Character o) {};
    public void attack (Monster o) {};*/

    

    protected abstract boolean isCriticalHit ();//absrtact boolean class, return is critical hit

    public boolean isInAttackRange (int input_x, int input_y){//return boolean, used for finding the livingThing in the attack range
        return (Math.abs(Math.sqrt(Math.pow((input_x - x), 2) + Math.pow((input_y - y), 2))) > this.attackRange);//return
    }//end

    public BufferedImage getSkin (){//return BufferedImage, access method to get skin
        return this.skin;//return
    }//end

    public void changeWeapon (Weapon o){//change weapon to, no return
        this.weapon = o;//chage weapon to
    }//end

    public Weapon getWeapon (){//get weapon, return weapon
        return this.weapon;//return weapon
    }//end

    public int getX () {//get x coodition, return int
        return this.x;//return coodition
    }//end

    public int getY () {//get y coodition, return int
        return this.y;//return coodiiton
    }//end

    public void switchWeaponTO (Weapon o){//no return type, switch weapon (not be used)
        this.weapon = o;//change weapon
    }//end

    public int getAtRange (){//return int, access method
        return this.attackRange;//return attakc range
    }//end

    @Override
    public String toString (){//to string return string
        return (this.NAME + " " + this.healthPoint + " " + this.MAX_HP + " " + this.critDamage + " " + this.attackRange + " " + this.armor + " " + this.basicHit + " " + this.imagePath
            + " " + this.x + " " + this.y);//return
    }
    //String inputName, double inputHP,  double inputMAX_HP, double inputCD, int inputAD, int inputArmor,  int InputBH, String inputImagePath, 
        // int inputX, int inputY
}