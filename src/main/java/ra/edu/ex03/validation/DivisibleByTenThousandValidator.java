package ra.edu.ex03.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DivisibleByTenThousandValidator implements ConstraintValidator<DivisibleByTenThousand, Long> {

    @Override
    public boolean isValid(Long amount, ConstraintValidatorContext context) {
        if (amount == null) {
            return true;
        }
        return isDivisibleByTenThousand(amount);
    }

    private boolean isDivisibleByTenThousand(Long amount) {
        return amount % 10000 == 0;
    }
}