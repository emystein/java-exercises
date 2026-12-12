package ar.com.flow.kata.hackerrank.billdivision;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Bill {
    private final List<Integer> items;
    private final Integer total;

    public Bill(List<Integer> items) {
        this.items = items;
        this.total = this.items.stream().reduce(0, Integer::sum);
    }

    public List<Integer> getItems() {
        return items;
    }

    public Integer getTotal() {
        return total;
    }

    public Bill excludeItem(int k) {
        var newItems = IntStream.range(0, items.size())
                .filter(i -> i != k)
                .mapToObj(items::get)
                .collect(Collectors.toList());
        return new Bill(newItems);
    }

    public SplitBill split(SplitBillPart... parts) {
        return new SplitBill(this, parts);
    }

    public Integer totalDividedBy(SplitBill splitBill) {
        return total / splitBill.size();
    }
}
