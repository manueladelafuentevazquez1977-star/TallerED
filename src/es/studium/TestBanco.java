package es.studium;
/**
 * Class TestBanco, para comprobar el funcionamineto de las cuentas de los clientes
 * @author Manuela de la Fuente
 * @version 1.0
 */
public class TestBanco
{
/**
 * Modifica el saldo
 * @param numero (la cantidad modificable)
 * @param cuenta (cuenta que se modifica)
 */
		public static void calcularSaldo(int numero, Cuenta cuenta)
		{
			cuenta.setSaldo(cuenta.getSaldo()+ numero );
			
		}
		
	public static final int  SALDOMINIMO = 100;/*extraer una constante*/
	public static void main(String[] args)
	{
	/* Antonio y Beatriz se hacen clientes del banco */
		String texto = "La cuenta de"; /* variable local*/
	Cliente antonio = new Cliente("123456789Z", "Antonio Alonso", "Av.Pueblo Saharaui, s/n");
	Cliente beatriz = new Cliente("987654321A", "Beatriz Benítez","Calle Sol, 4");
	
	/* Por defecto, todas las cuentas nuevas tienen 100€ */
	Cuenta cuentaAntonio = new Cuenta(48151, 100, antonio);
	Cuenta cuentaBeatriz = new Cuenta(62342, 100, beatriz);
	
	/* Antonio y Beatriz consultan el saldo */
	
	System.out.println(texto  + cuentaAntonio.getCliente().getNombre() + " tiene " + cuentaAntonio.getSaldo() + "euros.");
	System.out.println(texto + cuentaBeatriz.getCliente().getNombre() + " tiene " + cuentaBeatriz.getSaldo() + "euros.");
	
	/* Beatriz transfiere 50€ a Antonio */
	//cuentaBeatriz.setSaldo(cuentaBeatriz.getSaldo() - 50);
	
	calcularSaldo(-50, cuentaBeatriz );
	
	//cuentaAntonio.setSaldo(cuentaAntonio.getSaldo() + 50); 
	calcularSaldo(+50, cuentaAntonio);
	
	/* Antonio y Beatriz vuelven a consultar su saldo para comprobar
	que todo ha ido bien */
	System.out.println(texto + cuentaAntonio.getCliente().getNombre() + " tiene " + cuentaAntonio.getSaldo() + "euros.");
	System.out.println(texto + cuentaBeatriz.getCliente().getNombre() + " tiene " + cuentaBeatriz.getSaldo() + "euros.");
	
	
	/* Antonio gana 100€ en una rifa y lo ingresa en su cuenta */
	cuentaAntonio.setSaldo(cuentaAntonio.getSaldo() + SALDOMINIMO);
	
	/* Beatriz tiene que pagar 30€ a hacienda y retira el dinero */
	cuentaBeatriz.setSaldo(cuentaBeatriz.getSaldo() - 30);
	
	/* Antonio y Beatriz consultan de nuevo el saldo de su cuenta. */
	System.out.println(texto + cuentaAntonio.getCliente().getNombre() + " tiene " + cuentaAntonio.getSaldo() + "euros.");
	System.out.println(texto + cuentaBeatriz.getCliente().getNombre() + " tiene " + cuentaBeatriz.getSaldo() + "euros.");
	
	
	/* Antonio transfiere 50€ a Beatriz y vuelven a consultar el saldo de
	su cuenta */
	cuentaAntonio.setSaldo(cuentaAntonio.getSaldo() - 50);
	cuentaBeatriz.setSaldo(cuentaBeatriz.getSaldo() + 50);
	

	System.out.println(texto + cuentaAntonio.getCliente().getNombre() + " tiene " + cuentaAntonio.getSaldo() + "euros.");
	System.out.println(texto + cuentaBeatriz.getCliente().getNombre() + " tiene " + cuentaBeatriz.getSaldo() + "euros.");
	}

}
