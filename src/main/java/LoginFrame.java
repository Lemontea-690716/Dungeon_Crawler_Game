/* Lemontea-690716
    29/May/2026
    main menu of the game
 */

import java.awt.*;//header
import java.awt.event.ActionEvent;//header
import java.awt.event.ActionListener;//header
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;//header
import javax.swing.*;


public class LoginFrame {//header
    private static String selectedCharacter;//globol variable
    public static void main (String [] args) throws IOException{//header
        JFrame frame = new JFrame("The Chasm v1.0");//frame
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//declareing frame
        frame.setSize(1000, 500);//declareing frame
        frame.setLocationRelativeTo(null);//declareing frame
        frame.setVisible(true);//declareing frame
        frame.getContentPane().setBackground(Color.BLACK);//declareing frame

        
        JPanel panel = new JPanel();//declareing panel
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));//declareing panel
        panel.setBackground(Color.DARK_GRAY);//declareing panel

        ImageIcon icon = new ImageIcon("src\\main\\resources\\images\\background\\Background_Image.png");//loading image
        
        JLabel background = new JLabel(icon);//loading image
        background.setLayout(new BoxLayout(background, BoxLayout.Y_AXIS));//loading image

        JButton startBtn = createMenuButton(" ");//button for stat button
        JButton quitBtn = createMenuButton(" ");//button for setting button
        JButton loadBtn = createMenuButton(" ");//button for loading file button

        // 1. Turn off the automatic layout
        background.setLayout(null); //backgroud

        // 2. Set the exact position for each button
        // setBounds(x, y, width, height)
        startBtn.setBounds(625, 465, 295, 55);    // set button
        quitBtn.setBounds(625, 615, 295, 55); // set button
        loadBtn.setBounds(625, 550, 295, 55);     // set button
        makeButtonTransparent(startBtn);// set button
        makeButtonTransparent(loadBtn);// set button
        makeButtonTransparent(quitBtn);// set button


        // 5. Add Logic to Buttons
        startBtn.addActionListener(e -> {//if the start button is been clicked
            System.out.println("Starting Game...");//output stating game
            frame.getContentPane().removeAll();//remvoe all elements

            JLabel titleLabel = new JLabel ("Chracter Selection",JLabel.CENTER);//new label
            titleLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));//set label
            titleLabel.setForeground(Color.WHITE);//set label
            titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));//set label
            panel.setLayout(new BorderLayout());//set label
            panel.setBackground(Color.DARK_GRAY);//set label
            panel.add(titleLabel, BorderLayout.NORTH);//set label

            JButton quitBtn2 = createMenuButton("Quit");//set quit button
            quitBtn2.setBackground(Color.BLACK);//set quit button
            quitBtn2.setForeground(Color.WHITE); //set quit button
            quitBtn2.addActionListener(e2 -> {//action listener for quit button
                System.exit(0);//quit 
            });//end

            JButton gidBtn = createMenuButton("Guide");
            gidBtn.setBackground(Color.BLACK);//set quit button
            gidBtn.setForeground(Color.WHITE); //set quit button
            gidBtn.addActionListener(e2 -> {//action listener for quit button
                outputGuide(); 
            });//end

            JButton strnBtn = createMenuButton("Start");//create menu button
            strnBtn.setBackground(Color.BLACK);//set
            strnBtn.setForeground(Color.WHITE); //set

            JPanel buttonContainer = new JPanel(new GridLayout(1, 3, 20, 0));//set button
            buttonContainer.setBackground(Color.DARK_GRAY);//set button
            buttonContainer.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));//set button

            JButton character1 = new JButton("Moine");//set button for choosing characters
            JButton character2 = new JButton("Grade");//set button for choosing characters
            JButton character3 = new JButton("Soldat" );//set button for choosing characters

            character1.add(moineString());//add word
            character2.add(gradeString());//add word
            character3.add(soldatString());//add word
            Font btnFont = new Font("Microsoft YaHei", Font.PLAIN, 16);//add word
            character1.setFont(btnFont);//add word
            character2.setFont(btnFont);//add word
            character3.setFont(btnFont);//add word

            ActionListener selectListener = new ActionListener() {//action for selecting character
                @Override
                public void actionPerformed(ActionEvent e) {// method for selecting character
                    character1.setBackground(null);// method for selecting character
                    character2.setBackground(null);// method for selecting character
                    character3.setBackground(null);// method for selecting character

                    JButton clickedBtn = (JButton) e.getSource();// method for selecting character
                    selectedCharacter = clickedBtn.getText();// method for selecting character
                    
                    clickedBtn.setBackground(Color.GREEN);// change back ground of button to green
                }// method for selecting character
            };//end of method
            character1.addActionListener(selectListener);//add button th the listener
            character2.addActionListener(selectListener);//add button th the listener
            character3.addActionListener(selectListener);//add button th the listener

            buttonContainer.add(character1);//add button th the listener
            buttonContainer.add(character2);//add button th the listener
            buttonContainer.add(character3);//add button th the listener

            panel.add(buttonContainer, BorderLayout.CENTER);//set to the center

            JPanel bottomButtonPanel = new JPanel();//button
            bottomButtonPanel.setBackground(Color.DARK_GRAY);//button
            bottomButtonPanel.setLayout(new BoxLayout(bottomButtonPanel, BoxLayout.Y_AXIS));//button
            bottomButtonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));//button
            bottomButtonPanel.add(strnBtn);//button
            bottomButtonPanel.add(Box.createRigidArea(new Dimension(0, 10)));//button
            bottomButtonPanel.add(gidBtn);//button
            bottomButtonPanel.add(Box.createRigidArea(new Dimension(0, 10)));//button
            bottomButtonPanel.add(quitBtn2);//button
            panel.add(bottomButtonPanel, BorderLayout.SOUTH);//button

            frame.add(panel);//add the panel to frame

            
            frame.revalidate();//reflect
            frame.repaint();//reflect

            strnBtn.addActionListener(e1 -> {//chossing character
                if (selectedCharacter == null) {//chossing character
                    JOptionPane.showMessageDialog(frame, "Select a Character", "Hit", JOptionPane.WARNING_MESSAGE);//chossing character
                    return;//chossing character
                }//chossing character
                else {//chossing character
                    switch (selectedCharacter) {//chossing character
                        case "Moine"://chossing character
                            try {//chossing character
                            MainGame.ActualGame(new Character("Moine", 3000, 3000, 160, 4, 10, 100, " ", 47, 45), null);//chossing character
                            } catch (IOException ioe) {//chossing character
                                ioe.printStackTrace();//chossing character
                            }//chossing character
                        break;//chossing character

                        case "Grade"://chossing character
                            try {//chossing character
                                MainGame.ActualGame(new Character("Grade",  4500, 4500, 120, 1, 75, 10, " ", 47, 45), null);//chossing character
                            } catch (IOException ioe) {//chossing character
                                ioe.printStackTrace();//chossing character
                            }//chossing character
                        break;//chossing character
                        
                        case "Soldat"://chossing character
                            try {//chossing character
                                MainGame.ActualGame(new Character ("Soldat",4000, 4000, 150, 2, 0, 150, " ", 47, 45), null);//chossing character
                            } catch (IOException ioe) {//chossing character
                                ioe.printStackTrace();//chossing character
                            }//chossing character
                        break;//chossing character

                        default://chossing character
                            throw new AssertionError();//chossing character
                    }//chossing character
                }
                frame.dispose();//close the window
                // enterGameWorld(selectedCharacter);
            });//end of button listener
        });//end

        loadBtn.addActionListener(e -> {
            loadSaving();
        });//exit window

        // 6. Assemble everything
        //panel.add(title);
        background.add(startBtn);//add start button
        background.add(Box.createRigidArea(new Dimension(0, 10))); // Add spacing
        background.add(quitBtn);//add setting button
        background.add(Box.createRigidArea(new Dimension(0, 10)));// Add spacing
        background.add(loadBtn);//add load button
        background.add(Box.createRigidArea(new Dimension(0, 10)));// Add spacing

        frame.add(background);//add background
        frame.setVisible(true);//make the frame visible
    }//end of main

    private static JButton createMenuButton(String text) {//declaring button, return JButton
        JButton button = new JButton(text);//declaring button, return JButton
        button.setAlignmentX(Component.CENTER_ALIGNMENT);//declaring button, return JButton
        button.setMaximumSize(new Dimension(200, 50));//declaring button, return JButton
        button.setFont(new Font("SansSerif", Font.PLAIN, 18));//declaring button, return JButton
        button.setFocusPainted(false);//declaring button, return JButton
        return button;//declaring button, return JButton
    }//declaring button, return JButton

    public static void makeButtonTransparent (JButton button){//setting button, no return 
        button.setOpaque(false);//setting button, no return 
        button.setContentAreaFilled(false);//setting button, no return 
        button.setBorderPainted(false);//setting button, no return 
        button.setFocusPainted(false);//setting button, no return 
    }//setting button, no return 

    public static void avaliableButtom (JButton button){//setting button, no return 
        button.setOpaque(true);//setting button, no return 
        button.setContentAreaFilled(true);//setting button, no return 
        button.setBorderPainted( true);//setting button, no return 
        button.setFocusable(true);//setting button, no return 
    }//setting button, no return 

    public static void monsterTrack (){
        
    }



    public static JTextArea moineString (){//show the info of character
        String resultString = "Moine(Mage)\nHP : 3000\nCrit Damage: 160\nAttack Ramge: 4\nArmor:10\bBasic Hit:100";//show the info of character
        JTextArea result = new JTextArea(resultString);//show the info of character
        return result;//show the info of character
    }//show the info of character

    public static JTextArea soldatString (){//show the info of character
        String resultString = "Soldat(soilder)\nHP : 4000\nCrit Damage: 150\nAttack Ramge: 2\nArmor:0\bBasic Hit:150";//show the info of character
        JTextArea result = new JTextArea(resultString);//show the info of character
        return result;//show the info of character
    }//show the info of character

    public static JTextArea gradeString (){//show the info of character
        String resultString = "Grade(Gladiator)\nHP : 4500\nCrit Damage: 120\nAttack Ramge: 1\nArmor:50\bBasic Hit:75";//show the info of character
        JTextArea result = new JTextArea(resultString);//show the info of character
        return result;//show the info of character
    }//show the info of character

    public static void loadSaving () {//load the savings
        try (BufferedReader br = new BufferedReader(new FileReader("src\\main\\resources\\texts\\World.txt"))){//buffered reader
            String line = br.readLine();//read
            int counter = 0;//counter for the big while loop
            Character character = null;//se the chracter for null
            ArrayList <Monster> mons = new ArrayList <> ();//
            //int mCounter = 0;
            while (line != null){//continue when there is next line
                String [] parts = line.trim().split("\\s+");//split the input by one or more spaces
                int [] a = new int [6];//for all int in constuctor
                int aCounter = 0;//counter only for a
                double [] b = new double[3];//for all double in constuctor
                int bCounter = 0;//for all double in constuctor
                String name = " ";//for the address of image
                boolean isNameSelected = false;//is name is selected than skip some steps
                for (String cur : parts){//literate to get all info
                    if (isNumber(cur)){//literate to get all info
                        a[aCounter] = Integer.parseInt(cur);//literate to get all info
                        aCounter++;//literate to get all info
                    }//literate to get all info
                    else if (isDouble(cur)){//literate to get all info
                        b[bCounter] = Double.parseDouble(cur);//literate to get all info
                        bCounter++;//literate to get all info
                    }//literate to get all info
                    else if (!isNameSelected){//literate to get all info
                        name = cur;//literate to get all info
                        isNameSelected = true;//literate to get all info
                    }//literate to get all info
                }//literate to get all info
                if (counter == 0) {//if this is the first time
                    character = new Character (name,b[0],b[1],b[2],a[0],a[1],a[2]," ",a[3],a[4]);//set the info to character
                    System.out.println(character);//set the info to character
                }//set the info to character
                else {//else
                    mons.add(new Monster (name, b[0], b[1], b[2], a[0], a[1], a[2], 0, " ", a[3], a[4], a[5]));//set the info to character
                    System.out.println(new Monster (name, b[0], b[1], b[2], a[0], a[1], a[2], 0, " ", a[3], a[4], a[5]));//set the info to character
                    //set the info to character
                }//set the info to character
                line = br.readLine();//read line
                counter++;//counter++
            }//end of while
            MainGame.ActualGame(character, mons);//run the actual game
        } catch (IOException e){//catch IOE
            System.out.println("No saving");//throws no saving
            e.printStackTrace();//print strack trace
        }//end of catch
    }//end of load saving

    public static boolean isNumber (String str){//return boolean, used to determine is str is an integer
        boolean result = true;//result of return
        for (int i = 0; i < str.length(); ++i){//literage for checking
            if (!java.lang.Character.isDigit(str.charAt(i))){//literage for checking
                result = false;//literage for checking
                break;//literage for checking
            }//literage for checking
        }//literage for checking

        return result;
    }

        public static boolean isDouble (String str){//return boolean, used to determine is str is an integer
        if (str == null || str.isEmpty()) return false;
        boolean result = true;//result of return
        for (int i = 0; i < str.length(); ++i){//literage for checking
            if ((!java.lang.Character.isDigit(str.charAt(i))) && str.charAt(i) != '.'){//literage for checking
                result = false;//literage for checking
                break;//literage for checking
            }//literage for checking
        }//literage for checking

        return result;//return
    }//end

    public static void outputGuide(){//output guidance
        JFrame frame = new JFrame("HTML");//name the frame to html
        JPanel panel = new JPanel(new BorderLayout());//set the panel for the guide

        JTextPane textPane = new JTextPane();//use JtexPane and it will be convert to HTML
        textPane.setContentType("text/html");//set the type to HTML
        textPane.setEditable(false);//uneditable

        String htmlContent = "<html>"//actual guidance
                + "<body style='font-family:sans-serif; padding:10px;'>"//actual guidance
                + "<h2>Guide of this Game</h2>"//actual guidance
                + "<p>Welcome to this Game, new player!"//actual guidance
                + "now I am introducing the rule </p>"//actual guidance
                + "<h2>Indroduction</h2>"//actual guidance
                + "<p>The block in the center of screen is the chracter"//actual guidance
                + "<p>In this game, you can use WASD to move him </P>"//actual guidance
                + "<P>You are allowed to choose the chracter you want "//actual guidance
                + "in this creen, just click on the edge </p>"//actual guidance
                + "<p>After you enter, you will see many different colors of blocks:</p>"//actual guidance
                + "<p>Orange: the edge, you are not allowed to pass these blocks</p>"//actual guidance
                + "<p>pink: the Treasure, go beside it and press 'F' to get the items inside</p>"//actual guidance
                + "<p>Blue: stand on this block you will treated immediately</p>"//actual guidance
                + "<p>Dark gray: the door that you need Item 'key' to pass</p>"//actual guidance
                + "<p>Dark blue: where you exit and win</p>"//actual guidance
                + "<p>Pink: dangerous block, you will lose hp if you stand on it</p>"//actual guidance
                + "<h2>Attack System</h2>"//actual guidance
                + "<p>The pink one with letter 's' or 'b' inside is a Monster</p>"//actual guidance
                + "<p>If you enter his attack range (3 for s, 7 for b) you will be attacked </p>"//actual guidance
                + "<p>You can click on the monster to fight when he is in you attack range</p>"//actual guidance
                + "<h2>That's everything you need to know. Have fun!</h2>"//actual guidance
                + "</body>"//actual guidance
                + "</html>";//actual guidance

        textPane.setText(htmlContent);//set htmlContext to the text Pane

        JScrollPane scrollPane = new JScrollPane(textPane);//just for avoiding the guide is too long
        
        panel.add(scrollPane, BorderLayout.CENTER);//set it to the center of panel
        frame.add(panel);//add
        frame.setSize(450, 400);//setsice
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//close 
        frame.setVisible(true);//visiable
        
        
    }//end of output guide method
}//end