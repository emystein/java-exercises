package ar.com.flow.kata.bingo;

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
	void aNewBoardHasAnEmptyCellAtEachCoordinate() {
		var grid = new UninitializedBingoBoard(2, 3);

		for (int x = 0; x < 2; x++) {
			for (int y = 0; y < 3; y++) {
				Coordinate coordinate = new Coordinate(x, y);
				assertThat(grid.getCellAt(coordinate)).isEqualTo(new EmptyCell(coordinate));
			}
		}
		assertThat(grid.allFilledCells()).isEmpty();
	}

	@Test
	void onlyDefinedCellsCountAsFilledEvenWhenTheValueIsAnEmptyString() {
		var grid = new UninitializedBingoBoard(2, 1);
		Coordinate coordinate = new Coordinate(1, 0);
		grid.defineCell(coordinate, "");

		assertThat(grid.allCellsAreFilled()).isFalse();
		assertThat(grid.allFilledCells()).containsExactly(grid.getCellAt(coordinate));
		assertThat(grid.cellForValue("")).isEqualTo(grid.getCellAt(coordinate));
		assertThat(grid.cellForValue("missing").isPresent()).isFalse();
		assertThatThrownBy(() -> grid.defineCell(coordinate, "42"))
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
		assertThatThrownBy(() -> board.defineCell(coordinate, anyValue)) //
				.isInstanceOf(RuntimeException.class) //
				.hasMessageContaining("already defined");
	}

	@Test
	void duplicateCellsAreNotAllowed() {
		String anyValue = "42";
		board = new BingoBoard(2, 2);
		board.defineCell(new Coordinate(0, 1), anyValue);
		assertThatThrownBy(() -> board.defineCell(new Coordinate(1, 0), anyValue)) //
				.isInstanceOf(RuntimeException.class) //
				.hasMessageContaining("Value already present at Cell:");
	}

	@Test
	void aNonInitializedBoardCannotBeMarked() {
		board = new BingoBoard(1, 1);
		assertThatThrownBy(() -> board.markCell(new Coordinate(0, 0))) //
				.isInstanceOf(RuntimeException.class) //
				.hasMessageContaining("not initialized");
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
