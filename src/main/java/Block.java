/* Leamontea-690716
    29/May/2026
    the basic unit of the map
 */
public class Block {//block class
    protected int color;//color of Block
    private final int speed;//speed of living things on this block
    private boolean allowsPass;//allows pass or now
    private final boolean IS_DANGEROUS;//is dangerous or not
    private boolean openable;//allows open or not
    private int type;//what type is it
    //private Package pack;

    public Block (int inputColor, int inputSpeed, boolean inputAllowsPass, boolean inputIsDangerous){//constructor with all fields, no return type
        this.color = inputColor;//assign the field
        this.speed = inputSpeed;//assign the field
        this.allowsPass = inputAllowsPass;//assign the field
        this.IS_DANGEROUS = inputIsDangerous;//assign the field
        openable = false;//assign the field
        this.type = 1;//assign the field
        //this.pack = null;
    }//assign the field

        public Block (int inputColor, int inputSpeed, boolean inputAllowsPass, boolean inputIsDangerous, Package Ipack){//constucter with no fields, no return type
        this.color = inputColor;//assign the field
        this.speed = inputSpeed;//assign the field
        this.allowsPass = inputAllowsPass;//assign the field
        this.IS_DANGEROUS = inputIsDangerous;//assign the field
        openable = false;//assign the field
        this.type = 1;//assign the field
        //this.pack = Ipack;
    }//assign the field

    public Block () {//constucter with no fields, no return type
        this.color = 0x000000;//assign the field
        this.speed = -1;//assign the field
        this.allowsPass = false;//assign the field
        this.IS_DANGEROUS = false;//assign the field
        this.openable = false;//assign the field
        this.type = 1;//assign the field
    }//assign the field

    /*private BufferedImage loadImage (String path){
        try {
            // 从文件系统或资源文件夹读取
            return ImageIO.read(new File(path));
        } catch (IOException e) {
            System.out.println("Wrong: can not load block's image " + path);
            return null;
        }
    }*/

    /*public BufferedImage getImage (){
        return this.image;
    }*/

    public int getColor () {//access method, return int
        return this.color;//return
    }//end

    public int getSpeed (){//access method, return int
        return this.speed;//return
    }//end

    public boolean isAllowedPass (){//access method, return boolean
        return this.allowsPass;//return
    }//end

    public boolean isDangerous (){//access method, return boolean
        return this.IS_DANGEROUS;//return
    }//end

    public boolean isOpenable () {//access method, return boolean
        return this.openable;//return openable
    }//end

    public void itIsOpenable (){//change method, no reutrn, only for TC and TT
        this.openable = true;//change the block to is openabce, only for TC and TT
    }//end

    public int getType (){//access method, return int
        return this.type;//return
    }//end

    public void changtType (int inputType) {//change method, no return type
        this.type = inputType;//return
    }//end

    public void changePass (){//change method, no return type
        this.allowsPass = true;//return
        this.color = 0xF5E49C; // 变成地面颜色 (路径颜色)
    }//end
}//end