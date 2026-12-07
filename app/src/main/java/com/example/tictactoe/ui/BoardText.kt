package com.example.tictactoe.ui

import com.example.tictactoe.game.GameState

// Turns the board into 9 letters, for example "X-O--X---", so rememberSaveable can save it.
fun boardToText(game: GameState): String = TODO()

// Turns the 9 letters back into a game. Turn and result are worked out from the board.
fun textToGame(text: String): GameState = TODO()
