package com.example.supergoober;

import android.view.View;

public class BackgroundManager {

    public static void applyBackground(View layout, String bgName) {

        if (layout == null) {
            return;
        }

        if ("bg_cyberpunk.png".equals(bgName)) {
            layout.setBackgroundResource(R.drawable.bg_cyberpunk);

        } else if ("bg_countryside.png".equals(bgName)) {
            layout.setBackgroundResource(R.drawable.bg_countryside);

        } else if ("bg_desert.png".equals(bgName)) {
            layout.setBackgroundResource(R.drawable.bg_desert);

        } else if ("bg_floatingislands.png".equals(bgName)) {
            layout.setBackgroundResource(R.drawable.bg_floatingislands);

        } else {
            layout.setBackgroundResource(R.drawable.bg_default);
        }
    }
}