package ar.com.flow.kata.bingoboard;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CellTest {
    @Test
    void anEmptyCellIsAbsentAndCannotBeMarked() {
        Cell cell = new EmptyCell(new Coordinate(1, 2));

        assertThat(cell.hasContent()).isFalse();
        assertThat(cell.isMarked()).isFalse();
        assertThatThrownBy(cell::mark)
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Cannot mark an empty cell");
    }

    @Test
    void markingPreservesThePositionAndValueAndLeavesTheOriginalUnmarked() {
        Cell cell = new UnmarkedCell(new Coordinate(1, 2), "42");
        Cell marked = cell.mark();

        assertThat(cell.hasContent()).isTrue();
        assertThat(cell.isMarked()).isFalse();
        assertThat(marked.hasContent()).isTrue();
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
