package com.example.tictactoe.ui

import android.content.res.Configuration
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tictactoe.R
import com.example.tictactoe.game.GameResult
import com.example.tictactoe.game.GameState
import com.example.tictactoe.game.Player
import com.example.tictactoe.ui.theme.TicTacToeTheme

// The whole game screen: whose turn it is, the board, and Play again at the end.
@Composable
fun GameScreen(modifier: Modifier = Modifier) {
    // The board is saved as text ("X-O--X---"). rememberSaveable keeps a String
    // across rotation, so the game survives. Turn and result come from the board.
    var boardText by rememberSaveable { mutableStateOf(boardToText(GameState())) }
    val game = textToGame(boardText)

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterVertically),
    ) {
        StatusText(currentPlayer = game.currentPlayer, result = game.result)
        // The UI does not check rules. play() ignores a taken cell or a finished game.
        Board(board = game.board, onCellClick = { index -> boardText = boardToText(game.play(index)) })
        // The button only appears when the game is over.
        if (game.result != GameResult.Playing) {
            PlayAgainButton(onClick = { boardText = boardToText(game.reset()) })
        }
    }
}

// The line at the top: whose turn it is, or the result when the game is over.
@Composable
fun StatusText(currentPlayer: Player, result: GameResult) {
    // when has no else: GameResult is sealed, so the compiler checks we covered all 3 cases.
    val text = when (result) {
        GameResult.Playing -> stringResource(R.string.turn, currentPlayer.name)
        is GameResult.Won -> stringResource(R.string.wins, result.winner.name)
        GameResult.Draw -> stringResource(R.string.draw)
    }
    Text(text = text, style = MaterialTheme.typography.headlineMedium)
}

// "Play again" button. onClick is passed in, so the screen decides what it does.
@Composable
fun PlayAgainButton(onClick: () -> Unit) {
    Button(onClick = onClick) {
        Text(text = stringResource(R.string.play_again))
    }
}

// The 3x3 grid. Cell number = row * 3 + column, the same order as GameState.board.
@Composable
fun Board(board: List<Player?>, onCellClick: (Int) -> Unit) {
    Column {
        for (row in 0 until 3) {
            Row {
                for (column in 0 until 3) {
                    val index = row * 3 + column
                    Cell(
                        mark = board[index],
                        row = row,
                        column = column,
                        onClick = { onCellClick(index) },
                    )
                }
            }
        }
    }
}

// One square of the board. Shows X, O or nothing. Tapping it calls onClick.
@Composable
fun Cell(mark: Player?, row: Int, column: Int, onClick: () -> Unit) {
    // What a screen reader says, for example "Row 1, column 2, empty".
    val description = stringResource(
        R.string.cell_description,
        row + 1,
        column + 1,
        mark?.name ?: stringResource(R.string.cell_empty),
    )
    Box(
        modifier = Modifier
            .size(96.dp)
            // Border color comes from the theme, so it works in light and dark mode.
            .border(1.dp, MaterialTheme.colorScheme.outline)
            .clickable(onClick = onClick)
            .semantics { contentDescription = description },
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = mark?.name ?: "",
            style = MaterialTheme.typography.displayMedium,
        )
    }
}

// ---------- Previews (only for Android Studio, not part of the running app) ----------

// Draws a game without any state, so a preview can show a fixed board.
@Composable
private fun PreviewGame(game: GameState) {
    // Surface paints the theme background, so dark mode looks dark in the preview.
    Surface {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            StatusText(currentPlayer = game.currentPlayer, result = game.result)
            Board(board = game.board, onCellClick = {})
            if (game.result != GameResult.Playing) {
                PlayAgainButton(onClick = {})
            }
        }
    }
}

// A finished game for the previews: X wins the top row.
private val finishedGame = textToGame("XXXOO----")

@Preview(name = "Empty, light")
@Composable
private fun EmptyLightPreview() {
    TicTacToeTheme(darkTheme = false) { PreviewGame(GameState()) }
}

@Preview(name = "Empty, dark", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun EmptyDarkPreview() {
    TicTacToeTheme(darkTheme = true) { PreviewGame(GameState()) }
}

@Preview(name = "Finished, light")
@Composable
private fun FinishedLightPreview() {
    TicTacToeTheme(darkTheme = false) { PreviewGame(finishedGame) }
}

@Preview(name = "Finished, dark", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun FinishedDarkPreview() {
    TicTacToeTheme(darkTheme = true) { PreviewGame(finishedGame) }
}
