package es.studium;

/**
 * Clase Cuenta
 * @author Manuela de la Fuente
 * @version 1.0
 */
public class Cuenta
{
	//Atributos
	private int id; 
	private double saldo;
	private Cliente cliente; 

	
	//Constructores
	/**
	 * Aquí creo la cuenta vacía: id a 0, saldo a 0 y sin cliente puesto todavía
	 */
	public Cuenta()
	{
		this.id=0;
		this.saldo=0;
		this.cliente=null;
	}
	
	/**
	 * Este lo uso para crear la cuenta que ya está completa, poniendo el id, el saldo con el que empieza  y el cliente al que pertenece.
	 * @param id
	 * @param saldo
	 * @param cliente
	 */
	public Cuenta(int id, double saldo, Cliente cliente) 
	{
		this.id=id; 
		this.saldo=saldo;
		this.cliente=cliente;
		
	}
	
	//GETS
	/**
	 * develve id
	 * @return id
	 */
	public int getId()
	{
		return id;
	}
	/**
	 * devuelve saldo
	 * @return saldo
	 */
	public double getSaldo()
	{
		return saldo;
	}
	
	/**
	 * devuelve cliente
	 * @return cliente
	 */
	public Cliente getCliente()
	{
		return cliente; 
	}

	
	//SETS
	/**
	 * recibe id
	 * @param id
	 */
	public void setId(int id)
	{
		this.id= id;
	}
	/**
	 * recibe saldo
	 * @param saldo
	 */
	public void setSaldo(double saldo)
	{
		this.saldo=saldo;
	}
	/**
	 * recibe cliente
	 * @param cliente
	 */
	public void setCliente(Cliente cliente)
	{
		this.cliente=cliente; 
	}
}