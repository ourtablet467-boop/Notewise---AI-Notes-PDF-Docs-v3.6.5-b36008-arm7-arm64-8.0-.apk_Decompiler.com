package d7;

import android.graphics.Color;
import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f implements d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f16604c = new f(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f16605d = new f(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f16606e = new f(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f16607f = new f(3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f16608g = new f(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f16609h = new f(5);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f16610b;

    public /* synthetic */ f(int i11) {
        this.f16610b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // d7.d0
    public final Object a(e7.c cVar, float f10) {
        switch (this.f16610b) {
            case 0:
                boolean z5 = true;
                if (cVar.w0() != 1) {
                    z5 = false;
                }
                if (z5) {
                    cVar.s();
                }
                double D = cVar.D();
                double D2 = cVar.D();
                double D3 = cVar.D();
                double D4 = cVar.w0() == 7 ? cVar.D() : 1.0d;
                if (z5) {
                    cVar.u();
                }
                if (D <= 1.0d && D2 <= 1.0d && D3 <= 1.0d) {
                    D *= 255.0d;
                    D2 *= 255.0d;
                    D3 *= 255.0d;
                    if (D4 <= 1.0d) {
                        D4 *= 255.0d;
                    }
                }
                return Integer.valueOf(Color.argb((int) D4, (int) D, (int) D2, (int) D3));
            case 1:
                return Float.valueOf(n.d(cVar) * f10);
            case 2:
                return Integer.valueOf(Math.round(n.d(cVar) * f10));
            case 3:
                return n.b(cVar, f10);
            case 4:
                int iW0 = cVar.w0();
                if (iW0 == 1) {
                    return n.b(cVar, f10);
                }
                if (iW0 == 3) {
                    return n.b(cVar, f10);
                }
                if (iW0 != 7) {
                    throw new IllegalArgumentException("Cannot convert json to point. Next token is ".concat(df.f.u(iW0)));
                }
                PointF pointF = new PointF(((float) cVar.D()) * f10, ((float) cVar.D()) * f10);
                while (cVar.A()) {
                    cVar.S0();
                }
                return pointF;
            default:
                boolean z11 = true;
                if (cVar.w0() != 1) {
                    z11 = false;
                }
                if (z11) {
                    cVar.s();
                }
                float fD = (float) cVar.D();
                float fD2 = (float) cVar.D();
                while (cVar.A()) {
                    cVar.S0();
                }
                if (z11) {
                    cVar.u();
                }
                return new g7.c((fD / 100.0f) * f10, (fD2 / 100.0f) * f10);
        }
    }
}
