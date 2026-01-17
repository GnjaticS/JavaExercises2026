package Methods;

import java.util.Scanner;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import seleniumproj.pages.Homepage;

public class GenericMethods {


    public static void searchYT(String songName, WebDriver driver){

        Homepage homepage = new Homepage(driver);
        homepage.getField().sendKeys(songName + Keys.ENTER);
        
    }

    //String pali = "AABBAA";
    //char c = inputLine.charAt(i);
    public static boolean palindrom(String inputLine){

       

        for (int i = 0; i< inputLine.length(); i++){

            char c = inputLine.charAt(i);
            char d = inputLine.charAt(inputLine.length()-(i+1));
            if(c != d){
                System.out.println("Nije palindrom");
                return false;
            }
        }

        System.out.println("Recenica je palindrom");
        return true;
    }

}
