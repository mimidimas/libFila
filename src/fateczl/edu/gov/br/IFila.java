package fateczl.edu.gov.br;

public interface IFila <T>{
	public boolean isEmpty();
	public  void insert(T dado);
	public T remove() throws Exception;
	public int size();
	public void list() throws Exception;
	
}
