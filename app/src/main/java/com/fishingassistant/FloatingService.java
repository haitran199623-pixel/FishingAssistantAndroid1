
package com.fishingassistant;

import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.os.Build;
import android.os.IBinder;
import android.view.Gravity;
import android.view.WindowManager;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Typeface;

public class FloatingService extends Service {

    private WindowManager windowManager;
    private View floatingView;
    private TextView status;

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        showFloatingWindow();
    }

    private void showFloatingWindow() {

        windowManager = (WindowManager)
            getSystemService(WINDOW_SERVICE);

        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(20, 16, 20, 16);
        panel.setBackgroundColor(Color.rgb(25, 45, 65));

        TextView title = new TextView(this);
        title.setText("FISHING ASSISTANT");
        title.setTextColor(Color.WHITE);
        title.setTextSize(16);
        title.setTypeface(null, Typeface.BOLD);
        panel.addView(title);

        status = new TextView(this);
        status.setText("Trạng thái: Sẵn sàng");
        status.setTextColor(Color.WHITE);
        status.setPadding(0, 15, 0, 15);
        panel.addView(status);

        Button test = new Button(this);
        test.setText("THỬ GIẬT CẦN");
        panel.addView(test);

        test.setOnClickListener(v -> {
            boolean result =
                FishingAccessibilityService.tap(500, 900);

            status.setText(result
                ? "Đã gửi thao tác chạm"
                : "Hãy bật quyền Trợ năng trước");
        });

        Button stop = new Button(this);
        stop.setText("TẮT TRỢ LÝ");
        panel.addView(stop);

        stop.setOnClickListener(v -> {
            status.setText("Trợ lý đã tạm dừng");
        });

        Button close = new Button(this);
        close.setText("ĐÓNG CỬA SỔ");
        panel.addView(close);

        close.setOnClickListener(v -> stopSelf());

        floatingView = panel;

        int type = Build.VERSION.SDK_INT >= 26
            ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            : WindowManager.LayoutParams.TYPE_PHONE;

        WindowManager.LayoutParams params =
            new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                type,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT
            );

        params.gravity = Gravity.TOP | Gravity.START;
        params.x = 20;
        params.y = 180;

        windowManager.addView(floatingView, params);
    }

    @Override
    public void onDestroy() {
        if (windowManager != null && floatingView != null) {
            windowManager.removeView(floatingView);
            floatingView = null;
        }
        super.onDestroy();
    }
}
