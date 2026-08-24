package dio.budgetingspringai.infrastructure.http.request;

import dio.budgetingspringai.application.input.PersistTransactionInput;
import dio.budgetingspringai.domain.Category;

public record TransactionRequest(String description, Category category, long amount) {
    public PersistTransactionInput toInput() {
        return new PersistTransactionInput(description, amount, category);
    }
}
