package dio.budgetingspringai.infrastructure.persistence.repository;

import dio.budgetingspringai.domain.Category;
import dio.budgetingspringai.domain.Transaction;
import dio.budgetingspringai.domain.TransactionRepository;
import dio.budgetingspringai.infrastructure.persistence.entity.TransactionEntity;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public class JpaTransactionRepository implements TransactionRepository {
    private final TransactionEntityRepository transactionEntityRepository;

    public JpaTransactionRepository(TransactionEntityRepository transactionEntityRepository) {
        this.transactionEntityRepository = transactionEntityRepository;
    }

    @Override
    public Transaction save(Transaction transaction) {
        var entity = TransactionEntity.from(transaction);
        return transactionEntityRepository.save(entity).toDomain();
    }

    @Override
    public List<Transaction> findAllByCategory(Category category) {
        return transactionEntityRepository.findAllByCategory(category)
                .stream()
                .map(TransactionEntity::toDomain)
                .toList();
    }
}