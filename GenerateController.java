import java.util.Scanner;

public class GenerateController
{
    private Scanner scan = new Scanner(System.in);
    private Password pwd;
    private String text; 

    public GenerateController()
    {
        pwd = new Password();
        asksForPassword();
        while (true)
        {
            //keep getting feedback - yes means we can break out
            boolean positive = getUserFeedback();
            //user accepts feedback 
            if (positive)
                break;
            else
                asksForPassword();
        }
        //confirm password is ready to be stored (in password)
        text = pwd.confirmStore();
    }

    public String getText()
    {
        return text;
    }

    public void asksForPassword()
    {
        pwd.produceCandidate();
    }

    public boolean getUserFeedback()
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