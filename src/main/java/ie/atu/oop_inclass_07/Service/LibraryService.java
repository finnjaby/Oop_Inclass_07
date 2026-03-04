package ie.atu.oop_inclass_07.Service;

import ie.atu.oop_inclass_07.Model.LoanData;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibraryService {
    private final List<LoanData> loanData = new ArrayList<>();

    public LoanData addLoanData(LoanData loanData) {
        this.loanData.add(loanData);
        return loanData;
    }
    public List<LoanData> getLoanData() {
        return loanData;
    }
}
