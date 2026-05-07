public class BlackjackGame{
    Card[] deck;
    Card tempcard;


    public BlackjackGame(){
        deck = getShuffledDeck();
        for(int i=0;i<deck.length;i++){
            deck[i].printInfo();
        }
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
            gameDeck[i].printInfo();
           // System.out.println("fredd:"+gameDeck[i].suit);
        }
        return gameDeck;

    }

    public static void main(String[] args) {
        BlackjackGame game = new BlackjackGame();
    }
}