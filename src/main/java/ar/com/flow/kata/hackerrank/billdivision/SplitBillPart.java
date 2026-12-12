package ar.com.flow.kata.hackerrank.billdivision;

public class SplitBillPart {
    private Bill ownBill;
    private final Diner diner;
    private boolean isPaid;
    private int paidAmount;

    public SplitBillPart(Bill ownBill, Diner diner) {
        this.ownBill = ownBill;
        this.diner = diner;
    }

    public Diner getDiner() {
        return diner;
    }

    public void excludeItem(int i) {
        ownBill = ownBill.excludeItem(i);
    }

    public void pay(int amountPaid) {
        this.paidAmount = amountPaid;
        this.isPaid = true;
    }

    public int getPaidAmount() {
        return paidAmount;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public boolean isPaidIn(SplitBill splitBill) {
        var splitAmount = ownBill.totalDividedBy(splitBill);
        return paidAmount == splitAmount;
    }

    public Integer getOwnBillDebt(SplitBill splitBill) {
        return ownBill.totalDividedBy(splitBill);
    }
}
