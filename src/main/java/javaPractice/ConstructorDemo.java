package javaPractice;


import org.openqa.selenium.WebDriver;

public class ConstructorDemo {
    // Constructor is a special method that takes the class name
    // It helps us to initialize the variable while we create an object

    String name;
    int batchNo;

   public ConstructorDemo(String name, int batchNo){
       this.name = name;
       this.batchNo = batchNo;
   }

    public static void main(String[] args) {
        ConstructorDemo tarin = new ConstructorDemo("Fatema", 10);
        System.out.println(tarin.name);
        System.out.println(tarin.batchNo);

        ConstructorDemo propa = new ConstructorDemo("Propa", 9);


        ConstructorDemo zannat = new ConstructorDemo("Zannat", 9);


    }


}
