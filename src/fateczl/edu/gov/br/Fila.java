package fateczl.edu.gov.br;

public class Fila<T> implements IFila<T> {
	No<T> inicio;
	No<T> fim;
	
	public Fila () {
		inicio = null;
		fim = null;
		
	}

	@Override
	public boolean isEmpty() {
		if(inicio == null && fim == null) {
			return true;
		}else {
			return false;
		}
	}

	@Override
	public void insert(T dado) {
		No<T> elemento = new No<T>();
		
		elemento.dado = dado;
		elemento.proximo = null;
		if(isEmpty()) {
			fim = elemento;
			inicio = elemento;
		}else {
			fim.proximo = elemento;
			fim = elemento;
		}
	}
	

	@Override
	public T remove() throws Exception{
		if(isEmpty()) {
			throw new Exception("Fila vazia"); 
		}
		T valor = inicio.dado;
		if(inicio == fim && inicio != null) { // fila de um elemento
			inicio = null;
			fim = null;
		}else {
			inicio = inicio.proximo;
		}
		
		return valor;
	}

	@Override
	public int size() {
		int i = 0;
		if(!isEmpty()) {
			No aux = inicio;
			while(aux != null) {
				i++;
				aux = aux.proximo;
			}
		}
		return i;
	}

	@Override
	public void list() throws Exception {
		if(!isEmpty()) {
			No aux = inicio;
			while(aux != null) {
				System.out.print(aux.dado + " ");
				aux = aux.proximo;
			}
		}
	}	
}
