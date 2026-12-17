package dc;

import la.q6;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m extends q6 {
    @Override // la.q6
    public final void a(y yVar, float f10, float f11) {
        float f12 = f11 * f10;
        yVar.d(0.0f, f12, 180.0f, 90.0f);
        float f13 = f12 * 2.0f;
        u uVar = new u(0.0f, 0.0f, f13, f13);
        uVar.f16831f = 180.0f;
        uVar.f16832g = 90.0f;
        yVar.f16844g.add(uVar);
        s sVar = new s(uVar);
        yVar.a(180.0f);
        yVar.f16845h.add(sVar);
        yVar.f16842e = 270.0f;
        float f14 = (0.0f + f13) * 0.5f;
        float f15 = (f13 - 0.0f) / 2.0f;
        double d11 = 270.0f;
        yVar.f16840c = (((float) Math.cos(Math.toRadians(d11))) * f15) + f14;
        yVar.f16841d = (f15 * ((float) Math.sin(Math.toRadians(d11)))) + f14;
    }
}
