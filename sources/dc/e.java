package dc;

import la.q6;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends q6 {
    @Override // la.q6
    public final void a(y yVar, float f10, float f11) {
        float f12 = f11 * f10;
        yVar.d(0.0f, f12, 180.0f, 90.0f);
        double d11 = f12;
        yVar.c((float) (Math.sin(Math.toRadians(90.0f)) * d11), (float) (Math.sin(Math.toRadians(0.0f)) * d11));
    }
}
