package z60;

import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class d0 extends h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f47479j;
    public final float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f47480l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public w70.b f47481m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public w70.b f47482n;

    public d0(h hVar, float f10, float f11) {
        super(null, null);
        this.f47479j = hVar;
        float f12 = 2.0f * f11;
        this.f47546d = f12 + (f10 * 2.0f) + hVar.f47546d;
        this.f47547e = hVar.f47547e + f10 + f11;
        this.f47548f = hVar.f47548f + f10 + f11;
        this.f47549g = hVar.f47549g;
        this.k = f10;
        this.f47480l = f11;
    }

    @Override // z60.h
    public void c(w70.a aVar, float f10, float f11) {
        w70.b bVar = this.f47481m;
        kb.f fVarC = aVar.c();
        Paint paint = aVar.f44089b;
        float f12 = this.k;
        aVar.g(new kb.f(f12));
        float f13 = f12 / 2.0f;
        w70.b bVar2 = this.f47482n;
        if (bVar2 != null) {
            w70.b bVarB = aVar.b();
            aVar.f(bVar2);
            float f14 = f10 + f13;
            float f15 = this.f47547e;
            float f16 = (f11 - f15) + f13;
            float f17 = this.f47546d - f12;
            float f18 = (f15 + this.f47548f) - f12;
            paint.setStyle(Paint.Style.FILL);
            aVar.f44090c.drawRect(f14, f16, f17 + f14, f18 + f16, paint);
            aVar.f(bVarB);
        }
        if (bVar != null) {
            w70.b bVarB2 = aVar.b();
            aVar.f(bVar);
            float f19 = f10 + f13;
            float f21 = this.f47547e;
            float f22 = (f11 - f21) + f13;
            float f23 = this.f47546d - f12;
            float f24 = (f21 + this.f47548f) - f12;
            paint.setStyle(Paint.Style.STROKE);
            aVar.f44090c.drawRect(f19, f22, f23 + f19, f22 + f24, paint);
            aVar.f(bVarB2);
        } else {
            float f25 = f10 + f13;
            float f26 = this.f47547e;
            float f27 = (f11 - f26) + f13;
            float f28 = this.f47546d - f12;
            float f29 = (f26 + this.f47548f) - f12;
            paint.setStyle(Paint.Style.STROKE);
            aVar.f44090c.drawRect(f25, f27, f28 + f25, f27 + f29, paint);
        }
        aVar.g(fVarC);
        this.f47479j.c(aVar, f10 + this.f47480l + f12, f11);
    }

    @Override // z60.h
    public int d() {
        return this.f47479j.d();
    }
}
