package entities;

public class TerrestrialAnimal extends Animal implements Omnivore<Food> {

        protected int nbrLegs;
        public TerrestrialAnimal(String family, String name, int age, boolean isMammal,int nbLegs){
            super(family,name,age,isMammal);
            this.nbrLegs=nbLegs;

        }
    public String toString(){
        return super.toString()+"nbr of legs :"+this.nbrLegs;




    }
    public void eatPlant(Food plant) {

        System.out.println("terrestrial animal eats " + plant);



        }

    public void eatPlantAndMeat(Food food) {


        System.out.println(" terrestrial animal eats " + food);



        }


}
