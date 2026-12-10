package dio.budgeting;

import dio.budgeting.application.PersistTransactionUseCase;
import dio.budgeting.application.input.PersistTransactionInput;
import dio.budgeting.domain.Category;
import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.TransactionRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class PersistTransactionUseCaseTest {

    private final TransactionRepository repository = mock(TransactionRepository.class);
    private final PersistTransactionUseCase useCase = new PersistTransactionUseCase(repository);

    @Test
    void salvaERetornaOValorEmReais() {
        when(repository.save(any(Transaction.class))).thenAnswer(call -> call.getArgument(0));

        var output = useCase.execute(new PersistTransactionInput("Mercado", 5000, Category.GROCERIES));

        assertEquals(50.0, output.value());
    }

    @Test
    void rejeitaDescricaoVazia() {
        assertRejected(new PersistTransactionInput(" ", 5000, Category.GROCERIES));
    }

    @Test
    void rejeitaValorZero() {
        assertRejected(new PersistTransactionInput("Mercado", 0, Category.GROCERIES));
    }

    @Test
    void rejeitaCategoriaAusente() {
        assertRejected(new PersistTransactionInput("Mercado", 5000, null));
    }

    private void assertRejected(PersistTransactionInput input) {
        assertThrows(IllegalArgumentException.class, () -> useCase.execute(input));
        verifyNoInteractions(repository);
    }
}
