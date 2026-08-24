package dio.budgetingspringai.domain;

import dio.budgetingspringai.exceptions.ValorNegativoException;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Transaction {

    private TransactionId id;
    private String description;
    private long amount;
    private Category category;

    public Transaction(String description, long amount, Category category){

        if (amount <= 0){
            throw new ValorNegativoException("Não são permitidos números negativos!");
        }

        this.id = new TransactionId();
        this.description = description;
        this.amount = amount;
        this.category = category;
    }
}
