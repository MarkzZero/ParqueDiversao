package controller;

import fila.Fila;
import model.Pessoa;

public class ParqueController {

	public ParqueController() {}
	
	public void brinquedo(Fila<Object> fila) {
		while(!fila.isEmpty()) {
			try {
				Pessoa p = (Pessoa) fila.remove();
				if(p.getAltura() > 1.60 || p.getIdade() > 16) {
					System.out.println(p.getNome() + " tem a altura e/ou a idade adequada para o brinquedo. Autorização concedida.");
				}else {
					System.out.println(p.getNome() + " não tem a altura e/ou a idade adequada para o brinquedo. Autorização negada.");
				}
			} catch (Exception e) {
				System.err.println(e.getMessage());
			}
		
		}
	}

}
