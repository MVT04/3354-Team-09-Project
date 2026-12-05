import java.security.SecureRandom;
import java.util.Scanner;

public class Password {
    
    private static final int MIN_LENGTH = 8;
    private static final int MAX_LENGTH = 16;
    private static final char[] allowedCharacters = {'!','@', '#', '$', '%', '^', '&', '*' ,'(', ')',};

    private String plainText;
    private String currentCandidate;
    private int candidateStrength;
    private int strength; 

    public Password()
    {
        plainText = " ";
        strength = 0;
    }

    public String produceCandidate()
    {
        SecureRandom random = new SecureRandom(); 

        int length = random.nextInt(MIN_LENGTH, MAX_LENGTH + 1);
        char[] chars = new char[length];  
        
        chars[0] = (char) random.nextInt(65, 91);   // 'A' to 'Z'
        chars[1] = (char) random.nextInt(97, 123);  // 'a' to 'z'
        chars[2] = (char) random.nextInt(48, 58);   // '0' to '9'
        chars[3] = allowedCharacters[random.nextInt(0, allowedCharacters.length)];

        for(int i = 4; i < length; i++)
        {
            int choice = random.nextInt(0,4);
            if(choice == 0)
                chars[i] = (char) random.nextInt(65, 91);   // 'A' to 'Z'
            else if(choice == 1)
                chars[i] = (char) random.nextInt(97, 123); // 'a' to 'z'
            else if(choice == 2)
                chars[i] = (char) random.nextInt(48, 58);  // '0' to '9'
            else 
                 chars[i] = allowedCharacters[random.nextInt(0, allowedCharacters.length)];

        }
       
        //shuffle so the first 4 aren't in a predictable order 
        for (int i = chars.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }
        
        currentCandidate = String.valueOf(chars);
        evaluatePassword();
        return currentCandidate;
    }

    public String getCurrentCandidate()
    {
        return currentCandidate;
    }

    public String confirmStore()
    {
        System.out.println("Confirmation: We have stored this as your password");
        plainText = currentCandidate; 
        strength = candidateStrength;
        return plainText;
    }
    
    public void evaluatePassword() {
    if (currentCandidate == null || currentCandidate.isBlank()) {
        System.out.println("Strength Rating 0%");
        System.out.println("Estimated Entropy: 0.0 bits");
        candidateStrength = 0;
        return;
    }

    int poolSize = 0;
    boolean hasUpper = false, hasLower = false, hasDigit = false, hasSpecial = false;

    for (char c : currentCandidate.toCharArray()) {
        if (Character.isUpperCase(c)) hasUpper = true;
        else if (Character.isLowerCase(c)) hasLower = true;
        else if (Character.isDigit(c)) hasDigit = true;
        else if (!Character.isWhitespace(c)) hasSpecial = true;
    }

    if (hasUpper) { poolSize += 26; }
    if (hasLower) { poolSize += 26; }
    if (hasDigit) {  poolSize += 10; }
    if (hasSpecial) { poolSize += 10; }
    
    // Calculate Entropy: Length * log2(Pool Size)
    double entropy = (poolSize > 0) ? currentCandidate.length() * (Math.log(poolSize) / Math.log(2)) : 0.0;

    int percentage = (int) Math.min(100, Math.round((entropy / 100.0) * 100));
    candidateStrength = percentage;

    System.out.println("Strength Rating: " + candidateStrength + "%");
    System.out.printf("Estimated Entropy: %.1f bits%n", entropy);

    
}



}

