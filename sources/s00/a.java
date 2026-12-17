package s00;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import n2.q;
import oa.fd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements LeadingMarginSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f38515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q00.e f38516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f38517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f38518e;

    public a(q00.e eVar, int i11) {
        this.f38515b = i11;
        switch (i11) {
            case 1:
                this.f38517d = h.f38536a;
                this.f38518e = h.f38538c;
                this.f38516c = eVar;
                break;
            default:
                this.f38517d = h.f38536a;
                this.f38518e = h.f38538c;
                this.f38516c = eVar;
                break;
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i11, int i12, int i13, int i14, int i15, CharSequence charSequence, int i16, int i17, boolean z5, Layout layout) {
        int width;
        switch (this.f38515b) {
            case 0:
                q00.e eVar = this.f38516c;
                int i18 = eVar.f36047b;
                if (i18 == 0) {
                    i18 = (int) ((eVar.f36046a * 0.25f) + 0.5f);
                }
                Paint paint2 = this.f38518e;
                paint2.set(paint);
                eVar.getClass();
                int iA = fd.a(paint2.getColor(), 25);
                paint2.setStyle(Paint.Style.FILL);
                paint2.setColor(iA);
                int i19 = i12 * i18;
                int i21 = i11 + i19;
                int i22 = i19 + i21;
                int iMin = Math.min(i21, i22);
                int iMax = Math.max(i21, i22);
                Rect rect = this.f38517d;
                rect.set(iMin, i13, iMax, i15);
                canvas.drawRect(rect, paint2);
                break;
            default:
                int iC = q.c(i15, i13, 2, i13);
                Paint paint3 = this.f38518e;
                paint3.set(paint);
                q00.e eVar2 = this.f38516c;
                eVar2.getClass();
                paint3.setColor(fd.a(paint3.getColor(), 25));
                paint3.setStyle(Paint.Style.FILL);
                int i23 = eVar2.f36051f;
                if (i23 >= 0) {
                    paint3.setStrokeWidth(i23);
                }
                int strokeWidth = (int) ((((int) (paint3.getStrokeWidth() + 0.5f)) / 2.0f) + 0.5f);
                if (i12 > 0) {
                    width = canvas.getWidth();
                } else {
                    width = i11;
                    i11 -= canvas.getWidth();
                }
                int i24 = iC - strokeWidth;
                int i25 = iC + strokeWidth;
                Rect rect2 = this.f38517d;
                rect2.set(i11, i24, width, i25);
                canvas.drawRect(rect2, paint3);
                break;
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z5) {
        switch (this.f38515b) {
            case 0:
                return this.f38516c.f36046a;
            default:
                return 0;
        }
    }
}
