package team09.p3;

import java.util.Scanner;

public class GenerateController
{
    private final Scanner scan = new Scanner(System.in);
    private final Password pwd;
    private String text; 

    public GenerateController()
    {
        pwd = new Password();

    }

    public String getText()
    {
        return text;
    }

    public String getStrength()
    {
        return "strength score " + pwd.getStrength() + "%" ;
    }
    public void asksForPassword()
    {
        text = pwd.produceCandidate();
    }

    public boolean getUserFeedback() //in accordance with FR05 - but not used for P3
    {
        //print out the password + strength
        System.out.println(pwd.getCurrentCandidate());
        //await user response
        System.out.println("Do you like this password?");
        String answer = scan.next();
        //if good
        if(answer.equalsIgnoreCase("yes") || answer.equals("Y"))
            return true; 
        else //else return false 
            return false;
    }

    
}