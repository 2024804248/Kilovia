package com.example.kilovia;

import android.app.Activity;
import android.content.Intent;
import android.view.View;

public class Nav {

    public static void setup(Activity activity, String active) {

        int[] ids = {
                R.id.navCalculate,
                R.id.navBills,
                R.id.navAbout
        };

        String[] keys = {
                "calculator",
                "bills",
                "about"
        };

        for (int i = 0; i < ids.length; i++) {

            View navItem = activity.findViewById(ids[i]);

            if (navItem == null) {
                continue;
            }

            navItem.setAlpha(
                    keys[i].equals(active) ? 1.0f : 0.65f
            );

            final String key = keys[i];

            navItem.setOnClickListener(v -> {

                if (key.equals(active)) {
                    return;
                }

                Intent intent;

                if (key.equals("calculator")) {
                    intent = new Intent(
                            activity,
                            MainActivity.class
                    );
                } else if (key.equals("bills")) {
                    intent = new Intent(
                            activity,
                            BillsActivity.class
                    );
                } else {
                    intent = new Intent(
                            activity,
                            AboutActivity.class
                    );
                }

                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                activity.startActivity(intent);
            });
        }
    }
}