/* Leamontea-690716
 */

public class ClassOfItems {
    private final Item item;
    private int amount;

    public ClassOfItems (Item inputItem){
        this.item = inputItem;
        this.amount = 1;
    }

    public ClassOfItems (String inputItemName, int inputAmount){
        this.item = new Item (inputItemName);
        this.amount = inputAmount;
    }

    public ClassOfItems (Weapon inputWeapon){
        this.item = inputWeapon;
        this.amount = 1;
    }

    public void addOneMore (){
        this.amount += 1;
    }

    public Item getItemType (){
        return this.item;
    }

    public String getName (){
        return this.item.getName();
    }

    public int getAmount (){
        return this.amount;
    }

    public void clear () {
        this.amount = 0;
    }

    @Override
    public String toString () {
        return this.item.getName() + " " + this.amount;
    }
}