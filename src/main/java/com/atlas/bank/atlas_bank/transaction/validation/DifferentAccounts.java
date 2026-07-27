package com.atlas.bank.atlas_bank.transaction.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = DifferentAccountsValidator.class)
public @interface DifferentAccounts {

    String message() default "Las cuentas de origen y destino no pueden ser la misma";

    Class<?>[] groups() default {}; //Permite agrupar validaciones para ejecutar solo algunas según el contexto
                                    //Validar ciertos campos al crear o al actualizar.

    Class<? extends Payload>[] payload() default {}; //Permite clasificar la severidad del error
                                                    // Marcar una validación como advertencia o error crítico.
}
