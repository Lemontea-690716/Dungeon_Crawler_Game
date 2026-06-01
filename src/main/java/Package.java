/*Lemontea-690716
 */
import java.util.*;

public class Package {
    private final ArrayList <ClassOfItems> itemList;

    public Package (){
        this.itemList = new ArrayList <>();
    }

    public Package (ArrayList <ClassOfItems> list) {
        this.itemList = list;
    }

    public void add (Item newItem, int num){
        for (ClassOfItems o : itemList) {
            if (o.getName().equals(newItem.getName())) {
                for (int i = 0; i < num; ++i) {
                    o.addOneMore();
                }
                return;
            }
        }
        ClassOfItems itemClass = new ClassOfItems(newItem);
        for (int i = 1; i < num; ++i) {
            itemClass.addOneMore();
        }
        itemList.add(itemClass);
    }

    public void add (Item newItem){
        for (ClassOfItems o : itemList) {
            if (o.getName().equals(newItem.getName())) {
                o.addOneMore();
                return;
            }
        }
        itemList.add(new ClassOfItems(newItem));
    }

    public void add (ClassOfItems o){
        for (ClassOfItems existing : itemList) {
            if (existing.getName().equals(o.getName())) {
                for (int i = 0; i < o.getAmount(); ++i) {
                    existing.addOneMore();
                }
                return;
            }
        }
        itemList.add(o);
    }

    public int size() {
        return this.itemList.size();
    }

    public ClassOfItems get (int position){
        return this.itemList.get(position);
    }

    public void set (int position, ClassOfItems o) {
        itemList.set(position,o);
    }

    public void sortInAmount (){
        for (int i = itemList.size() - 1; i > 0; --i){
            for (int j = 0; j < i; ++j){
                if (itemList.get(j).getAmount() > itemList.get(j + 1).getAmount()){
                    ClassOfItems temp = itemList.get(j);
                    itemList.set(j, itemList.get(j + 1));
                    itemList.set(j + 1, temp);
                }
            }
        }
    }

    public int search (String str){
        for (int i = 0; i < this.itemList.size(); ++i){
            if (this.itemList.get(i).getName().equals(str)) return i;
        }
        return -1;
    }

    public boolean contains (ClassOfItems o){
        return this.itemList.contains(o);
    }

    public void move (Package o){
        for (ClassOfItems item : itemList) {
            o.add(item);
        }
    }

    public void clear (){
        this.itemList.clear();
    }

    @Override
    public String toString (){
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < this.itemList.size(); ++i){
            str.append(itemList.get(i)).append("\n");
        }
        return str.toString();
    }
}