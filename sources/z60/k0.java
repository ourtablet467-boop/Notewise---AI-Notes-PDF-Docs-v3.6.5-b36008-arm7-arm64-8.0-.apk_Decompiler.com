package z60;

import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k0 extends h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f47575j;

    public k0(float f10, float f11, float f12) {
        super(null, null);
        this.f47575j = 0.0f;
        this.f47547e = f10;
        this.f47546d = f11;
        this.f47549g = f12;
    }

    @Override // z60.h
    public final void c(w70.a aVar, float f10, float f11) {
        w70.b bVarB = aVar.b();
        Paint paint = aVar.f44089b;
        float f12 = this.f47575j;
        if (f12 == 0.0f) {
            float f13 = this.f47547e;
            float f14 = f11 - f13;
            float f15 = this.f47546d;
            paint.setStyle(Paint.Style.FILL);
            aVar.f44090c.drawRect(f10, f14, f10 + f15, f14 + f13, paint);
        } else {
            float f16 = this.f47547e;
            float f17 = (f11 - f16) + f12;
            float f18 = this.f47546d;
            paint.setStyle(Paint.Style.FILL);
            aVar.f44090c.drawRect(f10, f17, f10 + f18, f17 + f16, paint);
        }
        aVar.f(bVarB);
    }

    @Override // z60.h
    public final int d() {
        return -1;
    }

    public k0(float f10, float f11, float f12, int i11) {
        super(null, null);
        this.f47547e = f10;
        this.f47546d = f11;
        this.f47549g = 0.0f;
        this.f47575j = f12;
    }
}
