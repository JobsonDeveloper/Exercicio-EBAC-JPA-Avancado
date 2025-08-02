/**
 * 
 */
package br.com.jobson;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import br.com.jobson.dao.AcessorioDao;
import br.com.jobson.dao.CarroDao;
import br.com.jobson.dao.IAcessorioDao;
import br.com.jobson.dao.ICarroDao;
import br.com.jobson.dao.IMarcaDao;
import br.com.jobson.dao.MarcaDao;
import br.com.jobson.domain.Acessorio;
import br.com.jobson.domain.Carro;
import br.com.jobson.domain.Marca;

/**
 * 
 */
public class CarroTest {

	private ICarroDao carroDao;
	private IMarcaDao marcaDao;
	private IAcessorioDao acessorioDao;

	public CarroTest() {

		carroDao = new CarroDao();
		marcaDao = new MarcaDao();
		acessorioDao = new AcessorioDao();

	}

	@Test
	public void CadastroTest() {
		Carro carro = new Carro();
		Marca marca = criaMarca("Dodge");
		Acessorio acessorio = criaAcessorio("Nitro",
				"O carro que todos querem, mas nem todos tem coragem de leva-lo ao limite.", 500.000);

		// CARRO ----
		carro.setNome("Challenger");
		carro.setValor(700000.000);
		
		marca.addCarro(carro);
		acessorio.setCarro(carro);
		
		carro.setMarca(marca);
		carro.addAcessorio(acessorio);

		carro = carroDao.cadastrar(carro);

		assertNotNull(carro);
		assertNotNull(marca.getId());
		assertNotNull(acessorio.getId());
		assertTrue(marca.getCarros().contains(carro));
		assertEquals(acessorio.getCarro(), carro);
		assertTrue(carro.getAcessorios().contains(acessorio));
	}

	public Marca criaMarca(String nome) {
		Marca marca = new Marca();
		Carro carro = new Carro();
		
		marca.setNome(nome);
		carro.setMarca(marca);
		
		return marcaDao.cadastrar(marca);
	}

	public Acessorio criaAcessorio(String nome, String descricao, Double valor) {
		Acessorio acessorio = new Acessorio();
		acessorio.setNome(nome);
		acessorio.setDescricao(descricao);
		acessorio.setValor(valor);

		return acessorioDao.cadastrar(acessorio);
	}
}
