package designPattern;

class Computer {

    private short ramSize;
    private short graphicCardSize;
    private String graphicCardType;
    private String processorBrand;

    private Computer(ComputerBuilder builder){
        this.ramSize = builder.ramSize;
        this.graphicCardSize = builder.graphicCardSize;
        this.graphicCardType = builder.graphicCardType;
        this.processorBrand = builder.processorBrand;

    }

    @Override
    public String toString() {
        return "Computer{" +
                "ramSize=" + ramSize +
                ", graphicCardSize=" + graphicCardSize +
                ", graphicCardType='" + graphicCardType + '\'' +
                ", processorBrand='" + processorBrand + '\'' +
                '}';
    }

   /*This is core concept of a builder design pattern
   * ComputerBuilder class is an inner static class
   * This class contains the same fields as its outer class
   * This class is building the Computer class object Manually*/
    public static class ComputerBuilder {

        private short ramSize;
        private short graphicCardSize;
        private String graphicCardType;
        private String processorBrand;

        public ComputerBuilder setRamSize(short ramSize) {
            this.ramSize = ramSize;
            return this;
        }
        public ComputerBuilder setGraphicCardSize(short cardSize) {
            this.graphicCardSize = cardSize;
            return this;
        }
        public ComputerBuilder setGraphicCardType(String cardType) {
            this.graphicCardType = cardType;
            return this;
        }
        public ComputerBuilder setProcessorBrand(String proBrand) {
            this.processorBrand = proBrand;
            return this;
        }

        public Computer build(){
            return  new Computer(this);
        }

    }

}

public class Builder_Design_Pattern {
    public static void main(String[] args) {

        Computer gamingPC = new Computer.ComputerBuilder()
                .setGraphicCardSize((short)8)
                .setRamSize((short)12)
                .setGraphicCardType("RTX")
                .setProcessorBrand("Intel I9")
                .build();

        Computer officePC = new Computer.ComputerBuilder()
                .setRamSize((short) 4)
                .setProcessorBrand("Ryzen 4")
                .build();

        System.out.println("gaming PC Specs :" +gamingPC);
        System.out.println("office PC Specs :" +officePC);


    }
}
