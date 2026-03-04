package ie.atu.oop_inclass_07.Service;

import ie.atu.oop_inclass_07.Model.LoanData;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibraryService {
    private final List<LoanData> loanDataList = new ArrayList<>();

    public LoanData addLoanData(LoanData loanData) {
        loanDataList.add(loanData);
        return loanData;
    }
    public List<LoanData> getAllLoanData() {
        return loanDataList;
    }
}
