package designPattern;

interface Product{
    void specs();
}

class SmartTV implements Product{

    @Override
    public void specs() {
        System.out.println("Buying Smart TV.. ");
    }
}

class WashingMachine implements Product{

    @Override
    public void specs() {
        System.out.println("Buying Washing Machine..");
    }
}

/*This class is core Concept of Factory Design Pattern
* This class has the Buisness logic of which Product object to create
* Client does not need to know which object is creating
* This factory class is only responsible for which object to create*/
class Productfactory{

    public static Product getProduct(String name){
        if(name.equalsIgnoreCase("watching")){
           return new SmartTV();
        }else if(name.equalsIgnoreCase("washing")){
            return new WashingMachine();
        }else{
            return null;
        }
    }
}

public class Factory_Design_Pattern {
    static {
    System.out.println("We have Only Two Product with respect to its Action");
    System.out.println("1 : watching   2 : washing ");
}
    public static void main(String[] args) {

        Product wash = Productfactory.getProduct("washing");
        wash.specs();

        Product watch = Productfactory.getProduct("watching");
        watch.specs();


    }
}
