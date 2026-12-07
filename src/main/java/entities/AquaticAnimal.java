package entities;

public abstract class AquaticAnimal extends Animal implements Carnivore<Food>{
    protected  String habitat;
    public AquaticAnimal(String family, String name, int age, boolean isMammal,String habit){
        super(family,name,age,isMammal);
        this.habitat=habit;

        }
    public String toString(){
        return super.toString()+"habitat :"+this.habitat;




    }



    public abstract void swim();
    public void eatMeat(Food meat) {
        System.out.println("This aquatic animal eats " + meat);


    }
}
