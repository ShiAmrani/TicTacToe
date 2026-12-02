package com.example.tictactoe.game

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class GameStateTest {

    /** Plays the given cells in order, starting from a new game. */
    private fun playAll(vararg cells: Int): GameState =
        cells.fold(GameState()) { game, cell -> game.play(cell) }

    @Test
    fun newGame_isEmpty_andXMovesFirst() {
        val game = GameState()
        assertEquals(List(9) { null }, game.board)
        assertEquals(Player.X, game.currentPlayer)
        assertEquals(GameResult.Playing, game.result)
    }

    @Test
    fun play_putsCurrentPlayerMark_andSwitchesTurn() {
        val game = GameState().play(4)
        assertEquals(Player.X, game.board[4])
        assertEquals(Player.O, game.currentPlayer)

        val next = game.play(0)
        assertEquals(Player.O, next.board[0])
        assertEquals(Player.X, next.currentPlayer)
    }

    @Test
    fun play_onTakenCell_doesNothing() {
        val game = GameState().play(4)
        assertEquals(game, game.play(4))
    }

    @Test
    fun win_inARow() {
        // X: 0, 1, 2 (top row). O: 3, 4.
        assertEquals(GameResult.Won(Player.X), playAll(0, 3, 1, 4, 2).result)
    }

    @Test
    fun win_inAColumn() {
        // O wins the middle column: O: 1, 4, 7. X: 0, 2, 6.
        assertEquals(GameResult.Won(Player.O), playAll(0, 1, 2, 4, 6, 7).result)
    }

    @Test
    fun win_onBothDiagonals() {
        // X: 0, 4, 8. O: 1, 2.
        assertEquals(GameResult.Won(Player.X), playAll(0, 1, 4, 2, 8).result)
        // X: 2, 4, 6. O: 0, 1.
        assertEquals(GameResult.Won(Player.X), playAll(2, 0, 4, 1, 6).result)
    }

    @Test
    fun fullBoardWithNoLine_isDraw() {
        // X O X
        // X O O
        // O X X
        assertEquals(GameResult.Draw, playAll(0, 1, 2, 4, 3, 5, 7, 6, 8).result)
    }

    @Test
    fun play_afterGameEnded_doesNothing() {
        val won = playAll(0, 3, 1, 4, 2)
        assertEquals(won, won.play(8))
    }

    @Test
    fun reset_startsANewGame() {
        val fresh = playAll(0, 3, 1, 4, 2).reset()
        assertEquals(GameState(), fresh)
        assertNull(fresh.board[0])
        assertEquals(Player.X, fresh.currentPlayer)
    }
}
