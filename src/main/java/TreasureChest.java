/* Lemontea-690716
    29/May/2026
    containing items
 */

public class TreasureChest extends Block implements TCAble{//item
    private Package pack;//package
    private boolean opened;//is opened

    public TreasureChest (int inputColor, int inputSpeed, Package o){//constructor, no return type
        super(inputColor, inputSpeed, false,false,o);//constructor, no return type
        this.itIsOpenable();
        this.changtType(3);
        this.pack = new Package ();//constructor, no return type
        this.pack = o;//constructor, no return type
    }//end

    @Override
    public void add (Item o, int num){//add item to the box, no return type
        this.pack.add(o,num);//add
    }//end


    @Override
    public void open (Character o){//open. once it is opened, all items will be in the character's package
        this.opened = true;//set it to is opened
        pack.move(o.getPackage());//move everything to character's package
        pack.clear();//clear this pacakge
    }//end
    
    @Override
    public boolean isOpened (){//access method, return boolean
        return this.opened;//return
    }//end

    @Override
    public Package getPackage (){//access method, return package
        return this.pack;//return
    }//end
}//end