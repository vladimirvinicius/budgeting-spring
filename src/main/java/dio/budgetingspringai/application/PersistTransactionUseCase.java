package dio.budgetingspringai.application;

import dio.budgetingspringai.application.input.PersistTransactionInput;
import dio.budgetingspringai.application.output.TransactionOutput;
import dio.budgetingspringai.domain.Transaction;
import dio.budgetingspringai.domain.TransactionRepository;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;


@Service
public class PersistTransactionUseCase {

    private final TransactionRepository transactionRepository;

    public PersistTransactionUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(name = "persist-transaction", description = "Persiste uma nova transação financeira")
    public TransactionOutput execute(PersistTransactionInput input) {
        var transaction = transactionRepository.save(
                new Transaction(input.description(), input.amount(), input.category()));

        return TransactionOutput.from(transaction);
    }

}
