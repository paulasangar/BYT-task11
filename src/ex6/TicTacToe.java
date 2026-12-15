
package ex6;

public class TicTacToe {

	private static final int BOARD_SIZE = 9;
	private static final int ROW_SIZE = 3;

	public StringBuffer board;

	public TicTacToe(String s) {
		board = new StringBuffer(s);
	}

	public TicTacToe(String s, int position, char player) {
		board = new StringBuffer(s);
		board.setCharAt(position, player);
	}

	public int suggestMove(char player) {

		// First, look for a winning move
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (isEmpty(i)) {
				TicTacToe game = makeMove(i, player);

				if (game.winner() == player) {
					return i;
				}
			}
		}

		// Otherwise, return the first available position
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (isEmpty(i)) {
				return i;
			}
		}

		return -1;
	}

	public TicTacToe makeMove(int i, char player) {
		return new TicTacToe(board.toString(), i, player);
	}

	public char winner() {

		char winner;

		winner = checkHorizontalWinner();
		if (winner != '-') {
			return winner;
		}

		winner = checkVerticalWinner();
		if (winner != '-') {
			return winner;
		}

		winner = checkDiagonalWinner();
		if (winner != '-') {
			return winner;
		}

		return '-';
	}

	private boolean isEmpty(int position) {
		return board.charAt(position) == '-';
	}

	private char checkHorizontalWinner() {
		for (int i = 0; i < BOARD_SIZE; i += ROW_SIZE) {
			if (board.charAt(i) != '-'
					&& board.charAt(i + 1) == board.charAt(i)
					&& board.charAt(i + 2) == board.charAt(i)) {
				return board.charAt(i);
			}
		}

		return '-';
	}

	private char checkVerticalWinner() {
		for (int i = 0; i < ROW_SIZE; i++) {
			if (board.charAt(i) != '-'
					&& board.charAt(i + 3) == board.charAt(i)
					&& board.charAt(i + 6) == board.charAt(i)) {
				return board.charAt(i);
			}
		}

		return '-';
	}

	private char checkDiagonalWinner() {

		// First diagonal
		if (board.charAt(0) != '-'
				&& board.charAt(4) == board.charAt(0)
				&& board.charAt(8) == board.charAt(0)) {
			return board.charAt(0);
		}

		// Second diagonal
		if (board.charAt(2) != '-'
				&& board.charAt(4) == board.charAt(2)
				&& board.charAt(6) == board.charAt(2)) {
			return board.charAt(2);
		}

		return '-';
	}
}
