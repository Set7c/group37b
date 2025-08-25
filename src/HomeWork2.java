import java.util.Scanner;

class HomeWork2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
         int number = scanner.nextInt();
         if ( number % 2 ==0){
             System.out.println("число четное");}
         else if ( number % 2 != 0){
             System.out.println("число не четное");}

        /*Scanner scanner = new Scanner(System.in);
        int temp;
        temp = scanner.nextInt();
        int coldTemp = -20;
             int warmTemp = -5;
             if (temp > warmTemp){
                 System.out.println("warm");
             }else if (temp < coldTemp){
                 System.out.println("cold");
             } else if (warmTemp >= temp %% temp > coldTemp) {
                 System.out.println("normal");
             }*/
             int number2 ;
             for (number2 = 10; number2 <= 20; number2++){
                 int square = number2 * number2;
                 System.out.println(square);
             }
        int progressiya = 7;
        while (progressiya <=98){
            System.out.println(progressiya);
            progressiya = progressiya +7;
        }
        System.out.println("конец прогрессии");

    }
                 }





