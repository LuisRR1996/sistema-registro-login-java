package system;

import java.util.ArrayList;
import model.Usuario;
 
public class SistemaRL {
	static ArrayList<Usuario> usuarios = new ArrayList<>();
	
	//Registrar usuario
	public static void registrar(Usuario u) {
		for(Usuario user : usuarios) {
			if(user.getUsuario().equals(u.getUsuario())) {
				System.out.println("El usuario ya existe.");
				return;
			}	
		}
		usuarios.add(u);
		System.out.println("El usuario ha sido registrado");
	}
	
	//Logeo del usuario
	public static Usuario login(String user, String pass) {
		for(Usuario u : usuarios) {
			if (u.getUsuario().equals(user) &&
					u.getPassword().equals(pass)) {
				return u;
			}
		}
		
		return null;
	}
	
	//Mostrar información - Ejemplo de polimorfismo
	public static void mostrarUsuarios() {
		System.out.println("--- Usuarios ---");
		for(Usuario u : usuarios) {
			u.mostrarInfo();
		}
	}
}
