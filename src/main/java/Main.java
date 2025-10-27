import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in); 

  
    
    System.out.print(" Wybierz operację: +, -, *, /, q ");
    char znak = input.next().charAt(0);
    if(znak!='+' && znak!='-' && znak!='*' && znak!='/' && znak!='q'){
      System.out.print("Błędny znak");
    }
                                                      
    while(true){
      if(znak=='q') break;
    
    
    System.out.print("Podaj pierwszą liczbę: ");
    int a = input.nextInt(); 

    System.out.print("Podaj drugą liczbę: ");
    int b = input.nextInt(); 

    

    

    switch (znak) {
      case '+':
        System.out.println("Wynik: " + (a + b));
      break;
    
     
      case '-':
        System.out.println("Wynik: " + (a - b));
      break;
    
    
      case '*':
        System.out.println("Wynik: " + (a * b));
      break;

        case '/':
        
         if (b==0) System.out.print("Nie można dzielić przez zero");
        System.out.println("Wynik: " + (a / b));
        break;
        
        
    }
    
  }}}