package com.pratice;

import java.util.*;

public class TicTacToe {
	static char[][] board = {
			{' ', ' ', ' '},
			{' ', ' ', ' '},
			{' ', ' ', ' '}
	};
	static char currentPlayer = 'X';

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean gameEnded = false;
		displayBoard();

		while (!gameEnded) {
			System.out.println("Player " + currentPlayer + "'s turn.");

			int row = -1;
			int col = -1;

			while (true) {
				System.out.print("Enter row (0-2): ");
				if (!sc.hasNextInt()) {
					System.out.println("Invalid input! Please enter a number from 0 to 2.");
					sc.next();
					continue;
				}
				row = sc.nextInt();

				System.out.print("Enter column (0-2): ");
				if (!sc.hasNextInt()) {
					System.out.println("Invalid input! Please enter a number from 0 to 2.");
					sc.next();
					continue;
				}
				col = sc.nextInt();

				if (row < 0 || row > 2 || col < 0 || col > 2) {
					System.out.println("Out of range! Enter values between 0 and 2.");
				} else if (board[row][col] != ' ') {
					System.out.println("Cell already occupied! Pick an empty cell.");
				} else {
					break;
				}
			}

			board[row][col] = currentPlayer;
			displayBoard();

			if (checkWin(currentPlayer)) {
				System.out.println("Player " + currentPlayer + " wins!");
				gameEnded = true;
			} else if (isBoardFull()) {
				System.out.println("Game is a draw!");
				gameEnded = true;
			} else {
				currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
			}
		}

		sc.close();
	}

	static void displayBoard() {
		System.out.println("-------------");
		for (int i = 0; i < 3; i++) {
			System.out.print("| ");
			for (int j = 0; j < 3; j++) {
				System.out.print(board[i][j] + " | ");
			}
			System.out.println();
			System.out.println("-------------");
		}
	}

	static boolean checkWin(char player) {
		// Check rows and columns
		for (int i = 0; i < 3; i++) {
			if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
				return true;
			}
			if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
				return true;
			}
		}

		// Check both diagonals
		if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
			return true;
		}
		if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
			return true;
		}

		return false;
	}

	static boolean isBoardFull() {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (board[i][j] == ' ') {
					return false;
				}
			}
		}
		return true;
	}
}