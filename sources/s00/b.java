package s00;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements LeadingMarginSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q00.e f38519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f38520c = h.f38538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f38521d = h.f38537b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f38522e = h.f38536a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f38523f;

    public b(q00.e eVar, int i11) {
        this.f38519b = eVar;
        this.f38523f = i11;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i11, int i12, int i13, int i14, int i15, CharSequence charSequence, int i16, int i17, boolean z5, Layout layout) {
        RectF rectF = this.f38521d;
        Rect rect = this.f38522e;
        if (z5 && (charSequence instanceof Spanned) && ((Spanned) charSequence).getSpanStart(this) == i16) {
            Paint paint2 = this.f38520c;
            paint2.set(paint);
            q00.e eVar = this.f38519b;
            eVar.getClass();
            int i18 = eVar.f36046a;
            paint2.setColor(paint2.getColor());
            int i19 = eVar.f36048c;
            if (i19 != 0) {
                paint2.setStrokeWidth(i19);
            }
            int iSave = canvas.save();
            try {
                int iMin = Math.min(i18, (int) ((paint2.descent() - paint2.ascent()) + 0.5f)) / 2;
                int i21 = (i18 - iMin) / 2;
                if (i12 <= 0) {
                    i11 -= i18;
                }
                int i22 = i11 + i21;
                int i23 = i22 + iMin;
                int iDescent = (i14 + ((int) (((paint2.descent() + paint2.ascent()) / 2.0f) + 0.5f))) - (iMin / 2);
                int i24 = iMin + iDescent;
                int i25 = this.f38523f;
                if (i25 == 0 || i25 == 1) {
                    rectF.set(i22, iDescent, i23, i24);
                    paint2.setStyle(i25 == 0 ? Paint.Style.FILL : Paint.Style.STROKE);
                    canvas.drawOval(rectF, paint2);
                } else {
                    rect.set(i22, iDescent, i23, i24);
                    paint2.setStyle(Paint.Style.FILL);
                    canvas.drawRect(rect, paint2);
                }
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z5) {
        return this.f38519b.f36046a;
    }
}
