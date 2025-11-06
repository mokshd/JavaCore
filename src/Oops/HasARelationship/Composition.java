package Oops.HasARelationship;

class Engine{
    private String type;

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Engine{" +
                "type='" + type + '\'' +
                '}';
    }

    public Engine(String type) {
        this.type = type;
    }
}
class Car{
    private String model;
    private  Engine engine;

    public Car(String model, String engine) {
        this.model = model;
        this.engine = new Engine(engine);
    }

    public String getModel() {
        return model;
    }

    public Engine getEngine() {
        return engine;
    }
}

public class Composition {
    public static void main(String[] args) {
        Car car=new Car("Fortuner","Diesel");
        System.out.println(car.getEngine());
        car =null;
        System.gc();
    }
}
