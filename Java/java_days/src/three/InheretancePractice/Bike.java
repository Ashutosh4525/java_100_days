package three.InheretancePractice;

public class Bike extends Vehicle{
    private boolean hasCarrier;

    public Bike(String brand, int speed, boolean hasCarrier){
        super(brand,speed);
        this.hasCarrier=hasCarrier;

    }

    public boolean isHasCarrier() {
        return hasCarrier;
    }

    public void setHasCarrier(boolean hasCarrier) {
        this.hasCarrier = hasCarrier;
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Brand: "+brand+ ", Speed: "+speed+", Has Carrier: " +hasCarrier);
        //if calling private variable use get method to get the values
    }
    public void stat(){
        System.out.println("Bike Starting");
    }

    public void stat(String greet){
        System.out.println("Bike Starting "+ greet);
    }
}
