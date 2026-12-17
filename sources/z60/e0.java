package z60;

import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final w70.b f47498j = new w70.b(102, 102, 102);
    public static final w70.b k = new w70.b(153, 153, 255);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final kb.f f47499l = new kb.f(3.8f, 4.0f, 3);

    public static void e(w70.a aVar, float f10, float f11) {
        aVar.f(k);
        aVar.i(f10, f11);
        Paint paint = aVar.f44089b;
        paint.setStyle(Paint.Style.FILL);
        RectF rectF = aVar.f44088a;
        float f12 = 0;
        float f13 = 8;
        rectF.set(f12, f12, f13, f13);
        aVar.f44090c.drawArc(rectF, f12, 360, false, paint);
        aVar.f(w70.b.f44103j);
        aVar.a(8, 8);
        aVar.i(-f10, -f11);
    }

    @Override // z60.h
    public final void c(w70.a aVar, float f10, float f11) {
        y70.a aVarD = aVar.d();
        w70.b bVarB = aVar.b();
        kb.f fVarC = aVar.c();
        float f12 = this.f47547e;
        aVar.i(((0.25f * f12) / 2.15f) + f10, f11 - (f12 * 0.81395346f));
        aVar.f(f47498j);
        aVar.g(f47499l);
        double d11 = (this.f47547e * 0.05f) / 2.15f;
        aVar.e(d11, d11);
        float f13 = (float) 20.5d;
        float f14 = (float) 17.5d;
        aVar.f44090c.rotate((float) Math.toDegrees(-0.4537856055185257d), f13, f14);
        aVar.a(43, 32);
        aVar.f44090c.rotate((float) Math.toDegrees(0.4537856055185257d), f13, f14);
        aVar.g(fVarC);
        e(aVar, 16.0f, -5.0f);
        e(aVar, -1.0f, 7.0f);
        e(aVar, 5.0f, 28.0f);
        e(aVar, 27.0f, 24.0f);
        e(aVar, 36.0f, 3.0f);
        aVar.g(fVarC);
        aVar.h(aVarD);
        aVar.f(bVarB);
    }

    @Override // z60.h
    public final int d() {
        return 0;
    }
}
