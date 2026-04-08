import java.util.Scanner;

class OTPGenerator {
  private int code;
  public void generateCode() {
    int oneTimeCode = (int)(Math.random() * 900000) + 100000;
    code = oneTimeCode;
  }
  public int getCode() {
    return code;
  }
}

class OTPValidator {
  
  public boolean validateCode(OTPGenerator codeGenerator) {
    
    int validCode = codeGenerator.getCode();
    
    Scanner otpInput = new Scanner(System.in);
    System.out.println("Enter your code: ");
    int code = otpInput.nextInt();
    
    return code == validCode;
  }
}

class NotificationService {
  
  public void sendNotification(OTPGenerator codeGenerator) {
    int generatedCode = codeGenerator.getCode();
    System.out.println("=============================");
    System.out.println("Your code is " + generatedCode);
    System.out.println("=============================");
  }
  
  public void confirmationNotification(boolean isValid) {
    
    if (isValid) {
      System.out.println("=============================");
      System.out.println("Congradulation, You have Verified");
      System.out.println("=============================");
    } else {
      System.out.println("=============================");
      System.out.println("Wrong Code");
      System.out.println("=============================");
    }
    
  }
}

class Main {
  
  public static void main(String[] args) {
    
    // Generate Code
    OTPGenerator codeGenerator = new OTPGenerator();
    codeGenerator.generateCode();
    
    // Send the code to the User
    NotificationService notificationSender = new NotificationService();
    notificationSender.sendNotification(codeGenerator);
    
    // Ask the user to input the code and verifies it
    OTPValidator codeValidator = new OTPValidator();
    boolean result = codeValidator.validateCode(codeGenerator);
    
    // Confirm whether the code was correct or note
    notificationSender.confirmationNotification(result);
  }
}