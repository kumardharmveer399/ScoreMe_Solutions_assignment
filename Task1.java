import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Task1 {

    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
        // FIX: Initialize the result list before adding accounts.
        // The original null initialization caused a NullPointerException.
        List<LoanAccount> result = new ArrayList<>();

        for (LoanAccount account : accounts) {
            // FIX: dueDate may be null for restructured accounts.
            // Only accounts with a past due date AND positive outstanding
            // balance should be included in the overdue result.
            if (account.getDueDate() != null
                    && account.getDueDate().before(new Date())
                    && account.getOutstandingBalance() > 0) {
                result.add(account);
            }
        }

        return result;
    }
}