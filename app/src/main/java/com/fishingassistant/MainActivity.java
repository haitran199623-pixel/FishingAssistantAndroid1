
package com.fishingassistant;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.provider.Settings;
import android.net.Uri;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 40, 30, 30);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("FISHING ASSISTANT");
        title.setTextSize(23);
        title.setTextColor(Color.BLACK);
        layout.addView(title);

        TextView info = new TextView(this);
        info.setText("Trợ lý câu cá - phiên bản thử nghiệm");
        info.setTextSize(16);
        info.setPadding(0, 20, 0, 20);
        layout.addView(info);

        Button overlay = new Button(this);
        overlay.setText("CẤP QUYỀN CỬA SỔ NỔI");
        layout.addView(overlay);

        overlay.setOnClickListener(v -> {
            Intent intent = new Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + getPackageName())
            );
            startActivity(intent);
        });

        Button accessibility = new Button(this);
        accessibility.setText("MỞ CÀI ĐẶT TRỢ NĂNG");
        layout.addView(accessibility);

        accessibility.setOnClickListener(v -> {
            startActivity(new Intent(
                Settings.ACTION_ACCESSIBILITY_SETTINGS
            ));
        });

        Button start = new Button(this);
        start.setText("MỞ TRỢ LÝ");
        layout.addView(start);

        start.setOnClickListener(v -> {
            startService(new Intent(
                this, FloatingService.class
            ));
        });

        setContentView(layout);
    }
}
