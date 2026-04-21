package com.talabaty.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class OnboardingActivity extends AppCompatActivity {

    private final int[] titles = {R.string.onboarding_title_1, R.string.onboarding_title_2, R.string.onboarding_title_3};
    private final int[] descs  = {R.string.onboarding_desc_1,  R.string.onboarding_desc_2,  R.string.onboarding_desc_3};
    private final String[] emojis = {"🍔", "🎉", "🛵"};
    private int step = 0;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        TextView title = findViewById(R.id.title);
        TextView desc = findViewById(R.id.desc);
        TextView emoji = findViewById(R.id.heroEmoji);
        TextView next = findViewById(R.id.nextBtn);
        TextView skip = findViewById(R.id.skipBtn);
        View dot1 = findViewById(R.id.dot1);
        View dot2 = findViewById(R.id.dot2);
        View dot3 = findViewById(R.id.dot3);

        skip.setOnClickListener(v -> goHome());
        next.setOnClickListener(v -> {
            step++;
            if (step >= titles.length) { goHome(); return; }
            title.setText(titles[step]);
            desc.setText(descs[step]);
            emoji.setText(emojis[step]);
            dot1.setBackgroundResource(step == 0 ? R.drawable.bg_pill_purple : R.drawable.bg_pill_outline);
            dot2.setBackgroundResource(step == 1 ? R.drawable.bg_pill_purple : R.drawable.bg_pill_outline);
            dot3.setBackgroundResource(step == 2 ? R.drawable.bg_pill_purple : R.drawable.bg_pill_outline);
            int activeWidth = (int) (28 * getResources().getDisplayMetrics().density);
            int dotWidth = (int) (8 * getResources().getDisplayMetrics().density);
            dot1.getLayoutParams().width = step == 0 ? activeWidth : dotWidth;
            dot2.getLayoutParams().width = step == 1 ? activeWidth : dotWidth;
            dot3.getLayoutParams().width = step == 2 ? activeWidth : dotWidth;
            dot1.requestLayout(); dot2.requestLayout(); dot3.requestLayout();
            if (step == titles.length - 1) next.setText(R.string.get_started);
        });
    }

    private void goHome() {
        startActivity(new Intent(this, HomeActivity.class));
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        finish();
    }
}
