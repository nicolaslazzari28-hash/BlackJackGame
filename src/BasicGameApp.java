//vvvvvvvvvvvvvvvvvvvvvvvvvvvvvv DON'T CHANGE! vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv
// Graphics Libraries
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferStrategy;
//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
public class BasicGameApp implements Runnable, KeyListener {

    //Sets the width and height of the program window
    final int WIDTH = 1000;
    final int HEIGHT = 700;
    Card[] deck;
    Card tempcard;
    Player user;
    Player dealer;
    int indexInDeck = 0;


    //Variable Definition Section
    //You can set their initial values too
    // Like Mario mario = new Mario(); //


    //Declare the variables needed for the graphics
    public JFrame frame;
    public Canvas canvas;
    public JPanel panel;
    public BufferStrategy bufferStrategy;

    // PSVM: This is the code that runs first and automatically
    public static void main(String[] args) {
        BasicGameApp fred = new BasicGameApp();   //creates a new instance of the game
        new Thread(fred).start();                 //creates a threads & starts up the code in the run( ) method
    }


    // Initialize your variables and construct your program objects here.
    public BasicGameApp() { // BasicGameApp constructor
        setUpGraphics();

        deck = getShuffledDeck();
        user = new Player(deck[indexInDeck],deck[indexInDeck+1]);
        indexInDeck = indexInDeck +2;
        dealer = new Player(deck[indexInDeck],deck[indexInDeck+1]);
        indexInDeck = indexInDeck +2;

        System.out.println("User's Cards");
        user.printInfo();
        System.out.println("==============");
        System.out.println("Dealer's Cards");
        dealer.printInfo();
        System.out.println("==============");



        // 1. NO HIT just compare who wins as is

        // 2. Add hit just for user + comapre, see who wins

        // 3. Add hit for dealer



        //for(int i=0;i<deck.length;i++){
        //    deck[i].printInfo();
        //}
        //variable and objects
        //create (construct) the objects needed for the game



    }
    public Card[] getShuffledDeck() {
        String[] suit = {"Hearts", "Clubs", "Diamonds", "Spades"};
        String[] name = {"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};
        Card[] gameDeck = new Card[52];
        int placeindeck = 0;

        // makes sorted cards
        for(int i = 0;i<suit.length;i++){
            for(int a = 0;a<name.length;a++){
                //Card newcard = new Card(suit[i],name[a]);
                gameDeck[placeindeck] = new Card(suit[i],name[a]);
                placeindeck++;
            }
        }

        for(int i = 0;i< gameDeck.length;i++){
            int randomSpot = (int)(Math.random()* gameDeck.length);
            tempcard = gameDeck[i];
            gameDeck[i] = gameDeck[randomSpot];
            gameDeck[randomSpot] = tempcard;
            //gameDeck[i].printInfo();
            // System.out.println("fredd:"+gameDeck[i].suit);
        }
        return gameDeck;

    }

    // end BasicGameApp constructor

    public void moveThings() {
        //call the move() code for each object  -

    }

    //Paints things on the screen using bufferStrategy
    private void render() {
        Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
        g.clearRect(0, 0, WIDTH, HEIGHT);
        g.setColor(Color.green);
        g.fillRect(0,0,1000,700);
        g.setColor(Color.black);
        g.setFont(new Font("Arial", Font.BOLD,15));
        g.drawString("Player: ", 500, 350);
        for(int i = 0; i < user.handSize; i++){
            g.drawString(user.hand[i].getInfo(), 500, 400 + 30 * i);
        }
        g.drawString("Dealer: ", 300, 350);
        for(int i = 0; i < dealer.handSize; i++){
            g.drawString(dealer.hand[i].getInfo(), 300, 400 + 30 * i);
        }
        if (dealer.getHandValue() > 21) {
            g.setFont(new Font("Arial", Font.BOLD,100));
            g.drawString("you win",400,350);
        }
        if (user.getHandValue() > 21)
        { g.setFont(new Font("Arial", Font.BOLD,100));
            g.drawString("you lose",400,350);
        }
        if (user.getHandValue() == dealer.getHandValue() ){
            g.setFont(new Font("Arial", Font.BOLD,100));
            g.drawString("Push",400,350);
        }
        if(user.getHandValue() < dealer.getHandValue()){
            g.setFont(new Font("Arial", Font.BOLD,100));
            g.drawString("you lose",400,350);
        }

        //draw the images
        // Signature: drawImage(Image img, int x, int y, int width, int height, ImageObserver observer)



        // Keep the code below at the end of render()
        g.dispose();
        bufferStrategy.show();
    }














    //XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
//vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv DON'T CHANGE! vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv


    // main thread
    // this is the code that plays the game after you set things up
    public void run() {
        //for the moment we will loop things forever.
        while (true) {
            moveThings();  //move all the game objects
            render();  // paint the graphics
            pause(10); // sleep for 10 ms
        }
    }

    //Pauses or sleeps the computer for the amount specified in milliseconds
    public void pause(int time ) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
        }
    }

    private Image getImage(String filename){
        return Toolkit.getDefaultToolkit().getImage(filename);
    }

    //Graphics setup method
    private void setUpGraphics() {
        frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.

        panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
        panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
        panel.setLayout(null);   //set the layout

        // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
        // and trap input events (Mouse and Keyboard events)
        canvas = new Canvas();
        canvas.setBounds(0, 0, WIDTH, HEIGHT);
        canvas.setIgnoreRepaint(true);
        canvas.addKeyListener(this);

        panel.add(canvas);  // adds the canvas to the panel.

        // frame operations
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
        frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
        frame.setResizable(false);   //makes it so the frame cannot be resized
        frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!

        // sets up things so the screen displays images nicely.
        canvas.createBufferStrategy(2);
        bufferStrategy = canvas.getBufferStrategy();
        canvas.requestFocus();
        System.out.println("DONE graphic setup");
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {
        //System.out.println(e.getKeyCode());

        if (e.getKeyCode() == 72) { // h: hit
            System.out.println("User's Cards");
            user.hit(deck[indexInDeck]);
            indexInDeck = indexInDeck + 1;
            if (user.getHandValue() > 21){System.out.println("You lose");}
        }


        else if(e.getKeyCode() == 83){ // s: stand
            while(dealer.getHandValue() < 17 || dealer.getHandValue() < user.getHandValue()){
                System.out.println("Dealer's Cards");
                dealer.hit(deck[indexInDeck]);
                indexInDeck = indexInDeck + 1;
                if (dealer.getHandValue() > 21)
                {
                    System.out.println("You Win");

                }
            }
           // if ();
        }
    }
//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
//XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
}
