import java.util.Scanner;
public class Ejercicio1{
	public static void main(String args[]){
	Double pie=3.28084, resultado;
	Scanner sc=new Scanner(System.in);
	System.out.println("Introduce la cantidad que desea convertir a Pies:");
	Double metros=sc.nextDouble();
	resultado=metros*pie;
	System.out.print("metros: " + metros + " Pies: " + resultado);
	}
}
