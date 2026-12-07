package Trining;

import java.util.Date;

public class sorry {

    public static void main(String[] args) {

        while (true){
            System.out.println("Sorry");
            Date date = new Date();
            System.out.println(date);
            try{
            Thread.sleep(1000);}
            catch (Exception e){
                System.out.println("There is exception");
            }

        }
    }
}
