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
    /** Whose turn it is. */
    val currentPlayer: Player
        get() = TODO()

    /** Playing, Won or Draw. */
    val result: GameResult
        get() = TODO()

    /** Returns the game after the current player plays [index]. */
    fun play(index: Int): GameState = TODO()

    /** A new, empty game. X moves first. */
    fun reset(): GameState = TODO()
}
