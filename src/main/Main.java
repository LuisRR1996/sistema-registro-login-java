package main;

import java.util.Scanner;
import model.*;
import system.SistemaRL;
 
public class Main {
 
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int opcion;
		
		do {
			System.out.println("=== SISTEMA ===");
			System.out.println("1.Registrar");
			System.out.println("2.Login");
			System.out.println("3.Ver usuarios");
			System.out.println("4. Salir");
			System.out.print("Seleccione una opción: ");
			opcion = sc.nextInt();
			sc.nextLine();
			
			switch(opcion) {
				case 1:
					//Registrar
					System.out.print("Ingrese usuario: ");
					String usuario = sc.nextLine();
					
					System.out.print("Ingrese contraseña: ");
					String password = sc.nextLine();
					
					System.out.print("Ingrese cargo: 1=Administrador | 2=Cliente :");
					int cargo = sc.nextInt();
					
					Usuario nuevo = null;
					if(cargo == 1) {
						nuevo = new Admin(usuario,password);
					}else if(cargo == 2){
						nuevo = new Cliente(usuario,password);
					}else {
						System.out.println("Opción incorrecta.");
					}
					
					SistemaRL.registrar(nuevo);
					break;
				case 2:
					//Logeo
					System.out.print("Ingrese usuario: ");
					String user = sc.nextLine();
					
					System.out.print("Ingrese contraseña: ");
					String pass = sc.nextLine();
					
					Usuario logueado = SistemaRL.login(user,pass);
					
					if(logueado != null) {
						System.out.println("Login correcto");
						logueado.mostrarInfo();
					}else{
						System.out.println("Datos incorrectos");
					}
					break;
				case 3:
					SistemaRL.mostrarUsuarios();
					break;
			}
			
		} while(opcion != 4);
		sc.close();
	}
}
