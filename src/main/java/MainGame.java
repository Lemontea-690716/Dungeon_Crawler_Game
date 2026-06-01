/* Lemontea-690716
    29/May/2026
    Main Game logic part
 */

import java.awt.*;//header
import java.awt.event.ActionEvent;//header
import java.awt.event.ActionListener;//header
import java.awt.event.KeyAdapter;//header
import java.awt.event.KeyEvent;//header
import java.awt.event.MouseAdapter;//header
import java.awt.event.MouseEvent;//header
import java.awt.image.BufferedImage;//header
import java.io.File;//header
import java.io.FileNotFoundException;//header
import java.io.IOException;//header
import java.io.PrintStream;//header
import java.util.ArrayList;//header
import javax.imageio.ImageIO;//header
import javax.swing.AbstractAction;//header
import javax.swing.BorderFactory;//header
import javax.swing.BoxLayout;//header
import javax.swing.JButton;//header
import javax.swing.JComponent;//header
import javax.swing.JFrame;//header
import javax.swing.JLabel;//header
import javax.swing.JOptionPane;//header
import javax.swing.JPanel;//header
import javax.swing.JScrollPane;//header
import javax.swing.JTextField;//header
import javax.swing.KeyStroke;//header
import javax.swing.Timer;//header



public class MainGame {//actual game part
    private static int centerOfView_x = 47;//global variable
    private static int centerOfView_y = 45;//global variable
    private static Character character;//global variable
    //new Character("Moine",3000, 3000, 160, 4, 10, 100, "Images\\Characters\\Moine.png", 47, 45);
    private static ArrayList <Monster> monsterList = new ArrayList <> ();//global variable
    private static final int WIDTH = 130;//global variable
    private static final int HEIGHT = 107;//global variable
    private static Block [] blocks = new Block [WIDTH * HEIGHT];//GUI for the actual game
    private static JLabel hpLabel;//global variable
    private static boolean isGameOver = false;//global variable
    private static int killedMonster = 0;

    /*private static Item sward = new Item("Sward","Images\\Sword.png");//add sward to Item
    private static ClassOfItems swardClassOfItems = new ClassOfItems(sward,6);//add sward to Item
    private static Item magicWeapon = new Item ("Sward","Images\\MagicWeapon.png");//add magicWeapon to Item
    private static ClassOfItems magicWeaponClassOfItems = new ClassOfItems(magicWeapon,8);//add magicWeapon to Item
    private static Item book = new Item ("Book","Images\\Book.png");//add book to Item
    private static ClassOfItems bookClassOfItems = new ClassOfItems(book,3);//add book to Item
    private static Item key = new Item ("Key","Images\\Book.png");//add key to Item
    private static ClassOfItems keyClassOfItems = new ClassOfItems(key,5);//add key to Item
    */

    public static void main (String [] args) throws IOException{//GUI for the actual game
        ActualGame(new Character("Moine",3000, 3000, 160, 4, 10, 100, "src\\main\\resources\\images\\characters\\Moine.png", 47, 45), null);//GUI for the actual game
    }//GUI for the actual game

    public static void ActualGame (Character mainCharacter, ArrayList <Monster> monsters) throws IOException{//GUI for the actual game
        if (mainCharacter != null) character = mainCharacter;//GUI for the actual game
        if (monsters != null) {
            monsterList = monsters;
        } else {
            monsterList.clear(); // 确保开始新游戏前清空之前的怪物
            addMonster();
        }
        centerOfView_x = character.getX();
        centerOfView_y = character.getY();
        /*character.pickUpClassItem(keyClassOfItems);//GUI for the actual game
        character.pickUpClassItem(bookClassOfItems);//GUI for the actual game
        character.pickUpClassItem(magicWeaponClassOfItems);//GUI for the actual game
        character.pickUpClassItem(swardClassOfItems);//GUI for the actual game
        */

        JFrame frame = new JFrame ("MainMenu");//GUI for the actual game
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//GUI for the actual game
        frame.setUndecorated(true); //GUI for the actual game
        frame.setSize(1000, 500);//GUI for the actual game
        frame.setLocationRelativeTo(null);//GUI for the actual game
        frame.setVisible(true);

        // Register ESC key on root pane so it works regardless of component focus
        frame.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)//GUI for the actual game
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "quit");//GUI for the actual game
        frame.getRootPane().getActionMap().put("quit", new AbstractAction() {//GUI for the actual game
            @Override//GUI for the actual game
            public void actionPerformed(ActionEvent e) {//GUI for the actual game
                quit(frame);//GUI for the actual game
            }//GUI for the actual game
        });//GUI for the actual game
        frame.getContentPane().setBackground(Color.BLACK);//GUI for the actual game

        JPanel panel = new JPanel();//GUI for the actual game
        panel.setLayout(new FlowLayout(FlowLayout.CENTER));//GUI for the actual game
        

        //Block [] blocks = new Block [WIDTH * HEIGHT];//GUI for the actual game
        int [] rawsPixals = new int [WIDTH * HEIGHT];//GUI for the actual game
        BufferedImage map = ImageIO.read(new File("src\\main\\resources\\images\\map\\MainMap.png"));//GUI for the actual game

        map.getRGB (0,0, 130, 107, rawsPixals, 0, 130);//GUI for the actual game
        //List<Monster> monsterList = new ArrayList<>();//GUI for the actual game
        /*int birth_point_x = 45;//GUI for the actual game
        int birth_point_y = 47;*/
        for (int i = 0; i < 130*107; ++i){//GUI for the actual game
            int currentRGB = rawsPixals[i] & 0x00FFFFFF;//GUI for the actual game
            blocks[i] = switch (currentRGB){//GUI for the actual game
                case 0xed1c24 -> {//GUI for the actual game
                    blocks[i] = new Block(0xED1C24, 50, true,false);//GUI for the actual game
                    /*birth_point_x = i / WIDTH;//GUI for the actual game
                    birth_point_y = i % WIDTH;*///GUI for the actual game
                    yield new Block(0xED1C24, 50, true,false);//GUI for the actual game
                }//GUI for the actual game

                case 0xF5E49C -> {//GUI for the actual game
                    yield new Block(0xF5E49C, 50, true,false);//GUI for the actual game
                }//GUI for the actual game

                case 0xFF7E00 -> {//orange
                    yield new Block(0xFF7E00, -1, false,false);//GUI for the actual game
                }//GUI for the actual game
                
                case 0x2F3699 -> {//dark blue
                    yield new TeleportationAnchor(0x2F3699, 50, true);//GUI for the actual game
                }

                case 0x990030 -> {//monsters
                    yield new Block(0x990030, 50, true,false);//GUI for the actual game
                }//GUI for the actual game

                case 0x1D1C24 -> {//GUI for the actual game
                    yield new Block();//GUI for the actual game
                }//GUI for the actual game

                case 0XFFA3B1 -> {//GUI for the actual game
                    int x = i / WIDTH;
                    int y = i % WIDTH;
                    // 使用 getPackage(x, y) 来填充预设的物品
                    yield new TreasureChest(0XFFA3B1, 50, getPackage(x, y));
                }//GUI for the actual game

                case 0xB5A5D5 -> {//GUI for the actual game
                    yield new Block (0xB5A5D5,50,true,false);//GUI for the actual game
                }//GUI for the actual game

                case 0xE5AA7A -> {//door
                    int x = i / WIDTH;
                    int y = i % WIDTH;
                    yield new Door (0xE5AA7A, 50, true,false,generateDoor(x, y));//GUI for the actual game
                }//GUI for the actual game

                case 0x709AD1 -> {//GUI for the actual game
                    yield new Block (0x709AD1, 50, true,false);//GUI for the actual game
                }//GUI for the actual game

                case 0x4D6DF3 -> {//GUI for the actual game
                    yield new Block(0x4D6DF3,50,true,false);//GUI for the actual game
                }//GUI for the actual game

                case 0x6F3198 -> {//GUI for the actual game
                    yield new Block(0x6F3198,50,true,true);//GUI for the actual game
                }//GUI for the actual game

                case 0x22B14C -> {//GUI for the actual game
                    yield new Block(0x22B14C,50,false,false);//GUI for the actual game
                }//GUI for the actual game

                default -> {//GUI for the actual game
                    yield new Undeveloped ();//GUI for the actual game
                }//GUI for the actual game
            };//GUI for the actual game
        }//GUI for the actual game

        loadMap(blocks, frame, centerOfView_x, centerOfView_y);//load map 

        frame.addKeyListener(new KeyAdapter() {//frame for keyboard input
            @Override//anoucement 
            public void keyPressed(KeyEvent e){//key pressing method, no return type
                if (isGameOver) return;//if the game is over than stop
                int keyCode = e.getKeyCode();//set the key codejust for better compare

                switch (keyCode){//switch for different keyboard input
                    case KeyEvent.VK_W -> move(1,blocks); // up
                    case KeyEvent.VK_S -> move(2,blocks);  // down
                    case KeyEvent.VK_A -> move(3,blocks); // left
                    case KeyEvent.VK_D -> move(4,blocks); // right
                    case KeyEvent.VK_E -> loadPackage(frame, blocks); //open the package frame
                    case KeyEvent.VK_F -> open();//open what ever the box or the door
                    case KeyEvent.VK_ESCAPE -> quit(frame);//if press exc, exit 
                    default -> { /* ignore it, no exceptions is thrown */ }
                }//end 
        
                if (keyCode != KeyEvent.VK_E){//if the key press is not E where the user is not opening the package
                    loadMap(blocks, frame, centerOfView_x, centerOfView_y);//refresh the screen
                    frame.getContentPane().revalidate();//refresh the screen
                    frame.getContentPane().repaint();//refresh the screen
                    frame.requestFocusInWindow(); //refresh the screen
                }//end of if

                System.out.println("Position: " + character.getX() + "," + character.getY());//outpu the position after each moving
                System.out.println("HP:" + character.getHp());//output the hp after each moving
            }//end
        });//end of addKeyListener
        
        for (Monster e : MainGame.monsterList) {//output the positon of monsters
            System.out.println(e.getX() + " , " + e.getY());//output the positon of monsters
        }//output the positon of monsters
        for (Monster e3 : MainGame.monsterList){//output is monsters every
            System.out.println(e3.isItAngery());//output is monsters every
        }//output is monsters every

        

        Timer timer = new Timer (500, e -> {//Timer what always work as long as the game keeps going
            boolean isAMonsterAnger = false;//set no monster is angery
            int currentPosition = centerOfView_x * WIDTH + centerOfView_y;//calcualte the position of the character in the blocks array

            if (currentPosition >= 0 && currentPosition < blocks.length && blocks[currentPosition].isDangerous()) {//if it is on dangerous block
                character.editHP(-200);//character lost 200 hp

                loadMap(blocks, frame, centerOfView_x, centerOfView_y);//refresh the screen
                frame.getContentPane().revalidate();//refresh the screen
                frame.getContentPane().repaint();//refresh the screen
            }

            if(character.getHp() <= 0 && !isGameOver){//if the character is die
                die(frame);//call the die method
                ((Timer) e.getSource()).stop();//timer stop
            }//end

            for (Monster e3 : MainGame.monsterList){//cgecking the situations of monsters
                if (e3.anger(character.getX(), character.getY())) {//if chracter entered its angery range
                    isAMonsterAnger = true;//there is a monster in anger
                    e3.changeIsAngry();//set that monster is angery
                    e3.attackTo(character);//attack to character
                    System.out.println(Math.abs(character.getX() - e3.getX()) + "," + e3.getAR());//output 
                }//end of if
                if (e3.isItAngery() && e3.getName().contains("soiler")){//if it is normal monster
                    //System.out.println("Anger!");
                    isAMonsterAnger = true; // reflesh as long as there is a monster in angery
                    if (character.getX() < e3.getX()) e3.moveUp();//move 
                    else if (character.getX() > e3.getX()) e3.moveDown();//move 
                    if (character.getY() < e3.getY()) e3.moveLeft();//move 
                    else if (character.getY() > e3.getY()) e3.moveRight();//move 
                }//move 
                else if (e3.isItAngery() && e3.getName().equals("boss")){
                    isAMonsterAnger = true; // reflesh as long as there is a monster in angery
                    if (character.getX() < e3.getX() && character.getY() < e3.getY()) {e3.moveUp();e3.moveLeft();}//move 
                    else if (character.getX() < e3.getX() && character.getY() > e3.getY())  {e3.moveUp();e3.moveRight();}//move 
                    else if (character.getX() < e3.getX() && character.getY() == e3.getY())  {e3.moveUp();}//move 
                    else if (character.getX() > e3.getX() && character.getY() < e3.getY()) {e3.moveDown();e3.moveLeft();}//move 
                    else if (character.getX() > e3.getX() && character.getY() > e3.getY()) {e3.moveDown();e3.moveRight();}//move 
                    else if (character.getX() > e3.getX() && character.getY() == e3.getY()) {e3.moveDown();}//move 
                    else if (character.getX() == e3.getX() && character.getY() < e3.getY()) {e3.moveLeft();}//move 
                    else if (character.getX() == e3.getX() && character.getY() > e3.getY()) {e3.moveRight();}//move 
                    else if (character.getX() == e3.getX() && character.getY() == e3.getY()) {}//move 
                }//end
            }//end
            
            MainGame.monsterList.removeIf(m -> {//if the monster is die
                if (m.getHp() <= 0) {//if the monster is die
                    m.getLoot().move(character.getPackage()); // move the loot from him to the character
                    character.editCritDamage(20);//add crit damage 20
                    System.out.println("Got loot from " + m.getName() + "!");//output
                    System.out.println("Current Package: " + character.packageString());//output
                    return true;//stop
                }//end of if
                return false;//stop 
            });//end of remove of

            int idx = centerOfView_x * WIDTH + centerOfView_y;//calcualte the positon of the character in the array

            if (blocks[idx] instanceof TeleportationAnchor) character.maxHp();//if the character stands on certen block, then max his hp

            if (isAMonsterAnger) {//if there is a monster in angery
                loadMap(blocks, frame, centerOfView_x, centerOfView_y);//reflesh the screen
                frame.getContentPane().revalidate();//reflesh the screen
                frame.getContentPane().repaint();//reflesh the screen
            }//reflesh the screen

            if (centerOfView_x == 17 && centerOfView_y == 18) win (frame);//if the chracter enter a certen block, then he wil

        });//end of timer
        timer.start();//tiemr starts

    }//end

    private static void loadPackage (JFrame frame, Block[] blocks){//load the interface of itmes, no return
        frame.getContentPane().removeAll();//remove everything from prevous view

        JPanel container = new JPanel(new BorderLayout());//create the panel for now
        container.setBackground(Color.DARK_GRAY);//set the background to dark gray

        JPanel packagePanel = new JPanel(new GridLayout(0, 1, 5, 5));//create the panel
        packagePanel.setBackground(Color.DARK_GRAY);//set the panel to dark gray
        packagePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));// set the postion of the panel

        for (int i = 0; i < character.getPackage().size(); ++i){//output all items
            JLabel label = new JLabel(character.getPackage().get(i).getName() + " x" + character.getPackage().get(i).getAmount());//declare Label for Item X amount
            label.setFont(new Font("Microsoft YaHei", Font.BOLD, 16));//set the info of the words
            label.setForeground(Color.WHITE);//the color of words are while
            packagePanel.add(label);//add the labels, which is the item
        }

        JScrollPane scrollPane = new JScrollPane(packagePanel);//package interface
        scrollPane.setBorder(BorderFactory.createTitledBorder("Package"));//package interface

        JButton sortByAmountBtn = new JButton("Sort by amount");//package interface
        JButton searchBtn = new JButton("Search");//package interface
        JButton returnBtn = new JButton("Back");//package interface

        JTextField inputField = new JTextField(15);//package interface
        inputField.setFont(new Font("Microsoft YaHei", Font.PLAIN, 14));//package interface

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));//package interface
        controlPanel.setBackground(Color.DARK_GRAY);//package interface
        controlPanel.add(sortByAmountBtn);//package interface
        controlPanel.add(inputField);//package interface
        controlPanel.add(searchBtn);//package interface
        controlPanel.add(returnBtn);//package interface

        JPanel resultPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));//package interface
        resultPanel.setBackground(Color.DARK_GRAY);//package interface
        resultPanel.setBorder(BorderFactory.createTitledBorder("Search Result"));//package interface

        JLabel resultLabel = new JLabel(" ");//package interface
        resultLabel.setForeground(Color.WHITE);//package interface
        resultPanel.add(resultLabel);//package interface

        sortByAmountBtn.addActionListener(e -> {//package interface
            character.getPackage().sortInAmount();//package interface
            packagePanel.removeAll();//package interface
            for (int i = 0; i < character.getPackage().size(); ++i) {//package interface
                JLabel label = new JLabel(character.getPackage().get(i).getName() + " x" + character.getPackage().get(i).getAmount());//package interface
                label.setFont(new Font("Microsoft YaHei", Font.BOLD, 16));//package interface
                label.setForeground(Color.WHITE);//package interface
                packagePanel.add(label);//package interface
            }//package interface
            packagePanel.revalidate();//package interface
            packagePanel.repaint();//package interface
        });//package interface

        searchBtn.addActionListener(new ActionListener() {//package interface
            @Override//Override anoucement
            public void actionPerformed(ActionEvent e) {//package interface
                String userInput = inputField.getText().trim();//package interface
                if (userInput.isEmpty()) {//package interface
                    JOptionPane.showMessageDialog(frame, "Input can't be empty!", "Hint", JOptionPane.WARNING_MESSAGE);//package interface
                } else {//package interface
                    int num = character.getPackage().search(userInput);//package interface
                    if (num == -1) {//package interface
                        resultLabel.setText("Not found");//package interface
                    } else {//package interface
                        resultLabel.setText("At position " + num);//package interface
                    }//package interface
                    resultPanel.revalidate();//package interface
                    resultPanel.repaint();//package interface
                }//package interface
            }//package interface
        });//package interface

        returnBtn.addActionListener(e -> {//package interface
            loadMap(blocks, frame, centerOfView_x, centerOfView_y);//package interface
            frame.getContentPane().revalidate();//package interface
            frame.getContentPane().repaint();//package interface
            frame.requestFocusInWindow();//package interface
        });//package interface

        container.add(controlPanel, BorderLayout.NORTH);//package interface
        container.add(scrollPane, BorderLayout.CENTER);//package interface
        container.add(resultPanel, BorderLayout.SOUTH);//package interface
        frame.add(container);//package interface

        frame.revalidate();//reflesh the screen
        frame.repaint();//reflesh the screen
    }

    private static void loadMap (Block [] blocks, JFrame frame, int centerOfView_x, int centerOfView_y){//load map, no return type
        int rows = 20, cols = 40;//the amount of block on the screen
        frame.getContentPane().removeAll();//remove everything from the prevous screen
        frame.setLayout(new GridLayout(/*rows, cols*/));//set the frame

        JPanel mapPanel = new JPanel(new GridLayout(rows, cols));//set the frame

        for (int i = 0; i < rows; ++i){//transform the map from block to the rectanges on the screen
            for (int j = 0; j < cols; ++j){//transform the map from block to the rectanges on the screen
                JPanel square = new JPanel();//transform the map from block to the rectanges on the screen

                square.setPreferredSize(new Dimension(15,15));//transform the map from block to the rectanges on the screen
                int mapX = centerOfView_x + (i - rows / 2);//transform the map from block to the rectanges on the screen
                int mapY = centerOfView_y + (j - cols / 2);//transform the map from block to the rectanges on the screen
                if (i == rows/2 && j == cols/2) {//if this block is on the center of the screen
                    square.setBackground(Color.RED);//output rend
                    JLabel label = new JLabel (character.getName().substring(0,1));///output the first letter of the chracter name
                    square.add(label);//output rend
                }//transform the map from block to the rectanges on the screen
                else if (isAMonster(mapX, mapY)) {//transform the map from block to the rectanges on the screen
                    square.setBackground(Color.PINK);//transform the map from block to the rectanges on the screen
                    final Monster m = getMonster(mapX, mapY);//transform the map from block to the rectanges on the screen
                    if (m != null) {//if there is a monster on this block
                        JLabel label = new JLabel(m.getName().substring(0, 1) + m.getName().substring(m.getName().length()));//output it on the screen
                        square.add(label);//output it on the screen
                        square.addMouseListener(new MouseAdapter() {//output it on the screen
                            @Override//anoucement
                            public void mousePressed(MouseEvent e) {//attack
                                if (e.getButton() == MouseEvent.BUTTON1 && isInRange(m.getX(), character.getX(), m.getY(), character.getY(), character.getAtRange())) {
                                    //if the mouse is clicked on the monster
                                    character.attackTo(m);//attack to moster
                                }//end
                                System.out.println("HP:" + m.getHp());//output
                                System.out.println(m.getHp() <= 0);//output
                            }//end
                        });//end
                    }//end
                }//end
                else {//if it is not on the center 
                    if (mapX >= 0 && mapX < HEIGHT && mapY >= 0 && mapY < WIDTH){//if the block is neither on the center or no monster is angery
                        int num = mapX * WIDTH + mapY;//calcualte the position in blocks
                        square.setBackground(new Color(blocks[num].getColor()));//set the Panel to what it suppose to be
                    }//end
                }//end
                mapPanel.add(square);
            }//end 
        }//end

        
        JPanel statusPanel = new JPanel();//statu panel just for HP
        statusPanel.setBackground(new Color(0, 0, 0, 180)); // background
        statusPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5)); // background
        statusPanel.setBorder(javax.swing.BorderFactory.createLineBorder(Color.WHITE, 1)); // background

        String hpStr;//string fo rhp
        if (character == null){//if charcter is not founded
            hpStr = "Character not Found";//outpu chracter not found
        }//end
        else {//if the character is founded
            hpStr = Double.toString(character.getHp());//convert it to string
        }//end

        if (hpLabel == null){//if the hp label is null
            hpLabel = new JLabel(hpStr);//set it to the hp str
            String temp = character.getName();//get the name of the chracter
            hpLabel.setFont(new Font (temp,Font.BOLD,16));//set the character type and size
            hpLabel.setForeground(Color.GREEN);//set the background
        }
        else {//else 
            hpLabel.setText(hpStr);//set it to hpser
            if (character.getHp() <= 1000){//if it is lesss than 1000
                hpLabel.setForeground(Color.RED);//output it is red for warnning
            }//end
            else {//if it is greater than 1000
                hpLabel.setForeground(Color.GREEN);//chracter color green
            }//end of else
        }//end



        JPanel mainLayer = new JPanel();//output the panel for outputing the map
        mainLayer.setLayout(new LayoutManager() {//output the panel for outputing the map
            @Override public void addLayoutComponent(String name, Component comp) {}//output the panel for outputing the map
            @Override public void removeLayoutComponent(Component comp) {}//output the panel for outputing the map
            @Override public Dimension preferredLayoutSize(Container parent) { return mapPanel.getPreferredSize(); }//output the panel for outputing the map
            @Override public Dimension minimumLayoutSize(Container parent) { return mapPanel.getMinimumSize(); }//output the panel for outputing the map
            @Override public void layoutContainer(Container parent) {//output the panel for outputing the map
                mapPanel.setBounds(0, 0, parent.getWidth(), parent.getHeight());//output the panel for outputing the map
                statusPanel.setBounds(10, 10, 150, 40); //output the panel for outputing the map
            }//output the panel for outputing the map
        });//end
        
        statusPanel.add(hpLabel);//statu panel add hl pabel
        mainLayer.add(statusPanel); // add atatu panel
        mainLayer.add(mapPanel);    // add

        frame.add(mainLayer, BorderLayout.CENTER);// the map is at the center
        frame.requestFocusInWindow(); // the map is at the center
        frame.setVisible(true);//make the rame visible
    }//end 

    private static void move (int num, Block [] blocks){//moveing method, no return, for calclating the postion in the blocks arra
        switch (num){//different situaltion
            case 1 -> {//up
                if(blocks[(centerOfView_x - 1) * WIDTH + centerOfView_y].isAllowedPass()){//up
                    centerOfView_x--;//up
                    character.moveUp();//up
                }//up
            }//up
            
            case 2 -> {//down
                if (blocks[(centerOfView_x + 1) * WIDTH + centerOfView_y].isAllowedPass()) {//down
                    centerOfView_x++;//down
                    character.moveDown();//down
                }//down
            }//down

            case 3 -> {//left
                if (blocks[centerOfView_x * WIDTH + centerOfView_y - 1].isAllowedPass()) {//left
                    centerOfView_y--;//left
                    character.moveLeft();//left
                }//left
            }//left

            case 4 -> {//right
                if (blocks[centerOfView_x * WIDTH + centerOfView_y + 1].isAllowedPass()) {//right
                    centerOfView_y++;//right
                    character.moveRight();//right
                }//right
            }//right

            default -> throw new IllegalArgumentException ("Unknown key input");//deflat

           
        }//end
    }//end

        public static void win (JFrame frame){//the wil frame
        isGameOver = true;//game is over
        frame.getContentPane().removeAll();//remove everything
        JPanel quitPanel = new JPanel ();//panel
        quitPanel.setBackground(Color.LIGHT_GRAY);//gray background
        quitPanel.setLayout(new BoxLayout(quitPanel, BoxLayout.Y_AXIS));//set the pabel

        JLabel word = new JLabel ("You Are WIN!");//output 
        word.setFont(new Font("SansSerif", Font.PLAIN, 18));//set 
        quitPanel.add(word);//add

        JButton button2 = new JButton("Quit the word");//button for quit
        button2.addActionListener(e2 -> {//add action listener
            System.exit(0);//exit
        });//end

        JButton button3 = new JButton("Save");//button for saving
        button3.addActionListener(e3 -> {//add action listner
            saveToFile();//save to file
        });//end 

        quitPanel.add(button2);//add
        frame.add(quitPanel);//add
        frame.getContentPane().revalidate();//reflesh
        frame.getContentPane().repaint();//reflseh
    }

    public static void quit (JFrame frame){//same with the wil frame
        isGameOver = true;//same with the wil frame
        frame.getContentPane().removeAll();//same with the wil frame
        JPanel quitPanel = new JPanel ();//same with the wil frame
        quitPanel.setBackground(Color.LIGHT_GRAY);//same with the wil frame
        quitPanel.setLayout(new BoxLayout(quitPanel, BoxLayout.Y_AXIS));//same with the wil frame

        JLabel word = new JLabel ("You Quit!");//same with the wil frame
        word.setFont(new Font("SansSerif", Font.PLAIN, 18));//same with the wil frame
        quitPanel.add(word);//same with the wil frame

        JButton button2 = new JButton("Quit the word");//same with the wil frame
        button2.addActionListener(e2 -> {//same with the wil frame
            System.exit(0);//same with the wil frame
        });//same with the wil frame

        JButton button3 = new JButton("Save");//same with the wil frame
        button3.addActionListener(e3 -> {//same with the wil frame
            saveToFile();//same with the wil frame
        });//same with the wil frame

        JButton button4 = new JButton("Back");//same with the wil frame
        button4.addActionListener(e4 -> {//same with the wil frame
            loadMap(blocks, frame, centerOfView_x, centerOfView_y);//same with the wil frame
            frame.getContentPane().revalidate();//same with the wil frame
            frame.getContentPane().repaint();//same with the wil frame
            frame.requestFocusInWindow();//same with the wil frame
        });

        quitPanel.add(button2);//same with the wil frame
        quitPanel.add(button3);//same with the wil frame
        frame.add(quitPanel);//same with the wil frame
        frame.getContentPane().revalidate();//same with the wil frame
        frame.getContentPane().repaint();//same with the wil frame
    }//end

    public static void die (JFrame frame){//same with the wil frame
        isGameOver = true;//same with the wil frame
        frame.getContentPane().removeAll();//same with the wil frame
        JPanel quitPanel = new JPanel ();//same with the wil frame
        quitPanel.setBackground(Color.LIGHT_GRAY);//same with the wil frame
        quitPanel.setLayout(new BoxLayout(quitPanel, BoxLayout.Y_AXIS));//same with the wil frame

        JLabel word = new JLabel ("You Are Die!");//same with the wil frame
        word.setFont(new Font("SansSerif", Font.PLAIN, 18));//same with the wil frame
        quitPanel.add(word);//same with the wil frame

        JButton button2 = new JButton("Quit the word");//same with the wil frame
        button2.addActionListener(e2 -> {//same with the wil frame
            System.exit(0);//same with the wil frame
        });//same with the wil frame

        quitPanel.add(button2);//same with the wil frame
        frame.add(quitPanel);//same with the wil frame
        frame.getContentPane().revalidate();//same with the wil frame
        frame.getContentPane().repaint();//same with the wil frame
    }//end

    public static void addMonster (){//setting monsters, no reutrn
        monsterList.add(new Monster("soiler1", 300.0, 300.0, 30.0, 3, 0, 100, 0, "a", 47, 32, 3));//set monster to the list
        monsterList.add(new Monster("soiler", 300.0, 300.0, 30.0, 3, 10, 100, 0, "a", 69, 17, 3));//set monster to the list
        monsterList.add(new Monster("soiler", 300.0, 300.0, 30.0, 3, 10, 100, 0, "a", 69, 25, 3));//set monster to the list
        monsterList.add(new Monster("soiler", 300.0, 300.0, 30.0, 3, 10, 100, 0,"a", 76, 19, 3));//set monster to the list
        monsterList.add(new Monster("soiler", 300.0, 300.0, 30.0, 3, 10, 100, 0, "a", 103, 64, 3));//set monster to the list
        monsterList.add(new Monster("boss", 800.0, 800.0, 10.0, 7, 10, 100, 0, "a", 90, 95, 7));//set monster to the list
        monsterList.add(new Monster("boss", 800.0, 800.0, 10.0, 7, 10, 100, 0, "a", 17, 49,7));   //set monster to the list
    }

    public static boolean isAMonster (int x, int y){//calculate is there a monster, return boolean
        for (Monster e : MainGame.monsterList){//check all monsters
            if (x == e.getX() && y == e.getY()) return true;//if it is return true
        }//end
        return false;//return
    }//end

    public static Monster getMonster (int x, int y){//get monster at position (x,y), return monster
        for (Monster e : MainGame.monsterList){//get monster at position (x,y)
            if (x == e.getX() && y == e.getY()) return e;//get monster at position (x,y)
        }//get monster at position (x,y)
        return null;//get monster at position (x,y)
    }//get monster at position (x,y)

    public static boolean isInRange (int x0, int x1, int y0, int y1, int a){//calculate is the character (x0,y0) is in the range (whatever anger or attack) of monster (x1,y1)
        return (Math.abs(x0 - x1) <= a && Math.abs(y0 - y1) <= a);//return
    }//end

    public static void saveToFile (){//save to file , no return
        try {//try
            File file = new File ("src\\main\\resources\\texts\\World.txt");//file
            PrintStream file1 = new PrintStream (new File ("src\\main\\resources\\texts\\World.txt"));//load file
            file1.println(character);
            System.out.println(character.toString());
            for (Monster m : monsterList){
                file1.println(m);
            }
            file1.close();
        }
        catch (FileNotFoundException fileE) {
            fileE.printStackTrace();
        }
    }

    public static Package getPackage (int x, int y) {//set TC packages
        Package pack = new Package();//set TC packages
        pack.add(new ClassOfItems("Book",1));//set TC packages
        pack.add(new ClassOfItems(new Weapon("Sward",30,"Moine")));//set TC packages
        pack.add(new ClassOfItems("Key",1));//set TC packages
        pack.add(new ClassOfItems("Key",1));//set TC packages
        return pack; // 修复：返回填充了物品的 pack，而不是新的空 Package
    }//end

    public static void open (){//open what ever TC or Door, no return type
        int x = character.getX();//open
        int y = character.getY();//open
        for (int i = -1; i <= 1; ++i){//open
            for (int j = -1; j <= 1; ++j){//open
                int nx = x + i;//open
                int ny = y + j;//open
                if (nx >= 0 && nx < HEIGHT && ny >= 0 && ny < WIDTH) {//open
                    int idx = nx * WIDTH + ny;//open
                    if (blocks[idx] != null && blocks[idx].isOpenable()) {//open
                        if (blocks[idx] instanceof TreasureChest) {//open
                            ((TreasureChest) blocks[idx]).getPackage().move(character.getPackage());//open
                            ((TreasureChest) blocks[idx]).getPackage().clear();//open
                            System.out.println(character.packageString());//open
                        }//open
                        if (blocks[idx] instanceof Door) {//open
                            ((Door)blocks[idx]).open(character);//open
                        }//end
                    }//end
                }//end
            }//end
        }//end
    }//end

    public static String generateDoor (int x, int y){//generate the dor
        if (x == 17 && y == 25) return "KEY";//if it is the door after the final boss
        else return "key";//normal door
    }//end
}//end