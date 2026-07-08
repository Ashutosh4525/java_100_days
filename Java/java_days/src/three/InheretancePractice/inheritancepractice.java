package three.InheretancePractice;



public class inheritancepractice {
    static void main(String[] args) {
        Car c1=new Car("nano",100,2);
        c1.displayInfo();

        Bike bi=new Bike("Tvs",130,false);
        System.out.println(bi.isHasCarrier());
        bi.displayInfo();

    }
}
