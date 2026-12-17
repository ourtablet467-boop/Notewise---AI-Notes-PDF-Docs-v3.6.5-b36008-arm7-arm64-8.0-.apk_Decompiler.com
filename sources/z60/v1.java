package z60;

import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class v1 extends d0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f47723o;

    @Override // z60.d0, z60.h
    public final void c(w70.a aVar, float f10, float f11) {
        float f12 = this.k;
        float f13 = f12 / 2.0f;
        this.f47479j.c(aVar, f10 + this.f47480l + f12, f11);
        kb.f fVarC = aVar.c();
        aVar.g(new kb.f(f12));
        float f14 = f10 + f13;
        float f15 = this.f47547e;
        float f16 = (f11 - f15) + f13;
        float f17 = this.f47546d;
        float f18 = this.f47723o;
        float f19 = ((f15 + this.f47548f) - f18) - f12;
        Paint paint = aVar.f44089b;
        paint.setStyle(Paint.Style.STROKE);
        aVar.f44090c.drawRect(f14, f16, f14 + ((f17 - f18) - f12), f16 + f19, paint);
        float fAbs = (float) Math.abs(1.0d / aVar.d().f46005e);
        aVar.g(new kb.f(fAbs));
        float f21 = (f10 + f18) - fAbs;
        float f22 = ((this.f47548f + f11) - f18) - fAbs;
        float f23 = this.f47546d - f18;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        aVar.f44090c.drawRect(f21, f22, f21 + f23, f22 + f18, paint);
        float f24 = ((f10 + this.f47546d) - f18) - fAbs;
        float f25 = this.f47547e;
        float f26 = (f11 - f25) + f13 + f18;
        float f27 = ((this.f47548f + f25) - (2.0f * f18)) - f13;
        paint.setStyle(style);
        aVar.f44090c.drawRect(f24, f26, f24 + f18, f26 + f27, paint);
        aVar.g(fVarC);
    }

    @Override // z60.d0, z60.h
    public final int d() {
        return this.f47479j.d();
    }
}
