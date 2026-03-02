
import java.util.Scanner;

void main (){
  System.out.println(" Calculator System\n");
  System.out.println("What are you need to calculate:\n \n 1. Addition \n 2. Subtraction \n 3. Multiplication \n 4. Division : \n" );
  controle();
}


static void controle (){
  System.out.println(" What do you want to do ");
  Scanner choix = new Scanner(System.in);
  int choixUser = choix.nextInt();
  switch (choixUser){
    case 1:
      System.out.println("  Ready for addtion your numbers ");
      addition();
      break;
    case 2:
      System.out.println(" Ready for substraction for your numbers");
      subtraction();
      break;
    case 3 :
      System.out.println("Ready for multiplication for your numbers");
      multiplication();
      break;
    case 4:
      System.out.println(" Ready for division your numbers ");
      division();
      break;
    default:
      System.out.println(" Error: Put a good number");
      break;
  }
}

static void addition() {
  System.out.println(" Enter the first number");
  Scanner n1 =new Scanner(System.in);
  int sc1 =n1.nextInt();
  System.out.println(" Enter the second number");
  Scanner n2 =new Scanner(System.in);
  int sc2 = n2.nextInt();

  int sum = sc1+sc2 ;
  System.out.println(" The summation is : " + sum );
}

static void subtraction() {
  System.out.println(" Enter the first number");
  Scanner n1 =new Scanner(System.in);
  int sc1 =n1.nextInt();
  System.out.println(" Enter the second number");
  Scanner n2 =new Scanner(System.in);
  int sc2 = n2.nextInt();

  int sub = sc1 - sc2 ;
  System.out.println(" The substract is : " + sub );;
}
static void multiplication() {
  System.out.println(" Enter the first number");
  Scanner n1 =new Scanner(System.in);
  int sc1 =n1.nextInt();
  System.out.println(" Enter the second number");
  Scanner n2 =new Scanner(System.in);
  int sc2 = n2.nextInt();

  int multi = sc1 * sc2 ;
  System.out.println(" The quotient is : " + multi );
}

static void division() {
  System.out.println(" Enter the first number");
  Scanner n1 =new Scanner(System.in);
  int sc1 =n1.nextInt();
  System.out.println(" Enter the second number");
  Scanner n2 =new Scanner(System.in);
  int sc2 = n2.nextInt();
  if (sc2 == 0) {
    System.out.println(" Can't resolved the number");
  }
  
  int division = sc1 / sc2 ;
  System.out.println(" The division is : " + division );
}
