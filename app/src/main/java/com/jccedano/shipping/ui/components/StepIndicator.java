package com.jccedano.shipping.ui.components;


import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;
import com.jccedano.shipping.R;

public class StepIndicator extends LinearLayout {

    private int steps = 3; // número de pasos
    private View[] dots;

    public StepIndicator(Context context) {
        super(context);
        init();
    }

    public StepIndicator(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        setOrientation(HORIZONTAL);
        dots = new View[steps];
        int size = 24; // px
        int margin = 8;

        for (int i = 0; i < steps; i++) {
            View dot = new View(getContext());
            LayoutParams lp = new LayoutParams(size, size);
            lp.setMargins(margin, 0, margin, 0);
            dot.setLayoutParams(lp);
            dot.setBackgroundResource(R.drawable.circle_step_inactive);
            dots[i] = dot;
            addView(dot);
        }
    }

    public void updateStep(int position) {
        for (int i = 0; i < dots.length; i++) {
            if (i == position) {
                dots[i].setBackgroundResource(R.drawable.circle_step_active);
            } else {
                dots[i].setBackgroundResource(R.drawable.circle_step_inactive);
            }
        }
    }
}
