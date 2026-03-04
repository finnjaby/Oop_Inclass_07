package ie.atu.oop_inclass_07.Controller;

import ie.atu.oop_inclass_07.Model.LoanData;
import ie.atu.oop_inclass_07.Service.LibraryService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/laptopLoan")
public class LibraryController {
    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @PostMapping
    public ResponseEntity<LoanData> addLoanData(@Valid @RequestBody LoanData loanData) {
        LoanData temp= loanData;
        List loanDataList = libraryService.getAllLoanData();
        for(LoanData l : loanDataList){
            if(!Objects.equals(temp.getStartHour(), l.getStartHour())){
                LoanData saved = libraryService.addLoanData(loanData);
                return ResponseEntity.status(HttpStatus.CREATED).body(saved);
            }
        }


    }

    @GetMapping
    public ResponseEntity<List<LoanData>> getAllLoanData(){
        return ResponseEntity.ok(libraryService.getAllLoanData());
    }
}
