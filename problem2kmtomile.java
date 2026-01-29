import java.util.Scanner;
class problem2kmtomile{
    public static void main(String[]args){
        System.out.println("KM TO MILE Converter");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Km to Convert");
        int a = sc.nextInt();
        float b =a*0.621371f;
        System.out.println("The Mile is="+b);
        
    }

}