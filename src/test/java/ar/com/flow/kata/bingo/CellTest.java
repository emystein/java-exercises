package ar.com.flow.kata.bingo;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CellTest {
    @Test
    void markingPreservesThePositionAndValueAndLeavesTheOriginalUnmarked() {
        Cell cell = new UnmarkedCell(new Coordinate(1, 2), "42");
        Cell marked = cell.mark();

        assertThat(cell.isMarked()).isFalse();
        assertThat(marked.isMarked()).isTrue();
        assertThat(marked.coordinate()).isEqualTo(new Coordinate(1, 2));
        assertThat(marked.value()).isEqualTo("42");
    }

    @Test
    void equalityDependsOnPositionAndMarkedStateButIgnoresValue() {
        Cell cell = new UnmarkedCell(new Coordinate(1, 2), "42");
        Cell samePosition = new UnmarkedCell(new Coordinate(1, 2), "7");

        assertThat(cell).isEqualTo(samePosition);
        assertThat(cell.hashCode()).isEqualTo(samePosition.hashCode());
        assertThat(cell.mark()).isEqualTo(samePosition.mark());
        assertThat(cell).isNotEqualTo(new UnmarkedCell(new Coordinate(2, 1), "42"));
        assertThat(cell).isNotEqualTo(cell.mark());
    }

    @Test
    void markingAnAlreadyMarkedCellReturnsTheSameCell() {
        Cell cell = new MarkedCell(new Coordinate(1, 2), "42");

        assertThat(cell.mark()).isSameAs(cell);
    }
}
