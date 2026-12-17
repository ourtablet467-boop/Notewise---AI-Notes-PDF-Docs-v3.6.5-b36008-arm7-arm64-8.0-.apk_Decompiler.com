package com.yygg.note.app.note.toolbox.tooldetails.audio;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.yygg.note.app.R;
import ev.o;
import java.util.List;
import na.nc;
import uc.f1;
import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class AudioBreakpointIndicatorView extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f15306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f15307d;

    public AudioBreakpointIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i11 = f1.f41183c;
        this.f15307d = w3.f41348e;
        setup(context);
    }

    private void setup(Context context) {
        this.f15305b = context.getResources().getDimensionPixelSize(R.dimen.audio_seekbar_breakpoint_indicator_radius);
        Paint paint = new Paint();
        this.f15306c = paint;
        paint.setAntiAlias(true);
        this.f15306c.setDither(true);
        this.f15306c.setColor(nc.d(this, R.attr.colorPrimary));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f15307d.size() <= 1) {
            return;
        }
        int width = getWidth() - (this.f15305b * 2);
        int height = getHeight();
        long jLongValue = 0;
        long jLongValue2 = ((Long) this.f15307d.stream().reduce(0L, new o(8))).longValue();
        if (jLongValue2 <= 0) {
            return;
        }
        for (int i11 = 0; i11 < this.f15307d.size() - 1; i11++) {
            jLongValue += ((Long) this.f15307d.get(i11)).longValue();
            canvas.drawCircle(((jLongValue * 1.0f) / jLongValue2) * width, height / 2.0f, this.f15305b, this.f15306c);
        }
    }
}
