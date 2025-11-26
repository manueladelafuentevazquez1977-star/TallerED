package es.studium;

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
	public int getId()
	{
		return id;
	}
	
	public double getSaldo()
	{
		return saldo;
	}
	
	public Cliente getCliente()
	{
		return cliente; 
	}

	
	//SETS
	
	public void setId(int id)
	{
		this.id= id;
	}
	
	public void setSaldo(double saldo)
	{
		this.saldo=saldo;
	}
	
	public void setCliente(Cliente cliente)
	{
		this.cliente=cliente; 
	}
}