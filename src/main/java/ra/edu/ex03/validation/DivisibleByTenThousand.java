package ra.edu.ex03.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
// Gắn annotation này với validator thực hiện kiểm tra chia hết cho 10.000
@Constraint(validatedBy = DivisibleByTenThousandValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface DivisibleByTenThousand {

    // Thông báo mặc định dùng khi giá trị không thỏa điều kiện
    String message() default "Giá trị phải là bội số của 10.000 VNĐ";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}