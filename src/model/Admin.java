package model;

public class Admin extends Usuario{
	 
	public Admin(String usuario, String password) {
		//Invocamos al constructor del padre
		super(usuario,password);
	}
	
	@Override //Con Override sobreescribimos nuestro metodo
	public void mostrarInfo() {
		System.out.println("Administrador: " + getUsuario() + " (Acceso total)");
	}
}
