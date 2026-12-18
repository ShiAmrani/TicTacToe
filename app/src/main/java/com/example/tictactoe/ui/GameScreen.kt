package com.example.tictactoe.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.unit.dp
import com.example.tictactoe.R
import com.example.tictactoe.game.GameResult
import com.example.tictactoe.game.GameState
import com.example.tictactoe.game.Player
import com.example.tictactoe.ui.preview.ThemePreviews
import com.example.tictactoe.ui.theme.TicTacToeTheme

// The game screen with state. It keeps the board and passes it to GameContent.
@Composable
fun GameScreen(modifier: Modifier = Modifier) {
    // The board is saved as text ("X-O--X---"). rememberSaveable keeps a String
    // across rotation, so the game survives. Turn and result come from the board.
    var boardText by rememberSaveable { mutableStateOf(boardToText(GameState())) }
    val game = textToGame(boardText)

    GameContent(
        game = game,
        // The UI does not check rules. play() ignores a taken cell or a finished game.
        // Reads boardText again, not game: after two very fast taps, game can be one move old.
        onCellClick = { index -> boardText = boardToText(textToGame(boardText).play(index)) },
        onPlayAgain = { boardText = boardToText(game.reset()) },
        modifier = modifier,
    )
}

// The game screen without state: it only draws the game it gets and reports clicks.
// Previews call this directly with a fixed game.
@Composable
fun GameContent(
    game: GameState,
    onCellClick: (Int) -> Unit,
    onPlayAgain: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // BoxWithConstraints tells us how much space there is (maxWidth, maxHeight).
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        if (maxWidth > maxHeight * 1.5f) {
            // A phone in landscape is too short to put everything in one column, so the
            // status goes next to the board. Both stay visible without scrolling.
            Row(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Board(board = game.board, onCellClick = onCellClick)
                // weight(1f) takes the width that is left, so the board does not move
                // when the text changes or the button appears.
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(24.dp),
                ) {
                    StatusText(currentPlayer = game.currentPlayer, result = game.result)
                    if (game.result != GameResult.Playing) {
                        PlayAgainButton(onClick = onPlayAgain)
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    // Scrolls only when the screen is too short (big font, split screen),
                    // so the Play again button is never cut off.
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterVertically),
            ) {
                StatusText(currentPlayer = game.currentPlayer, result = game.result)
                Board(board = game.board, onCellClick = onCellClick)
                // The button only appears when the game is over.
                if (game.result != GameResult.Playing) {
                    PlayAgainButton(onClick = onPlayAgain)
                }
            }
        }
    }
}

// Whose turn it is, or the result when the game is over.
// Above the board in portrait, next to it in landscape.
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
    // No fixed cell size: aspectRatio makes the biggest square that fits the width and
    // the height, at most 360dp. Each row and cell gets an equal share (weight 1).
    Column(
        modifier = Modifier
            .widthIn(max = 360.dp)
            .aspectRatio(1f),
    ) {
        for (row in 0 until 3) {
            Row(modifier = Modifier.weight(1f)) {
                for (column in 0 until 3) {
                    val index = row * 3 + column
                    Cell(
                        mark = board[index],
                        row = row,
                        column = column,
                        onClick = { onCellClick(index) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

// One square of the board. Shows X, O or nothing. Tapping it calls onClick.
@Composable
fun Cell(mark: Player?, row: Int, column: Int, onClick: () -> Unit, modifier: Modifier = Modifier) {
    // What a screen reader says, for example "Row 1, column 2, empty".
    val description = stringResource(
        R.string.cell_description,
        row + 1,
        column + 1,
        mark?.name ?: stringResource(R.string.cell_empty),
    )
    Box(
        modifier = modifier
            .fillMaxHeight()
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
// Each @ThemePreviews shows light, dark, Hebrew RTL, font 200%, small phone, landscape and tablet.

// Surface paints the theme background, so dark mode looks dark in the preview.
@Composable
private fun PreviewGame(boardText: String) {
    TicTacToeTheme {
        Surface {
            GameContent(game = textToGame(boardText), onCellClick = {}, onPlayAgain = {})
        }
    }
}

@ThemePreviews
@Composable
private fun PlayingPreview() {
    PreviewGame("X-O------")
}

// X wins the top row.
@ThemePreviews
@Composable
private fun WonPreview() {
    PreviewGame("XXXOO----")
}

// Full board, no three in a row.
@ThemePreviews
@Composable
private fun DrawPreview() {
    PreviewGame("XOXXOOOXX")
}
