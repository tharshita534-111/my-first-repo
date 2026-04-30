import java.util.concurrent.Callable;

 class Car{
    String brand;
    String model;
    int speed;

    void showCarInfo() {
        System.out.println("Brand:" + brand + ", Model:" + model + ", Speed:" + speed);

    }

    public  static  void  main(String[] args){
        Car C1 = new Car();
        C1.brand = "Toyota";
        C1.model = "Innova";
        C1.speed = 110;

        Car C2 = new Car();
        C2.brand = "Honda";
        C2.model = "city";
        C2.speed = 100;

        Car C3 = new Car();
        C3.brand = "BMW";
        C3.model = "X5";
        C3.speed = 200;

        C1.showCarInfo();
        C2.showCarInfo();
        C3.showCarInfo();
            }
        };


