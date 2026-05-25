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
package br.com.fluentvalidator.context;

/**
 * Represents a validation error with details about the failed validation.
 */
public class Error {

    private final String message;

    private final String field;

    private final Object attemptedValue;

    private final String code;

    /**
     * Creates a new validation error.
     *
     * @param field the name of the field that failed validation
     * @param message the error message describing the validation failure
     * @param code the error code for the validation failure
     * @param attemptedValue the value that failed validation
     * @return a new Error instance
     */
    public static Error create(final String field, final String message, final String code, final Object attemptedValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Protected constructor to create an Error instance.
     *
     * @param field the name of the field that failed validation
     * @param message the error message
     * @param code the error code
     * @param attemptedValue the value that failed validation
     */
    protected Error(final String field, final String message, final String code, final Object attemptedValue) {
        this.field = field;
        this.message = message;
        this.code = code;
        this.attemptedValue = attemptedValue;
    }

    /**
     * Returns the name of the field that failed validation.
     *
     * @return the field name
     */
    public String getField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the error message describing the validation failure.
     *
     * @return the error message
     */
    public String getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the error code for the validation failure.
     *
     * @return the error code
     */
    public String getCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the value that failed validation.
     *
     * @return the attempted value
     */
    public Object getAttemptedValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
