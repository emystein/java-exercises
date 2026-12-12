package ar.com.flow.kata.hackerrank.billdivision;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BillDivisionTest {
    private Diner brian = new Diner("Brian");
    private Diner anna = new Diner("Anna");
    private List<Integer> items = List.of(3, 10, 2, 9);
    private Bill bill = new Bill(items);

    @Test
    public void billIsFairlySplit() {
        SplitBillPart briansPart = new SplitBillPart(bill, brian);
        SplitBillPart annasPart = new SplitBillPart(bill, anna);
        annasPart.excludeItem(1);
        annasPart.pay(7);
        SplitBill splitBill = bill.split(briansPart, annasPart);
        assertTrue(splitBill.isFairlySplit());
    }

    @Test
    public void brianOwes5ToAnna() {
        SplitBillPart briansPart = new SplitBillPart(bill, brian);
        SplitBillPart annasPart = new SplitBillPart(bill, anna);
        annasPart.excludeItem(1);
        annasPart.pay(12);
        SplitBill splitBill = bill.split(briansPart, annasPart);
        assertFalse(splitBill.isFairlySplit());
        assertEquals(5, splitBill.owedTo(anna));
    }
}