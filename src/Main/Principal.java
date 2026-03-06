package Main;

import java.util.Scanner;

import Dominio.Clientes;
import Implementacion.LogicaMetodos;

public class Principal {

	public static void main(String[] args) {

		Scanner lectura = new Scanner(System.in);
		LogicaMetodos cajero = new LogicaMetodos();

		int numCuenta, menuPrin;
		String nombre;
		String correo;
		double monto;
		Clientes cliente;

		do {
			System.out.println("\n----- MENU CAJERO -----");
			System.out.println("1. ALTA CLIENTE");
			System.out.println("2. CONSULTAR SALDO");
			System.out.println("3. DEPOSITO EN EFECTIVO");
			System.out.println("4. RETIRO EN EFECTIVO");
			System.out.println("5. SALIR");

			lectura = new Scanner(System.in);
			menuPrin = lectura.nextInt();

			switch (menuPrin) {

			case 1:
				try {
					System.out.println("Ingrese número de cuenta");
					lectura = new Scanner(System.in);
					numCuenta = lectura.nextInt();

					System.out.println("Ingrese nombre");
					lectura = new Scanner(System.in);
					nombre = lectura.nextLine();

					System.out.println("Ingrese correo");
					lectura = new Scanner(System.in);
					correo = lectura.nextLine();

					cliente = new Clientes(numCuenta, nombre, correo, 0, true);
					cajero.guardar(cliente);

				} catch (Exception e) {
					System.out.println("Error al registrar: " + e.getMessage());
				}
				break;

			case 2:
				System.out.println("Ingrese número de cuenta");
				lectura = new Scanner(System.in);
				numCuenta = lectura.nextInt();

				double saldo = cajero.consultarSaldo(numCuenta);
				System.out.println("Saldo actual: $" + saldo);
				break;

			case 3:
				System.out.println("Ingrese número de cuenta");
				lectura = new Scanner(System.in);
				numCuenta = lectura.nextInt();

				System.out.println("Ingrese monto a depositar");
				lectura = new Scanner(System.in);
				monto = lectura.nextDouble();

				cajero.depositar(numCuenta, monto);
				break;

			case 4:
				System.out.println("Ingrese número de cuenta");
				lectura = new Scanner(System.in);
				numCuenta = lectura.nextInt();

				Clientes clienteRet = cajero.buscar(numCuenta);

				if (clienteRet == null) {
					System.out.println("Cliente no encontrado.");
					break;
				}

				System.out.println("Ingrese monto a retirar");
				lectura = new Scanner(System.in);
				monto = lectura.nextDouble();

				if (monto <= 0) {
					System.out.println("El retiro debe ser mayor a 0.");
				} else if (monto > clienteRet.getSaldo()) {
					System.out.println("Saldo insuficiente. Ingrese otro monto:");
					lectura = new Scanner(System.in);
					monto = lectura.nextDouble();

					if (monto > 0 && monto <= clienteRet.getSaldo()) {
						cajero.retirar(numCuenta, monto);
					} else {
						System.out.println("Retiro no realizado.");
					}
				} else {
					cajero.retirar(numCuenta, monto);
				}
				break;

			case 5:
				break;

			}

		} while (menuPrin < 5);
	}
}