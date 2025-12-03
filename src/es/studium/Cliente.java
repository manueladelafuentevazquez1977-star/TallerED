package es.studium;


/**
 * Clase Cliente
 * @author Manuela de la Fuente
 * @version 1.0
 */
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
	/**
	 * devuelve dni
	 * @return dni
	 */
	public String getDni()
	{
		return dni; 
	}
	/**
	 * devuelve nombre
	 * @return nombre
	 */
	public String getNombre()
	{
		return nombre; 
	}
		
	/**
	 * devuelve direccion
	 * @return direccion
	 */
	public String getDireccion()
	{
		return direccion; 
	}
	
	
	//SETS
	
	/**
	 * recibe dni
	 * @param dni
	 */
	public void setDni(String dni)
	{
	    this.dni = dni;
	}
	/**
	 * recibe nombre
	 * @param nombre
	 */
	public void setNombre(String nombre) 
	{
	    this.nombre = nombre;
	}
	/**
	 * recibe direccion
	 * @param direccion
	 */
	public void setDireccion(String direccion)
	{
	    this.direccion = direccion;
	}


}


