package com.example.prodigy_ad_04;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class WinLineView extends View {

    private float startX, startY, endX, endY;
    private boolean showLine = false;
    private Paint paint;

    public WinLineView(Context context, AttributeSet attrs) {
        super(context, attrs);
        paint = new Paint();
        paint.setColor(0xFF2ecc71); // green
        paint.setStrokeWidth(12f);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public void drawLine(float startX, float startY, float endX, float endY) {
        this.startX = startX;
        this.startY = startY;
        this.endX = endX;
        this.endY = endY;
        this.showLine = true;
        invalidate();
    }

    public void clearLine() {
        this.showLine = false;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (showLine) {
            canvas.drawLine(startX, startY, endX, endY, paint);
        }
    }
}