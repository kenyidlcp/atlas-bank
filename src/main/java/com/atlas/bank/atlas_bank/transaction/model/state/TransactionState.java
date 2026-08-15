package com.atlas.bank.atlas_bank.transaction.model.state;

import com.atlas.bank.atlas_bank.transaction.model.TransactionStatus;

public sealed interface TransactionState
        permits PendingState, ValidatedState, ExecutedState, RejectedState, ReversedState {

    TransactionStatus status();

    default TransactionState execute() {
        throw new IllegalStateException("No se puede ejecutar la transacción en estado: " + status());
    }

    default TransactionState validate() {
        throw new IllegalStateException("No se puede validar la transacción en estado: " + status());
    }

    default  TransactionState reject(String reason) {
        throw new IllegalStateException("No se puede rechazar la transacción en estado: " + status());
    }

    default TransactionState reverse() {
        throw new IllegalStateException("No se puede revertir la transacción en estado: " + status());
    }
}
