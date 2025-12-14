package PrimerTrimestre_ExamenFinal;
import java.util.Scanner;
public class DavidNavarrete_ExamenFinal {

	public static void main(String[] args) {
		        
		        Scanner sc = new Scanner(System.in);
		        int saldo = 100;  
		        String historial = "";   
		        int opcion = 0;

		        do {
		            
		            System.out.println("Introduce la transaccion seguido del numero correspondiente");
		            System.out.println("1. Consultar saldo");
		            System.out.println("2. Ingresar dinero");
		            System.out.println("3. Retirar dinero");
		            System.out.println("4. Ver historial");
		            System.out.println("5. Salir");
		            System.out.print("Elige una opción: ");
		            
		            opcion = sc.nextInt();
		            
		            switch (opcion) {
		                case 1:
		                    System.out.println("Saldo actual: " + saldo + "$");
		                    break;
		                    
		                case 2:
		                    System.out.print("Cantidad a ingresar: ");
		                    int ingreso = sc.nextInt();
		                    saldo = saldo + ingreso;
		                    historial = historial + "Ingreso de " + ingreso + "$\n"; 
		                    System.out.println("Ingreso realizado.");
		                    break;
		                    
		                case 3: 
		                    System.out.print("Cantidad a retirar: ");
		                    int retiro = sc.nextInt();
		                    
		                    if (retiro <= saldo) {
		                        saldo = saldo - retiro;
		                        historial = historial + "Retirada de " + retiro + "$\n";
		                        System.out.println("Retirada realizada.");
		                    } else {
		                        System.out.println("Error: No tienes saldo suficiente.");
		                    }
		                    break;
		                    
		                case 4:
		                    System.out.println("HISTORIAL");
		                    System.out.println(historial); 
		                    break;
		                    
		                case 5:
		                    System.out.println("Cerrando sesión");
		                    break;
		                    
		                default:
		                    System.out.println("Opción no válida.");
		            }
		            
		        } while (opcion != 5); 
		        
		    }
		
	}


