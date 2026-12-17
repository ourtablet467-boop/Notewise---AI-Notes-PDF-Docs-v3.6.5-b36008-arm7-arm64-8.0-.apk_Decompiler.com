package s00;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements LeadingMarginSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q00.e f38539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f38541d = h.f38538c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38542e;

    public i(q00.e eVar, String str) {
        this.f38539b = eVar;
        this.f38540c = str;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i11, int i12, int i13, int i14, int i15, CharSequence charSequence, int i16, int i17, boolean z5, Layout layout) {
        int i18;
        if (z5 && (charSequence instanceof Spanned) && ((Spanned) charSequence).getSpanStart(this) == i16) {
            Paint paint2 = this.f38541d;
            paint2.set(paint);
            q00.e eVar = this.f38539b;
            eVar.getClass();
            paint2.setColor(paint2.getColor());
            int i19 = eVar.f36048c;
            if (i19 != 0) {
                paint2.setStrokeWidth(i19);
            }
            String str = this.f38540c;
            int iMeasureText = (int) (paint2.measureText(str) + 0.5f);
            int i21 = eVar.f36046a;
            if (iMeasureText > i21) {
                this.f38542e = iMeasureText;
                i21 = iMeasureText;
            } else {
                this.f38542e = 0;
            }
            if (i12 > 0) {
                i18 = ((i21 * i12) + i11) - iMeasureText;
            } else {
                i18 = (i21 - iMeasureText) + (i12 * i21) + i11;
            }
            canvas.drawText(str, i18, i14, paint2);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z5) {
        return Math.max(this.f38542e, this.f38539b.f36046a);
    }
}
