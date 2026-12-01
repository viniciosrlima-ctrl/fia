package com.senai.fia;

import com.senai.fia.entity.Carro;
import com.senai.fia.entity.Piloto;
import com.senai.fia.entity.Pista;
import com.senai.fia.entity.TempoDeVolta;
import com.senai.fia.repository.CarroRepository;
import com.senai.fia.repository.PilotoRepository;
import com.senai.fia.repository.PistaRepository;
import com.senai.fia.repository.TempoDeVoltaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FiaApplication implements CommandLineRunner {
	@Autowired
    PilotoRepository pilotoRepository;
	@Autowired
    CarroRepository carroRepository;
	@Autowired
	TempoDeVoltaRepository tempoDeVoltaRepository;
	@Autowired
	PistaRepository pistaRepository;
	public static void main(String[] args) {
		SpringApplication.run(FiaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Piloto piloto = new Piloto();
		piloto.setNome("Kauan");
		piloto.setCarteira("FIA 2026");
		piloto.setNumero(4);
		piloto.setPonutacao(0.0);
		piloto.setIdade(21);

		Carro carro = new Carro();
		carro.setMarca("Honda");
		carro.setModelo("Civic");
		carro.setAno(2016);
		carro.setIdentificacao("AKG 3452");
		carro.setPeso(504.8);
		carro.setWhp(76);

		TempoDeVolta tempo = new TempoDeVolta();
		tempo.setMinutos(5);
		tempo.setSegundos(23);
		tempo.setMs(33);
		tempo.setPista("Arabia Saudita");
		tempo.setPiloto(piloto);
		tempo.setCarro(carro);


		Pista p = new Pista();
		p.setPais("Japão");
		p.setMetros(3232.9);
		p.setTipo("Offroad");

		pilotoRepository.save(piloto);
		carroRepository.save(carro);
		tempoDeVoltaRepository.save(tempo);
		pistaRepository.save(p);
	}
}
