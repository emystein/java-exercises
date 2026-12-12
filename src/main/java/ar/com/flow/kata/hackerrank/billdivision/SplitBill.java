package ar.com.flow.kata.hackerrank.billdivision;

import java.util.List;

public class SplitBill {
    private final Bill bill;
    private final List<SplitBillPart> parts;

    public SplitBill(Bill bill, SplitBillPart... parts) {
        this.bill = bill;
        this.parts = List.of(parts);
    }

    public Integer size() {
        return parts.size();
    }

    public boolean isFairlySplit() {
        return partsThatPaid().stream().allMatch(part -> part.isPaidIn(this));
    }

    private List<SplitBillPart> partsThatPaid() {
        return parts.stream().filter(SplitBillPart::isPaid).toList();
    }

    public Integer owedTo(Diner diner) {
        return paidBy(diner) - originalSplitAmountOf(diner);
    }

    private Integer paidBy(Diner diner) {
        return parts.stream()
                .filter(part -> part.getDiner().equals(diner))
                .filter(SplitBillPart::isPaid)
                .map(SplitBillPart::getPaidAmount)
                .reduce(0, Integer::sum);
    }

    private Integer originalSplitAmountOf(Diner diner) {
        return parts.stream()
                .filter(part -> part.getDiner().equals(diner))
                .map(part -> part.getOwnBillDebt(this))
                .reduce(0, Integer::sum);
    }
}
