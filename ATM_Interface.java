import java.util.Scanner;

class ATM {
    public float Balance ;
    private float Amount ;

    Scanner input = new Scanner(System.in);

    public void Enter(){
        System.out.println("Enter 1 To Check Balance ");
        System.out.println("Enter 2 To Deposite Money ");
        System.out.println("Enter 3 To Widthraw Money ");
        System.out.println("Enter 4 To Exit");

        int Choice ;
        Choice = input.nextInt();
        switch (Choice) {
            case 1:
                CheckBalance();
                Enter();
                break;

            case 2:
                Deposite();
                Enter();
                break;

            case 3:
                Widthraw();
                Enter();
                break;

            case 4:
                Exit();
                break;
        
        }
    }

    public void CheckBalance(){
        System.out.println("Your Balance is  " +Balance);
    }

    public void Widthraw(){
        System.out.println("Enter Amount You Want To Widthraw ");
        Amount = input.nextFloat();
        if(Amount <= Balance){
            Balance = Balance - Amount ;
        }else{
            System.out.println("Your Balance is Not Sufficient");
        }
    }

    public void Deposite(){
        System.out.println("Enter Money You Want To Deposite ");
        Amount = input.nextFloat();
        Balance = Balance + Amount ;
    }

    public void Exit(){
        System.out.println("Thank You For Visiting");
    }

    
}

public class ATM_Interface extends ATM {
    public static void main(String[] args) {
        ATM_Interface t = new ATM_Interface();
        t.Enter(); 
    }
    
}
