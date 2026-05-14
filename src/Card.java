import java.sql.SQLOutput;

public class Card {
    String name = "";
    String suit = "";
    int value = 10;


    public Card(String suitInput,String nameInput){
        name = nameInput;
        suit = suitInput;
      //  System.out.println(suit);
        if (name == "Jack"){
            value = 10;
        }
        else if (name == "King"){
            value = 10;
        }
        else if (name == "Queen"){
            value = 10;
        }
        else if (name == "Ace"){
            value = 1;
        }
        else {
            value = Integer.parseInt(name);
        };
    }
    public void printInfo(){
        System.out.println(name + " of " + suit+" (value = "+value + ")");
    }

    public String getInfo(){
        return name + "of" + suit+"value= "+value;
    }

}
