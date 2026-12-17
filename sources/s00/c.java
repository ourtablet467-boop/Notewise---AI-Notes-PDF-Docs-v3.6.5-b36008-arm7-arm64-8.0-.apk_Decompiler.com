package s00;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import oa.fd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends MetricAffectingSpan implements LeadingMarginSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q00.e f38524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f38525c = h.f38536a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f38526d = h.f38538c;

    public c(q00.e eVar) {
        this.f38524b = eVar;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i11, int i12, int i13, int i14, int i15, CharSequence charSequence, int i16, int i17, boolean z5, Layout layout) {
        int width;
        Paint.Style style = Paint.Style.FILL;
        Paint paint2 = this.f38526d;
        paint2.setStyle(style);
        this.f38524b.getClass();
        paint2.setColor(fd.a(paint.getColor(), 25));
        if (i12 > 0) {
            width = canvas.getWidth();
        } else {
            i11 -= canvas.getWidth();
            width = i11;
        }
        Rect rect = this.f38525c;
        rect.set(i11, i13, width, i15);
        canvas.drawRect(rect, paint2);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z5) {
        return this.f38524b.f36049d;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        this.f38524b.getClass();
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setTextSize(textPaint.getTextSize() * 0.87f);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        this.f38524b.getClass();
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setTextSize(textPaint.getTextSize() * 0.87f);
    }
}
