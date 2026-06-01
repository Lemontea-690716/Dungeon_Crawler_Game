/* Leamontea-690716
 */

public class Item {
    private final String name;
    /*private final BufferedImage image;
    private final String imageAddress;
    */

    public Item (String inputName /*, String inputImage */ ){
        this.name = inputName;
        /*this.imageAddress = inputImage;
        this.image = loadSkin(inputImage);
        */
    }

    /*private BufferedImage loadSkin (String path) {
        try {
            // 从文件系统或资源文件夹读取
            return ImageIO.read(new File(path));
        } catch (IOException e) {
            System.out.println("Wrong: Can't load image " + path);
            System.out.println(" ");
            return null;
        }
    }
    */

    public void addToPackage (Package o){
        o.add(this);
    } 

    public String getName (){
        return this.name;
    }

    /*public BufferedImage getImage (){
        return this.image;
    }

    public String getImageAddress (){
        return this.imageAddress + " Item Class";
    }
    */
}