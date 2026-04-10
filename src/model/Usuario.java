package model;

public class Usuario {
	 
	//Atributos
	private String usuario;
	private String password;
	
	//Constructor con parametros
	public Usuario(String usuario, String password) {
		this.usuario = usuario;
		this.password = password;
	}
	
	//Getters
	public String getUsuario(){
		return usuario;
	}
	
	public String getPassword(){
		return password;
	}
	
	//Metodo que nos muestre
	public void mostrarInfo(){
		System.out.println("Usuario: " + usuario);
	}
}
