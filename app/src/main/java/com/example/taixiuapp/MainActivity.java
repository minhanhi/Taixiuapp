package com.example.taixiuapp; // Thay bằng tên package của bạn

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView ivDice1, ivDice2, ivDice3;
    private Button btnTai, btnXiu;
    private TextView tvResult, tvScore;

    private int playerScore = 100;
    private final Random random = new Random();
    private final Handler handler = new Handler();

    // Mảng chứa ID của các ảnh xúc xắc
    private final int[] diceImages = {
            R.drawable.dice_1,
            R.drawable.dice_2,
            R.drawable.dice_3,
            R.drawable.dice_4,
            R.drawable.dice_5,
            R.drawable.dice_6
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ các view từ file XML
        ivDice1 = findViewById(R.id.ivDice1);
        ivDice2 = findViewById(R.id.ivDice2);
        ivDice3 = findViewById(R.id.ivDice3);
        btnTai = findViewById(R.id.btnTai);
        btnXiu = findViewById(R.id.btnXiu);
        tvResult = findViewById(R.id.tvResult);
        tvScore = findViewById(R.id.tvScore);

        updateScoreText();

        btnTai.setOnClickListener(v -> handleBet("Tài"));
        btnXiu.setOnClickListener(v -> handleBet("Xỉu"));
    }

    private void handleBet(String betType) {
        if (playerScore < 10) {
            Toast.makeText(this, "Không đủ điểm để cược!", Toast.LENGTH_SHORT).show();
            return;
        }

        playerScore -= 10; // Trừ 10 điểm mỗi lần cược
        updateScoreText();
        disableButtons();

        // Tạo hiệu ứng lắc xúc xắc
        Runnable rollDiceRunnable = new Runnable() {
            private int count = 0;
            @Override
            public void run() {
                count++;
                ivDice1.setImageResource(diceImages[random.nextInt(6)]);
                ivDice2.setImageResource(diceImages[random.nextInt(6)]);
                ivDice3.setImageResourm.ce(diceImages[random.nextInt(6)]);
                if (count < 15) { // Lắc trong 1.5 giây
                    handler.postDelayed(this, 100);
                } else {
                    rollAndShowResult(betType);
                }
            }
        };

        handler.post(rollDiceRunnable);
    }

    private void rollAndShowResult(String betType) {
        int dice1 = random.nextInt(6) + 1;
        int dice2 = random.nextInt(6) + 1;
        int dice3 = random.nextInt(6) + 1;

        ivDice1.setImageResource(diceImages[dice1 - 1]);
        ivDice2.setImageResource(diceImages[dice2 - 1]);
        ivDice3.setImageResource(diceImages[dice3 - 1]);

        int total = dice1 + dice2 + dice3;
        String result;

        // Kiểm tra trường hợp bão (3 mặt giống nhau)
        if (dice1 == dice2 && dice2 == dice3) {
            result = "Bão";
        } else if (total >= 4 && total <= 10) {
            result = "Xỉu";
        } else {
            result = "Tài";
        }

        tvResult.setText("Tổng: " + total + " - " + result);

        // Kiểm tra thắng thua
        if (result.equals(betType)) {
            playerScore += 20; // Thắng cược được cộng 20 điểm
            Toast.makeText(this, "Bạn đã thắng!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Bạn đã thua!", Toast.LENGTH_SHORT).show();
        }

        updateScoreText();
        enableButtons();
    }

    private void updateScoreText() {
        tvScore.setText("Điểm: " + playerScore);
    }

    private void disableButtons() {
        btnTai.setEnabled(false);
        btnXiu.setEnabled(false);
    }

    private void enableButtons() {
        btnTai.setEnabled(true);
        btnXiu.setEnabled(true);
    }
}