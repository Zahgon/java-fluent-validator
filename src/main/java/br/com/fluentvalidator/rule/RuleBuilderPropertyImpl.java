/*
 * Copyright 2019 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package br.com.fluentvalidator.rule;

import java.util.Collection;
import java.util.LinkedList;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import br.com.fluentvalidator.Validator;
import br.com.fluentvalidator.builder.AttemptedValue;
import br.com.fluentvalidator.builder.Code;
import br.com.fluentvalidator.builder.Critical;
import br.com.fluentvalidator.builder.FieldName;
import br.com.fluentvalidator.builder.HandleInvalidField;
import br.com.fluentvalidator.builder.Message;
import br.com.fluentvalidator.builder.Must;
import br.com.fluentvalidator.builder.RuleBuilderProperty;
import br.com.fluentvalidator.builder.WhenProperty;
import br.com.fluentvalidator.builder.WheneverProperty;
import br.com.fluentvalidator.builder.WithValidator;
import br.com.fluentvalidator.context.ValidationContext;
import br.com.fluentvalidator.exception.ValidationException;
import br.com.fluentvalidator.handler.HandlerInvalidField;

/**
 * Implementation of RuleBuilderProperty for building validation rules on individual properties.
 * Provides fluent API for configuring validation rules on properties.
 *
 * @param <T> the type of object being validated
 * @param <P> the type of the property being validated
 */
public class RuleBuilderPropertyImpl<T, P> extends AbstractRuleBuilder<T, P, WhenProperty<T, P>, WheneverProperty<T, P>> implements RuleBuilderProperty<T, P>, WhenProperty<T, P>, WheneverProperty<T, P> {

    private final Collection<Rule<P>> rules = new LinkedList<>();

    private final RuleProcessorStrategy ruleProcessor = RuleProcessorStrategy.getFailFast();

    private ValidationRule<P, P> currentValidation;

    /**
     * Constructs a new RuleBuilderPropertyImpl with a field name and function.
     *
     * @param fieldName the field name to use in error messages
     * @param function the function to extract the property value
     */
    public RuleBuilderPropertyImpl(final String fieldName, final Function<T, P> function) {
        super(fieldName, function);
    }

    /**
     * Constructs a new RuleBuilderPropertyImpl with only a function.
     *
     * @param function the function to extract the property value
     */
    public RuleBuilderPropertyImpl(final Function<T, P> function) {
        super(function);
    }

    /**
     * Applies all validation rules to the property of the instance.
     *
     * @param instance the instance to validate
     * @return true if all validations pass, false otherwise
     */
    @Override
    public boolean apply(final T instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the whenever condition for the current validation rule.
     *
     * @param whenever the predicate that determines when to apply the rule
     * @return the WheneverProperty builder for chaining
     */
    @Override
    public WheneverProperty<T, P> whenever(final Predicate<P> whenever) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the must predicate for the current validation rule.
     *
     * @param must the predicate that must be satisfied
     * @return the Must builder for chaining
     */
    @Override
    public Must<T, P, WhenProperty<T, P>, WheneverProperty<T, P>> must(final Predicate<P> must) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the error message for the current validation rule using a static string.
     *
     * @param message the error message
     * @return the Message builder for chaining
     */
    @Override
    public Message<T, P, WhenProperty<T, P>, WheneverProperty<T, P>> withMessage(final String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the error message for the current validation rule using a function.
     *
     * @param message the function to generate the error message
     * @return the Message builder for chaining
     */
    @Override
    public Message<T, P, WhenProperty<T, P>, WheneverProperty<T, P>> withMessage(final Function<T, String> message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the error code for the current validation rule using a static string.
     *
     * @param code the error code
     * @return the Code builder for chaining
     */
    @Override
    public Code<T, P, WhenProperty<T, P>, WheneverProperty<T, P>> withCode(final String code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the error code for the current validation rule using a function.
     *
     * @param code the function to generate the error code
     * @return the Code builder for chaining
     */
    @Override
    public Code<T, P, WhenProperty<T, P>, WheneverProperty<T, P>> withCode(final Function<T, String> code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the field name for the current validation rule using a static string.
     *
     * @param fieldName the field name
     * @return the FieldName builder for chaining
     */
    @Override
    public FieldName<T, P, WhenProperty<T, P>, WheneverProperty<T, P>> withFieldName(final String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the field name for the current validation rule using a function.
     *
     * @param fieldName the function to generate the field name
     * @return the FieldName builder for chaining
     */
    @Override
    public FieldName<T, P, WhenProperty<T, P>, WheneverProperty<T, P>> withFieldName(final Function<T, String> fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the attempted value for the current validation rule using a static value.
     *
     * @param attemptedValue the attempted value
     * @return the AttemptedValue builder for chaining
     */
    @Override
    public AttemptedValue<T, P, WhenProperty<T, P>, WheneverProperty<T, P>> withAttempedValue(final Object attemptedValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the attempted value for the current validation rule using a function.
     *
     * @param attemptedValue the function to generate the attempted value
     * @return the AttemptedValue builder for chaining
     */
    @Override
    public AttemptedValue<T, P, WhenProperty<T, P>, WheneverProperty<T, P>> withAttempedValue(final Function<T, Object> attemptedValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Marks the current validation rule as critical.
     *
     * @return the Critical builder for chaining
     */
    @Override
    public Critical<T, P, WhenProperty<T, P>, WheneverProperty<T, P>> critical() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Marks the current validation rule as critical with a custom exception class.
     *
     * @param clazz the custom ValidationException class
     * @return the Critical builder for chaining
     */
    @Override
    public Critical<T, P, WhenProperty<T, P>, WheneverProperty<T, P>> critical(final Class<? extends ValidationException> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets a custom handler for invalid field scenarios.
     *
     * @param handlerInvalidField the handler to process invalid field events
     * @return the HandleInvalidField builder for chaining
     */
    @Override
    public HandleInvalidField<T, P, WhenProperty<T, P>, WheneverProperty<T, P>> handlerInvalidField(final HandlerInvalidField<P> handlerInvalidField) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Associates a validator to be applied to the property value.
     *
     * @param validator the validator to apply
     * @return the WithValidator builder for chaining
     */
    @Override
    public WithValidator<T, P, WhenProperty<T, P>, WheneverProperty<T, P>> withValidator(final Validator<P> validator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the when condition for the current validation rule.
     *
     * @param predicate the predicate that must be true for validation to proceed
     * @return the When builder for chaining
     */
    @Override
    public WhenProperty<T, P> when(final Predicate<P> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal class for validation rules that use a must predicate.
     */
    class ValidationRuleInternal extends AbstractValidationRule<P, P> {

        /**
         * Constructs a new ValidationRuleInternal.
         *
         * @param fieldName the field name function
         * @param must the must predicate
         */
        ValidationRuleInternal(final Function<T, String> fieldName, final Predicate<P> must) {
            super.must(must);
            super.withFieldName(fieldName);
        }

        @Override
        public boolean support(final P instance) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean apply(final Object obj, final P instance) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Internal class for validation rules that use a whenever predicate.
     */
    class ValidatorRuleInternal extends AbstractValidationRule<P, P> {

        /**
         * Constructs a new ValidatorRuleInternal.
         *
         * @param fieldName the field name function
         * @param whenever the whenever predicate
         */
        ValidatorRuleInternal(final Function<T, String> fieldName, final Predicate<P> whenever) {
            super.whenever(whenever);
            super.withFieldName(fieldName);
        }

        @Override
        public boolean support(final P instance) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean apply(final Object obj, final P instance) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
