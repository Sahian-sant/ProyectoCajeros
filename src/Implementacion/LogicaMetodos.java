package Implementacion;

import java.util.ArrayList;
import java.util.List;

import Dominio.Clientes;

import Interface.Metodos;

public class LogicaMetodos implements Metodos {

	private List<Clientes> lista = new ArrayList<Clientes>();

	@Override
	public void guardar(Clientes cliente) {
		// TODO Auto-generated method stub
		for (Clientes c : lista) {
			if (c.getNumCuenta() == cliente.getNumCuenta()) {
				System.out.println("Ese número de cuenta ya existe.");
				return;
			}
		}

		cliente.setSaldo(0);
		lista.add(cliente);
		System.out.println("Cliente registrado correctamente.");
	}

	@Override
	public double consultarSaldo(int numCuenta) {
		// TODO Auto-generated method stub

		Clientes cliente = buscar(numCuenta);

		if (cliente == null) {
			System.out.println("Cliente no encontrado.");
			return 0;
		}

		return cliente.getSaldo();

	}

	@Override
	public void depositar(int numCuenta, double monto) {
		// TODO Auto-generated method stub

		if (monto <= 0) {
			System.out.println("El depósito debe ser mayor a 0.");
			return;
		}

		Clientes cliente = buscar(numCuenta);

		if (cliente == null) {
			System.out.println("Cliente no encontrado.");
			return;
		}

		cliente.setSaldo(cliente.getSaldo() + monto);
		System.out.println("Depósito realizado.");
		System.out.println("Saldo actual: $" + cliente.getSaldo());
	}

	@Override
	public void retirar(int numCuenta, double monto) {
		// TODO Auto-generated method stub
		if (monto <= 0) {
			System.out.println("El retiro debe ser mayor a 0.");
			return;
		}

		Clientes cliente = buscar(numCuenta);

		if (cliente == null) {
			System.out.println("Cliente no encontrado.");
			return;
		}

		if (monto > cliente.getSaldo()) {
			System.out.println("Saldo insuficiente.");
			return;
		}

		cliente.setSaldo(cliente.getSaldo() - monto);
		System.out.println("Retiro realizado.");
		System.out.println("Saldo actual: $" + cliente.getSaldo());

	}

	@Override
	public Clientes buscar(int numCuenta) {
		// TODO Auto-generated method stub
		for (Clientes c : lista) {
			if (c.getNumCuenta() == numCuenta) {
				return c;
			}
		}
		return null;
	}

}
