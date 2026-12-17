package s00;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import java.util.Arrays;
import java.util.Locale;
import oa.fd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends MetricAffectingSpan implements LeadingMarginSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q00.e f38529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f38530c = h.f38536a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f38531d = h.f38538c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f38532e;

    public f(q00.e eVar, int i11) {
        this.f38529b = eVar;
        this.f38532e = i11;
    }

    public final void a(TextPaint textPaint) {
        this.f38529b.getClass();
        textPaint.setFakeBoldText(true);
        int i11 = this.f38532e;
        float[] fArr = q00.e.f36045g;
        if (6 >= i11) {
            textPaint.setTextSize(textPaint.getTextSize() * fArr[i11 - 1]);
            return;
        }
        Locale locale = Locale.US;
        throw new IllegalStateException("Supplied heading level: " + i11 + " is invalid, where configured heading sizes are: `" + Arrays.toString(fArr) + "`");
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i11, int i12, int i13, int i14, int i15, CharSequence charSequence, int i16, int i17, boolean z5, Layout layout) {
        int width;
        int i18 = this.f38532e;
        if ((i18 == 1 || i18 == 2) && (charSequence instanceof Spanned) && ((Spanned) charSequence).getSpanEnd(this) == i17) {
            Paint paint2 = this.f38531d;
            paint2.set(paint);
            q00.e eVar = this.f38529b;
            eVar.getClass();
            paint2.setColor(fd.a(paint2.getColor(), 75));
            paint2.setStyle(Paint.Style.FILL);
            int i19 = eVar.f36050e;
            if (i19 >= 0) {
                paint2.setStrokeWidth(i19);
            }
            float strokeWidth = paint2.getStrokeWidth();
            if (strokeWidth > 0.0f) {
                int i21 = (int) ((i15 - strokeWidth) + 0.5f);
                if (i12 > 0) {
                    width = canvas.getWidth();
                } else {
                    width = i11;
                    i11 -= canvas.getWidth();
                }
                Rect rect = this.f38530c;
                rect.set(i11, i21, width, i15);
                canvas.drawRect(rect, paint2);
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z5) {
        return 0;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        a(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        a(textPaint);
    }
}
