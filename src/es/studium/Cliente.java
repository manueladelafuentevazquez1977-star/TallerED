package es.studium;


	//Atributos
	public class Cliente
	{
		private String dni;
		private String nombre;  
		private String direccion; 
		
	//Constructores	
	public Cliente()
	{
		this.dni="";
		this.nombre="";
		this.direccion="";
		
	}
	
	
	public Cliente(String nombre, String dni, String direccion)
	{
		this.dni=dni;
		this.nombre="";
		this.direccion=direccion;
			
	}
	//GETS
	public String getDni()
	{
		return dni; 
	}
	
	public String getNombre()
	{
		return nombre; 
	}
		
	
	public String getDireccion()
	{
		return direccion; 
	}
	
	
	//SETS
	
	public void setDni(String dni)
	{
	    this.dni = dni;
	}
	
	public void setNombre(String nombre) 
	{
	    this.nombre = nombre;
	}
	
	public void setDireccion(String direccion)
	{
	    this.direccion = direccion;
	}


}


