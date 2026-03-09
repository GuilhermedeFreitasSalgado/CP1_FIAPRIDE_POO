package br.com.fiapride.main;

import br.com.fiapride.model.veiculos;

public class SistemaPrincipal {

	public static void main(String[] args) {

		veiculos motorista1 = new veiculos("Carlos", "ABC-1234");
		System.out.println("Reabastecimento do motorista 1");
		motorista1.adicionarGasolina(50.0);

		System.out.println("Primeira viagem realizada, gasto de gasolina anotado");
		motorista1.gastarGasolina(25.0);

		System.out.println("Dono: " + motorista1.getMotorista() + " | Placa: " + motorista1.getPlaca() + " | Gasolina: "
				+ motorista1.getGasolina());

	}
}