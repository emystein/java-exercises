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
