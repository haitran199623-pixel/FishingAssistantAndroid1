
package com.fishingassistant;

import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.os.Build;
import android.os.IBinder;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class FloatingService extends Service {

    private WindowManager windowManager;
    private View floatingView;
    private WindowManager.LayoutParams params;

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
        windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);

        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(18, 14, 18, 14);
        panel.setBackgroundColor(Color.rgb(25, 45, 65));

        TextView title = new TextView(this);
        title.setText("🎣 FISHING ASSISTANT");
        title.setTextColor(Color.WHITE);
        title.setTextSize(16);
        title.setPadding(4, 4, 4, 14);
        panel.addView(title);

        TextView status = new TextView(this);
        status.setText("Trợ lý đang sẵn sàng");
        status.setTextColor(Color.WHITE);
        status.setTextSize(13);
        status.setPadding(4, 4, 4, 12);
        panel.addView(status);

        Button start = new Button(this);
        start.setText("BẬT TRỢ LÝ");
        panel.addView(start);

        Button stop = new Button(this);
        stop.setText("TẮT TRỢ LÝ");
        panel.addView(stop);

        Button close = new Button(this);
        close.setText("ĐÓNG CỬA SỔ NỔI");
        panel.addView(close);

        start.setOnClickListener(v ->
            status.setText("Trợ lý đã bật - đang chờ cấu hình")
        );

        stop.setOnClickListener(v ->
            status.setText("Trợ lý đã tạm dừng")
        );

        close.setOnClickListener(v -> stopSelf());

        floatingView = panel;

        int windowType;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            windowType = WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY;
        } else {
            windowType = WindowManager.LayoutParams.TYPE_PHONE;
        }

        params = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            windowType,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        );

        params.gravity = Gravity.TOP | Gravity.START;
        params.x = 20;
        params.y = 180;

        panel.setOnTouchListener(new View.OnTouchListener() {
            private int startX, startY;
            private float touchX, touchY;

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        startX = params.x;
                        startY = params.y;
                        touchX = event.getRawX();
                        touchY = event.getRawY();
                        return false;

                    case MotionEvent.ACTION_MOVE:
                        params.x = startX + (int)(event.getRawX() - touchX);
                        params.y = startY + (int)(event.getRawY() - touchY);
                        windowManager.updateViewLayout(floatingView, params);
                        return true;
                }
                return false;
            }
        });

        windowManager.addView(floatingView, params);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (windowManager != null && floatingView != null) {
            windowManager.removeView(floatingView);
            floatingView = null;
        }
    }
}