package com.example.tictactoe.ui

import com.example.tictactoe.game.GameResult
import com.example.tictactoe.game.GameState
import com.example.tictactoe.game.Player
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class BoardTextTest {

    /** Plays the given cells in order, starting from a new game. */
    private fun playAll(vararg cells: Int): GameState =
        cells.fold(GameState()) { game, cell -> game.play(cell) }

    @Test
    fun emptyBoard_isNineDashes_andComesBack() {
        assertEquals("---------", boardToText(GameState()))
        assertEquals(GameState(), textToGame("---------"))
    }

    @Test
    fun midGame_roundTrip_keepsBoardAndTurn() {
        // X at 0, O at 4, X at 8. O's turn.
        val game = playAll(0, 4, 8)
        assertEquals("X---O---X", boardToText(game))

        val back = textToGame(boardToText(game))
        assertEquals(game, back)
        assertEquals(Player.O, back.currentPlayer)
    }

    @Test
    fun finishedGame_roundTrip_keepsResult() {
        // X wins the top row.
        val game = playAll(0, 3, 1, 4, 2)
        val back = textToGame(boardToText(game))
        assertEquals(game, back)
        assertEquals(GameResult.Won(Player.X), back.result)
    }

    @Test
    fun badText_throws() {
        // A small x is not a mark, and a board must have 9 cells.
        assertThrows(IllegalArgumentException::class.java) { textToGame("x---O----") }
        assertThrows(IllegalArgumentException::class.java) { textToGame("X-O") }
    }
}
