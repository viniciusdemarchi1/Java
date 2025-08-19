package model;
import java.util.ArrayList;

public class ListaCarro {
  private ArrayList<Carro> carros;
  
  
  
 
public ListaCarro() {
	carros = new ArrayList<>();
}

public boolean addCarro(Carro carro) {
	String modeloC = carro.getModelo();
	if(buscarCarro(modeloC)== -1) {
		carros.add(carro);
		return true;
	}else {
		return false;	
		}
	}


public boolean removeCarro(String modelo) {
	int posicao = buscarCarro(modelo);
	if(posicao >= 0) {
		carros.remove(posicao);
		return true;
	}else {
		return false;
	}
	
	
}

public ArrayList<Carro> listarCarros(){
	return carros;
}

public int buscarCarro(String modelo){
	int i = 0;
	for(Carro carro : carros) {
		if(carro.getModelo().equals(modelo)) {
			return i;
		}
		i++;	
	}
	return -1;
}

public boolean alterarCarro(int indice, String novoModelo, String novoMarca, int novoAno, double novoPreco) {
	if(indice >= 0) {
		carros.get(indice).setModelo(novoModelo);
		carros.get(indice).setMarca(novoMarca);
		carros.get(indice).setAno(novoAno);
		carros.get(indice).setPreco(novoPreco);
		
		return true;
	}else {	
		return false;
	}

}
}
