package ie.atu.oop_inclass_07.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoanData {
   @NotNull(message = "ID required")
    private long loanId;
    @NotBlank(message = "Tag required")
    private String loanTag;
  @NotBlank(message = "Student email required")
    private String studentEmail;
  @NotBlank(message = "Date required")
    private String loanDate;
  @Positive(message = "Start time required")
    private int startHour;
    @Positive(message = "Loan duration must be greater than 0")
    private int durationHours;
}
