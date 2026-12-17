package com.example.tictactoe.game

/** The two players. X always moves first. */
enum class Player { X, O }

/** Where the game stands: still playing, someone won, or a draw. */
sealed interface GameResult {
    data object Playing : GameResult
    data class Won(val winner: Player) : GameResult
    data object Draw : GameResult
}

/**
 * The whole game in one value.
 * [board] has 9 cells, row by row (index 0 is top-left, 8 is bottom-right).
 * A cell is null when it is empty.
 */
data class GameState(
    val board: List<Player?> = List(9) { null },
) {
    // A board with the wrong size is a bug in the caller, so fail here with a clear message
    // instead of crashing later inside result.
    init {
        require(board.size == 9) { "Board must have 9 cells, had ${board.size}" }
    }

    /** Whose turn it is: X when both players have the same number of marks. */
    val currentPlayer: Player
        get() {
            val xCount = board.count { it == Player.X }
            val oCount = board.count { it == Player.O }
            return if (xCount == oCount) Player.X else Player.O
        }

    /** Playing, Won or Draw. */
    val result: GameResult
        get() {
            for (line in WIN_LINES) {
                val first = board[line[0]]
                if (first != null && board[line[1]] == first && board[line[2]] == first) {
                    return GameResult.Won(first)
                }
            }
            return if (board.all { it != null }) GameResult.Draw else GameResult.Playing
        }

    /**
     * Returns the game after the current player plays [index].
     * A taken cell, or a game that already ended, returns the same game unchanged.
     */
    fun play(index: Int): GameState {
        require(index in 0..8) { "Cell index must be 0..8, was $index" }
        if (board[index] != null || result != GameResult.Playing) return this
        val newBoard = board.toMutableList()
        newBoard[index] = currentPlayer
        return copy(board = newBoard)
    }

    /** A new, empty game. X moves first. */
    fun reset(): GameState = GameState()

    private companion object {
        /** The 8 ways to win: 3 rows, 3 columns, 2 diagonals. */
        val WIN_LINES = listOf(
            listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8), // rows
            listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8), // columns
            listOf(0, 4, 8), listOf(2, 4, 6),                  // diagonals
        )
    }
}
