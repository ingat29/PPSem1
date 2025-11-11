package view;

import controller.Controller;
import model.IBox;

import java.sql.SQLOutput;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class View {
    private Controller controller;

    public View(Controller controller) {
        this.controller = controller;
    }

    public void displayFilteredList(){

        List<IBox> filteredList = controller.filterItems();

        for (IBox item : filteredList){
            System.out.println(item/*.toString()*/);
        }
    }

    public static int readArraySize(){
        int size = 0;
        Scanner sc = new Scanner(System.in);
        while(true){
            try {
                System.out.println("Enter array size : ");
                size = sc.nextInt();
                break;
            }
            catch (InputMismatchException e){
                System.err.println("Invalid input");
                sc = new Scanner(System.in);
            }
        }
        return size;
    }

}
