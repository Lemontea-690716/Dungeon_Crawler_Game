/* Lemontea-690716
    29/May/2026
    tfor teloport in the map
 */

public class TeleportationAnchor extends Block implements TAAble{//teloportatioanchor class
    private boolean opened;//is the telp tation opened

    public TeleportationAnchor (int inputColor, int inputSpeed, boolean inputAllowsPass){//constructor, no return
       super(inputColor, inputSpeed, inputAllowsPass,false);//constructor, no return
       this.itIsOpenable();
       this.changtType(2);
       this.opened = false;//constructor, no return
    }//constructor, no return
    
    @Override//orerride anouce
    public void open (){//change method, no return type
        this.opened = true;//set open to true
    }//end

    @Override
    public boolean isOpened (){//access method, return boolean
        return this.opened;//return 
    }//end

    @Override//override anouce
    public void teleport () {//not be used
        
    }//not be used
}//end