package view;

import java.util.Random;

import controller.ParqueController;
import fila.Fila;
import model.Pessoa;

public class Principal {

	public static void main(String[] args) {
		Fila<Object> f = new Fila<>();
		ParqueController p = new ParqueController();
		Random random = new Random();
		for(int i = 1; i < 31; i++) {
			int idade = random.nextInt(31) + 10;
			float altura = random.nextFloat() * 0.65f + 1.35f;
			f.Insert(new Pessoa("Pessoa" + i, idade, altura));
		}
		
		p.brinquedo(f);	
	}

}
