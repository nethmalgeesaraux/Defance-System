/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package defence;

/**
 *
 * @author User
 */
public class Main {
     public static void main(String[] args) {
        Helicopter helicopter = new Helicopter();
        Submarine submarine =  new Submarine();
        Tank tank = new Tank();
       
        MainController controller = new MainController(helicopter,submarine,tank);
        
        helicopter.setMainController(controller);
        submarine.setMainController(controller);
        tank.setMainController(controller);
        //MainController.addHelicopter(new Helicopter("Helicopter", MainController));
        //MainController.addHelicopter(new Submarine("Submarine", MainController));
       // MainController.addHelicopter(new Tank("Tank", MainController));
        
        
        //new Helicopter(controller);
        //new Tank(controller);
        //new Submarine(controller);
        
      
        
        helicopter.setVisible(true);
        submarine.setVisible(true);
        tank.setVisible(true);
        controller.setVisible(true);

        System.out.println("Hello java");
    }

    
}
