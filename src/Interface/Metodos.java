package Interface;

import Dominio.Clientes;

public interface Metodos {
	public void guardar(Clientes cliente);

	public Clientes buscar(int numCuenta);

	public double consultarSaldo(int numCuenta);

	public void depositar(int numCuenta, double monto);

	public void retirar(int numCuenta, double monto);
}