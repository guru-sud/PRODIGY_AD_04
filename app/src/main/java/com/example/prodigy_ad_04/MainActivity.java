package com.example.prodigy_ad_04;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button[][] buttons = new Button[3][3];
    private TextView tvStatus;
    private Button btnReset;
    private WinLineView winLineView;

    private String[][] board = new String[3][3];
    private boolean isPlayerXTurn = true;
    private boolean gameOver = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvStatus = findViewById(R.id.tvStatus);
        btnReset = findViewById(R.id.btnReset);
        winLineView = findViewById(R.id.winLineView);

        int[][] ids = {
                {R.id.btn00, R.id.btn01, R.id.btn02},
                {R.id.btn10, R.id.btn11, R.id.btn12},
                {R.id.btn20, R.id.btn21, R.id.btn22}
        };

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col] = findViewById(ids[row][col]);
                board[row][col] = "";
                final int r = row, c = col;
                buttons[row][col].setOnClickListener(v -> onCellClick(r, c));
            }
        }

        btnReset.setOnClickListener(v -> resetGame());
    }

    private void onCellClick(int row, int col) {
        if (gameOver || !board[row][col].isEmpty()) {
            return;
        }

        String symbol = isPlayerXTurn ? "X" : "O";
        board[row][col] = symbol;
        buttons[row][col].setText(symbol);

        if (checkWinner(symbol)) {
            tvStatus.setText("Player " + symbol + " Wins! 🎉");
            highlightWinner(symbol);
            gameOver = true;
            return;
        }

        if (isBoardFull()) {
            tvStatus.setText("It's a Draw! 🤝");
            gameOver = true;
            return;
        }

        isPlayerXTurn = !isPlayerXTurn;
        tvStatus.setText("Player " + (isPlayerXTurn ? "X" : "O") + "'s Turn");
    }

    private boolean checkWinner(String symbol) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0].equals(symbol) && board[i][1].equals(symbol) && board[i][2].equals(symbol)) {
                return true;
            }
        }
        for (int i = 0; i < 3; i++) {
            if (board[0][i].equals(symbol) && board[1][i].equals(symbol) && board[2][i].equals(symbol)) {
                return true;
            }
        }
        if (board[0][0].equals(symbol) && board[1][1].equals(symbol) && board[2][2].equals(symbol)) {
            return true;
        }
        if (board[0][2].equals(symbol) && board[1][1].equals(symbol) && board[2][0].equals(symbol)) {
            return true;
        }
        return false;
    }

    private void highlightWinner(String symbol) {
        float cellSize = dpToPx(100);
        float half = cellSize / 2;

        for (int i = 0; i < 3; i++) {
            if (board[i][0].equals(symbol) && board[i][1].equals(symbol) && board[i][2].equals(symbol)) {
                float y = i * cellSize + half;
                winLineView.drawLine(0, y, cellSize * 3, y);
                return;
            }
        }
        for (int i = 0; i < 3; i++) {
            if (board[0][i].equals(symbol) && board[1][i].equals(symbol) && board[2][i].equals(symbol)) {
                float x = i * cellSize + half;
                winLineView.drawLine(x, 0, x, cellSize * 3);
                return;
            }
        }
        if (board[0][0].equals(symbol) && board[1][1].equals(symbol) && board[2][2].equals(symbol)) {
            winLineView.drawLine(0, 0, cellSize * 3, cellSize * 3);
            return;
        }
        if (board[0][2].equals(symbol) && board[1][1].equals(symbol) && board[2][0].equals(symbol)) {
            winLineView.drawLine(cellSize * 3, 0, 0, cellSize * 3);
        }
    }

    private float dpToPx(float dp) {
        return dp * getResources().getDisplayMetrics().density;
    }

    private boolean isBoardFull() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (board[row][col].isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    private void resetGame() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = "";
                buttons[row][col].setText("");
            }
        }
        isPlayerXTurn = true;
        gameOver = false;
        tvStatus.setText("Player X's Turn");
        winLineView.clearLine();
    }
}