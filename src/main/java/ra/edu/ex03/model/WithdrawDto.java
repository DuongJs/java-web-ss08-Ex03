package ra.edu.ex03.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import ra.edu.ex03.validation.DivisibleByTenThousand;

public class WithdrawDto {
    @NotNull(message = "Vui lòng nhập số tiền cần rút")
    @Min(value = 50000, message = "Số tiền rút phải từ 50.000 VNĐ trở lên")
    @DivisibleByTenThousand(message = "Số tiền rút phải chia hết cho 10.000 VNĐ")
    private Long withdrawAmount;

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}