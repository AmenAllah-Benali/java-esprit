package tn.esprit.java1;
public class Java1Application {

    public static void main(String[] args) {
        Dolphin dolphin = new Dolphin("Fish","Flipper",5, false, "Ocean", 30.5f);
        Terrestrial terrestrial = new Terrestrial("Mammal", "Lion", 8, true);
        dolphin.eatMeat(Food.MEAT);
        terrestrial.eatMeat(Food.MEAT);
        terrestrial.eatPlant(Food.PLANT);
        terrestrial.eatPlantAndMeat(Food.BOTH);
            }
        }
    }

}
