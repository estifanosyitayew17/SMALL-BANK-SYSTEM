class Account {
  public void generateAccountNumber(){
    int initialID = 1276;
    int accountID = (int)(Math.random() * 9000000) + 100000;
    String accountNumber = Integer.toString(initialID) + Integer.toString(accountID);
    System.out.println(accountNumber);
  }
}

class Test1 {
  public static void main(String[] args) {
    Account accountGenerator = new Account();
    accountGenerator.generateAccountNumber();
  }
}