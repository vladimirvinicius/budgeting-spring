package dio.budgetingspringai.exceptions;

public class ValorNegativoException extends RuntimeException{
    public ValorNegativoException(String mensagem){
        super(mensagem);
    }
}
