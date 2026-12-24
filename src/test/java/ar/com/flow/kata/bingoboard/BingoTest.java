package ar.com.flow.kata.bingoboard;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

/**
 * This class is identical to {@link BingoTest} but all BDD-style methods are
 * inlined (and thus this test does depend at multiple points on the
 * implementation details of {@link BingoBoard})
 */
class BingoTest {

	BingoBoard board;

	@Test
	void anNewlyCreatedBoardIsNotInitialized() {
		board = new BingoBoard(1, 1);
		assertThat(board.isInitialized()).isFalse();
		assertThat(board.isMarked(new Coordinate(0, 0))).isFalse();
	}

	@Test
	void aBoardRejectsNegativeDimensions() {
		assertThatThrownBy(() -> new BingoBoard(-1, 1)).isInstanceOf(NegativeArraySizeException.class);
		assertThatThrownBy(() -> new BingoBoard(0, -1)).isInstanceOf(NegativeArraySizeException.class);
	}

	@Test
	void aNewBoardHasAnEmptyCellAtEachCoordinate() {
		board = new BingoBoard(2, 3);

		for (int x = 0; x < 2; x++) {
			for (int y = 0; y < 3; y++) {
				Coordinate coordinate = new Coordinate(x, y);
				assertThat(board.cellAt(coordinate)).isEqualTo(new EmptyCell(coordinate));
			}
		}
		assertThat(board.allFilledCells()).isEmpty();
	}

	@Test
	void aCellAtCoordinateOutsideTheBoardShouldNotBeDefined() {
		board = new BingoBoard(2, 2);
		Coordinate coordinateOutsideTheBoard = new Coordinate(-1, -1);
		assertThatThrownBy(() -> board.cellAt(coordinateOutsideTheBoard))
				.isInstanceOf(IllegalStateException.class)
				.hasMessage("Cell not defined");
	}

	@Test
	void onlyDefinedCellsCountAsFilledEvenWhenTheValueIsAnEmptyString() {
		board = new BingoBoard(2, 1);
		Coordinate coordinate = new Coordinate(1, 0);
		board.defineCell(coordinate, "");

		assertThat(board.isInitialized()).isFalse();
		assertThat(board.allFilledCells()).containsExactly(board.cellAt(coordinate));
		assertThat(board.cellForValue("")).isPresent();
		assertThat(board.cellForValue("").get()).isEqualTo(board.cellAt(coordinate));
		assertThat(board.cellForValue("missing").isPresent()).isFalse();
		assertThatThrownBy(() -> board.defineCell(coordinate, "42"))
				.isInstanceOf(IllegalStateException.class)
				.hasMessageContaining("already defined");
	}

	@Test
	void whenAllFieldsAreSetTheBoarIsInitialized() {
		String anyValue = "42";
		board = new BingoBoard(1, 1);
		board.defineCell(new Coordinate(0, 0), anyValue);
		assertThat(board.isInitialized()).isTrue();
	}

	@Test
	void whenAllFieldsOnRectangularBoardAreSetItIsInitialized() {
		String one = "one, two, three";
		String two = "Bingo cells can contain any text";
		board = new BingoBoard(1, 2);
		board.defineCell(new Coordinate(0, 0), one);
		board.defineCell(new Coordinate(0, 1), two);
		assertThat(board.isInitialized()).isTrue();
	}

	@Test
	void aDefinedCellCantBeRedefinedEvenIfItsTheSameValue() {
		String anyValue = "42";
		Coordinate coordinate = new Coordinate(0, 0);
		board = new BingoBoard(1, 1);
		board.defineCell(coordinate, anyValue);
		assertThatThrownBy(() -> board.defineCell(coordinate, anyValue))
				.isInstanceOf(IllegalStateException.class)
				.hasMessage("Board already initialized");
	}

	@Test
	void definingACellChecksTheCoordinateAndItsContentsBeforeTheValue() {
		board = new BingoBoard(2, 1);
		Coordinate first = new Coordinate(0, 0);
		board.defineCell(first, "42");

		assertThatThrownBy(() -> board.defineCell(new Coordinate(2, 0), "42"))
				.isInstanceOf(IllegalStateException.class)
				.hasMessage("Cell not defined");
		assertThatThrownBy(() -> board.defineCell(first, "42"))
				.isInstanceOf(IllegalStateException.class)
				.hasMessage("Cell already defined");
	}

	@Test
	void duplicateCellsAreNotAllowed() {
		String anyValue = "42";
		board = new BingoBoard(2, 2);
		board.defineCell(new Coordinate(0, 1), anyValue);
		assertThatThrownBy(() -> board.defineCell(new Coordinate(1, 0), anyValue))
				.isInstanceOf(IllegalStateException.class)
				.hasMessage("Value already present at Cell: " + board.cellForValue(anyValue));
		assertThat(board.cellAt(new Coordinate(1, 0)).hasContent()).isFalse();
	}

	@Test
	void aNonInitializedBoardCannotBeMarked() {
		board = new BingoBoard(1, 1);
		assertThatThrownBy(() -> board.markCell(new Coordinate(0, 0)))
				.isInstanceOf(IllegalStateException.class)
				.hasMessage("Board not initialized");
	}

	@Test
	void boardStateIsCheckedBeforeLookingUpTheCoordinate() {
		board = new BingoBoard(1, 1);
		Coordinate outside = new Coordinate(1, 0);
		assertThatThrownBy(() -> board.markCell(outside))
				.isInstanceOf(IllegalStateException.class)
				.hasMessage("Board not initialized");

		board.defineCell(new Coordinate(0, 0), "42");
		assertThatThrownBy(() -> board.defineCell(outside, "7"))
				.isInstanceOf(IllegalStateException.class)
				.hasMessage("Board already initialized");
		assertThatThrownBy(() -> board.markCell(outside))
				.isInstanceOf(IllegalStateException.class)
				.hasMessage("Cell not defined");
	}

	@Test
	void aDefinedCellCanOnlyBeMarkedOnceTheBoardIsFull() {
		Coordinate first = new Coordinate(0, 0);
		board = new BingoBoard(1, 2);
		board.defineCell(first, "7");

		assertThatThrownBy(() -> board.markCell(first))
				.isInstanceOf(IllegalStateException.class)
				.hasMessageContaining("not initialized");
		assertThat(board.isMarked(first)).isFalse();

		board.defineCell(new Coordinate(0, 1), "42");
		board.markCell(first);
		assertThat(board.isMarked(first)).isTrue();
		assertThat(board.isInitialized()).isTrue();
	}

	@Test
	void markingACellOnlyMarksTheRequestedCoordinate() {
		Coordinate left = new Coordinate(0, 0);
		Coordinate right = new Coordinate(1, 0);
		board = new BingoBoard(2, 1);
		board.defineCell(left, "7");
		board.defineCell(right, "42");

		board.markCell(right);

		assertThat(board.isMarked(right)).isTrue();
		assertThat(board.isMarked(left)).isFalse();
	}

}
