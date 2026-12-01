public class Cow extends Animal {

    private boolean farmAnimal;

    public Cow(String animalName, String animalSound, boolean farmAnimal) {
        super(animalName, animalSound);
        this.farmAnimal = farmAnimal;
    }

    public boolean getFarmAnimal() {
        return farmAnimal;
    }

    public void setFarmAnimal(boolean farmAnimal) {
        this.farmAnimal = farmAnimal;
    }
}