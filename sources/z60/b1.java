package z60;

import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b1 extends d0 {
    @Override // z60.d0, z60.h
    public final void c(w70.a aVar, float f10, float f11) {
        float f12 = this.f47480l + f10;
        float f13 = this.k;
        this.f47479j.c(aVar, f12 + f13, f11);
        kb.f fVarC = aVar.c();
        aVar.g(new kb.f(f13));
        float f14 = f13 / 2.0f;
        float fMin = Math.min(this.f47546d - f13, (this.f47547e + this.f47548f) - f13) * 0.5f;
        float f15 = f10 + f14;
        float f16 = this.f47547e;
        float f17 = (f11 - f16) + f14;
        float f18 = this.f47546d - f13;
        float f19 = (f16 + this.f47548f) - f13;
        Paint paint = aVar.f44089b;
        paint.setStyle(Paint.Style.STROKE);
        RectF rectF = aVar.f44088a;
        rectF.set(f15, f17, f18 + f15, f19 + f17);
        aVar.f44090c.drawRoundRect(rectF, fMin, fMin, paint);
        aVar.g(fVarC);
    }

    @Override // z60.d0, z60.h
    public final int d() {
        return this.f47479j.d();
    }
}
