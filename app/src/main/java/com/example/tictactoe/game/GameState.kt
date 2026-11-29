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
    /** Whose turn it is: X when both players have the same number of marks. */
    val currentPlayer: Player
        get() {
            val xCount = board.count { it == Player.X }
            val oCount = board.count { it == Player.O }
            return if (xCount == oCount) Player.X else Player.O
        }

    /** Playing, Won or Draw. Win and draw detection come in the next step. */
    val result: GameResult
        get() = GameResult.Playing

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
    fun reset(): GameState = TODO()
}
