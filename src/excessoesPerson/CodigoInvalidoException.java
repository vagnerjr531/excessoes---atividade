package excessoesPerson;

public class CodigoInvalidoException extends Exception  {
   
	private static final long serialVersionUID = 1L;

	public CodigoInvalidoException(String msg){
        super(msg);
    }
}
