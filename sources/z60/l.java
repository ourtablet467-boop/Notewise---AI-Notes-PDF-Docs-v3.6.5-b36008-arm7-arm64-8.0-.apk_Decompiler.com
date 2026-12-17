package z60;

import android.graphics.Paint;
import android.graphics.Typeface;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m f47589j;
    public final float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f47590l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final char[] f47591m;

    public l(j jVar) {
        super(null, null);
        this.f47591m = new char[1];
        char c8 = jVar.f47563a;
        int i11 = jVar.f47566d;
        this.f47589j = new m(i11, i11, c8);
        t0 t0Var = jVar.f47565c;
        this.k = t0Var.f47707e;
        this.f47546d = t0Var.f47703a;
        this.f47547e = t0Var.f47704b;
        this.f47548f = t0Var.f47705c;
        this.f47590l = t0Var.f47706d;
    }

    @Override // z60.h
    public final void c(w70.a aVar, float f10, float f11) {
        y70.a aVarD = aVar.d();
        aVar.i(f10, f11);
        m mVar = this.f47589j;
        w6.c cVarA = ((b0) b0.f47445y.get(Integer.valueOf(mVar.f47603b))).a();
        HashMap map = d2.f47487d;
        float f12 = this.k;
        if (Math.abs(f12 - 100.0f) > 1.0E-7f) {
            double d11 = f12 / 100.0f;
            aVar.e(d11, d11);
        }
        if (aVar.f44093f != cVarA) {
            aVar.f44093f = cVarA;
        }
        char c8 = mVar.f47602a;
        char[] cArr = this.f47591m;
        cArr[0] = c8;
        Paint paint = aVar.f44089b;
        w6.c cVar = aVar.f44093f;
        if (cVar != null) {
            paint.setTypeface((Typeface) cVar.f43996c);
            paint.setTextSize(aVar.f44093f.f43995b);
        }
        float f13 = 0;
        aVar.f44090c.drawText(cArr, 0, 1, f13, f13, paint);
        aVar.h(aVarD);
    }

    @Override // z60.h
    public final int d() {
        return this.f47589j.f47603b;
    }

    public final String toString() {
        return super.toString() + "=" + this.f47589j.f47602a;
    }
}
