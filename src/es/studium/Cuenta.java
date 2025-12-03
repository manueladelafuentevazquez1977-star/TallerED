package es.studium;

/**
 * Clase Cliente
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
	public Cuenta()
	{
		this.id=0;
		this.saldo=0;
		this.cliente=null;
	}
	
	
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