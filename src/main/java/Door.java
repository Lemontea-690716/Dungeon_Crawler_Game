/* Leamontea-690716
 */

public class Door extends Block implements DoorAble{//Door class
    String key;//the name of item that required to open the door

    public Door (int inputColor, int inputSpeed, boolean inputAllowsPass, boolean inputIsDangerous, String inputKey){//constructor will full fields
        super(inputColor,inputSpeed,false,false);//super
        key = inputKey;//sign
        this.itIsOpenable(); //set the openable to true
    }//end

    @Override//override anoucement
    public void open (Character o){//used to open thedoor, no return type
        if (o.getPackage().search(key) != -1) {//if there is key in character's package
            changePass();//change it to passable
            System.out.println("Door opened successfully with " + key + "!");//output the result
        } else {//if there isn't the key in character's package
            System.out.println("The door is locked. You need: " + key);//output the result
            System.out.println("Current items: \n" + o.packageString());//output the result
        }//end
    }//end
}//end