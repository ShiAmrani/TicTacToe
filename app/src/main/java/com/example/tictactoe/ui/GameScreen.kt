package com.example.tictactoe.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.tictactoe.R
import com.example.tictactoe.game.Player

// A fake board for now, so we can see the grid. The next commits connect it to GameState.
private val sampleBoard: List<Player?> = listOf(
    Player.X, null, Player.O,
    null, Player.X, null,
    null, null, null,
)

// The whole game screen: whose turn it is, and the board under it.
@Composable
fun GameScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterVertically),
    ) {
        StatusText(currentPlayer = Player.O)
        Board(board = sampleBoard)
    }
}

// The line at the top, for example "Turn: X".
@Composable
fun StatusText(currentPlayer: Player) {
    Text(
        text = stringResource(R.string.turn, currentPlayer.name),
        style = MaterialTheme.typography.headlineMedium,
    )
}

// The 3x3 grid. Cell number = row * 3 + column, the same order as GameState.board.
@Composable
fun Board(board: List<Player?>) {
    Column {
        for (row in 0 until 3) {
            Row {
                for (column in 0 until 3) {
                    Cell(mark = board[row * 3 + column], row = row, column = column)
                }
            }
        }
    }
}

// One square of the board. Shows X, O or nothing.
@Composable
fun Cell(mark: Player?, row: Int, column: Int) {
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
            .semantics { contentDescription = description },
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = mark?.name ?: "",
            style = MaterialTheme.typography.displayMedium,
        )
    }
}
