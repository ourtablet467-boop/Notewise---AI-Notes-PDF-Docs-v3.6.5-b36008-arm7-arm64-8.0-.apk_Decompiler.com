package t00;

import android.graphics.Paint;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f39485j;

    public d(q00.e eVar, l lVar) {
        super(eVar, lVar);
        this.f39485j = lVar;
    }

    @Override // u00.e, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i11, int i12, Paint.FontMetricsInt fontMetricsInt) {
        int i13;
        int iHeight;
        l lVar = this.f39485j;
        if (!lVar.a()) {
            return (int) (paint.measureText(charSequence, i11, i12) + 0.5f);
        }
        Rect bounds = lVar.getBounds();
        int i14 = bounds.right;
        if (fontMetricsInt != null && (i13 = fontMetricsInt.bottom - fontMetricsInt.top) < (iHeight = bounds.height())) {
            int i15 = fontMetricsInt.bottom;
            int i16 = fontMetricsInt.descent;
            int i17 = i15 - i16;
            int i18 = fontMetricsInt.top;
            int i19 = fontMetricsInt.ascent;
            int i21 = i18 - i19;
            int i22 = (iHeight - i13) / 2;
            int i23 = i19 - i22;
            fontMetricsInt.ascent = i23;
            int i24 = i16 + i22;
            fontMetricsInt.descent = i24;
            fontMetricsInt.top = i23 + i21;
            fontMetricsInt.bottom = i24 + i17;
        }
        return i14;
    }
}
