package z60;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class n0 extends h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static w6.c f47615l = new w6.c("Serif");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ko.x f47616j;
    public final float k;

    public n0(String str, int i11, float f10, w6.c cVar) {
        super(null, null);
        this.k = f10;
        w6.c cVar2 = new w6.c((Typeface) cVar.f43996c, i11, cVar.f43995b);
        ko.x xVar = new ko.x();
        xVar.f26644b = str.toCharArray();
        xVar.f26645c = cVar2;
        Paint paint = new Paint(1);
        paint.setTypeface((Typeface) cVar2.f43996c);
        paint.setTextSize(cVar2.f43995b);
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        float f11 = rect.left;
        float f12 = rect.top;
        float fWidth = rect.width();
        float fHeight = rect.height();
        ev.m mVar = new ev.m();
        mVar.f18559b = f11;
        mVar.f18560c = f12;
        mVar.f18561d = fWidth;
        mVar.f18562e = fHeight;
        xVar.f26646d = mVar;
        this.f47616j = xVar;
        ev.m mVar2 = (ev.m) xVar.f26646d;
        float f13 = ((-mVar2.f18560c) * f10) / 10.0f;
        this.f47547e = f13;
        this.f47548f = ((mVar2.f18562e * f10) / 10.0f) - f13;
        this.f47546d = (((mVar2.f18561d + mVar2.f18559b) + 0.4f) * f10) / 10.0f;
    }

    @Override // z60.h
    public final void c(w70.a aVar, float f10, float f11) {
        aVar.i(f10, f11);
        float f12 = this.k;
        double d11 = ((double) f12) * 0.1d;
        aVar.e(d11, d11);
        ko.x xVar = this.f47616j;
        xVar.getClass();
        w6.c cVar = aVar.f44093f;
        w6.c cVar2 = (w6.c) xVar.f26645c;
        boolean z5 = cVar2 != cVar;
        if (z5) {
            aVar.f44093f = cVar2;
        }
        char[] cArr = (char[]) xVar.f26644b;
        int length = cArr.length;
        Paint paint = aVar.f44089b;
        w6.c cVar3 = aVar.f44093f;
        if (cVar3 != null) {
            paint.setTypeface((Typeface) cVar3.f43996c);
            paint.setTextSize(aVar.f44093f.f43995b);
        }
        float f13 = 0;
        aVar.f44090c.drawText(cArr, 0, length, f13, f13, paint);
        if (z5) {
            aVar.f44093f = cVar;
        }
        double d12 = 10.0f / f12;
        aVar.e(d12, d12);
        aVar.i(-f10, -f11);
    }

    @Override // z60.h
    public final int d() {
        return 0;
    }
}
