package br.com.fiapride.model;

public class veiculos {

	private String motorista;
	private String placa;
	private double gasolina;

	public veiculos(String motorista, String placa) {
		this.motorista = motorista;
		this.placa = placa;
		this.gasolina = 0.0;
	}

	public double getGasolina() {
		return this.gasolina;
	}

	private void setGasolina(double valor) {
		if (valor >= 0) {
			this.gasolina = valor;
		} else {
			System.out.println("Erro: tentativa de inserir valor negativo impedida");
		}
	}

	public String getMotorista() {
		return this.motorista;
	}

	private void setMotorista(String motorista) {
		this.motorista = motorista;
	}

	public String getPlaca() {
		return this.placa;
	}

	private void setPlaca(String placa) {
		this.placa = placa;
	}

	public void adicionarGasolina(double litros) {
		if (litros > 0) {
			this.gasolina += litros;
		} else {
			System.out.println("Erro: valor inválido para abastecimento");
		}
	}

	public void gastarGasolina(double litros) {
		if (litros >= 0) {
			this.gasolina -= litros;
		} else {
			System.out.println("Erro: gasolina insuficiente ou valor inválido");
		}
	}
}