package com.example.tictactoe.ui

import com.example.tictactoe.game.GameState
import com.example.tictactoe.game.Player

// Turns the board into 9 letters, for example "X-O--X---", so rememberSaveable can save it.
// X and O stay as they are; an empty cell (null) becomes "-".
fun boardToText(game: GameState): String =
    game.board.joinToString(separator = "") { cell -> cell?.name ?: "-" }

// Turns the 9 letters back into a game. Turn and result are worked out from the board.
// Any other letter is a bug in the caller, so it throws instead of hiding the mistake.
fun textToGame(text: String): GameState =
    GameState(
        board = text.map { letter ->
            when (letter) {
                'X' -> Player.X
                'O' -> Player.O
                '-' -> null
                else -> throw IllegalArgumentException("Unknown cell: $letter")
            }
        },
    )
