package model;

public class Cliente extends Usuario{
	 
	public Cliente(String usuario, String password) {
		//Invocamos al constructor del padre
		super(usuario,password);
	}
	
	@Override //Con Override sobreescribimos nuestro metodo
	public void mostrarInfo() {
		System.out.println("Cliente: " + getUsuario());
	}
}
