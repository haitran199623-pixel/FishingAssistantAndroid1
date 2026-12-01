
package com.fishingassistant;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.provider.Settings;
import android.net.Uri;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.View;
import android.graphics.Color;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 40, 32, 32);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("FISHING ASSISTANT");
        title.setTextSize(24);
        title.setTextColor(Color.BLACK);
        layout.addView(title);

        TextView status = new TextView(this);
        status.setText("Trợ lý câu cá - Sẵn sàng");
        status.setTextSize(16);
        layout.addView(status);

        Button permission = new Button(this);
        permission.setText("CẤP QUYỀN CỬA SỔ NỔI");
        layout.addView(permission);

        permission.setOnClickListener(v -> {
            Intent intent = new Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + getPackageName())
            );
            startActivity(intent);
        });

        Button start = new Button(this);
        start.setText("BẬT TRỢ LÝ");
        layout.addView(start);

        start.setOnClickListener(v -> {
            if (Settings.canDrawOverlays(this)) {
                startService(new Intent(this, FloatingService.class));
                status.setText("Trợ lý đang hoạt động");
            } else {
                status.setText("Vui lòng cấp quyền cửa sổ nổi");
            }
        });

        Button stop = new Button(this);
        stop.setText("TẮT TRỢ LÝ");
        layout.addView(stop);

        stop.setOnClickListener(v -> {
            stopService(new Intent(this, FloatingService.class));
            status.setText("Trợ lý đã tắt");
        });

        setContentView(layout);
    }
}
