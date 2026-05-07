public class Player {
    Card[] hand;
    int totalValue=0;
    int handSize=0;

    public Player(Card card1, Card card2){
        hand = new Card[2];
        hand[0] = card1;
        handSize++;
        hand[1] = card2;
        handSize++;
        getHandValue();
    }
    public void hit(Card newCard){
        Card[] newHand = new Card[handSize+1];
        handSize++;

        for(int i = 0; i < hand.length; i++){
            newHand[i] = hand[i];
        }

        // add the new card
        newHand[handSize-1] =newCard;
        hand = newHand;
        printInfo();
        System.out.println("===========");
    }
    public void stand(){

    }
    public void printInfo(){
        for(int i = 0;i<hand.length;i++){
            hand[i].printInfo();
        }
        System.out.println("Value = " + getHandValue());
    }
    public int getHandValue(){
        totalValue=0;
        for(int i =0;i<hand.length;i++){
           totalValue=totalValue+hand[i].value;
        }
        return totalValue;
    }
}
