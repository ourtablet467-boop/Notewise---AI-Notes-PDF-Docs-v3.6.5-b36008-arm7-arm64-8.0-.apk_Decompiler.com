package d7;

import android.graphics.Color;
import android.graphics.PointF;
import com.google.android.gms.internal.p000firebaseauthapi.e9;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e9 f16629a = e9.h("x", "y");

    public static int a(e7.c cVar) {
        cVar.s();
        int iD = (int) (cVar.D() * 255.0d);
        int iD2 = (int) (cVar.D() * 255.0d);
        int iD3 = (int) (cVar.D() * 255.0d);
        while (cVar.A()) {
            cVar.S0();
        }
        cVar.u();
        return Color.argb(255, iD, iD2, iD3);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static PointF b(e7.c cVar, float f10) {
        int iE = z.d.e(cVar.w0());
        if (iE == 0) {
            cVar.s();
            float fD = (float) cVar.D();
            float fD2 = (float) cVar.D();
            while (cVar.w0() != 2) {
                cVar.S0();
            }
            cVar.u();
            return new PointF(fD * f10, fD2 * f10);
        }
        if (iE != 2) {
            if (iE != 6) {
                throw new IllegalArgumentException("Unknown point starts with ".concat(df.f.u(cVar.w0())));
            }
            float fD3 = (float) cVar.D();
            float fD4 = (float) cVar.D();
            while (cVar.A()) {
                cVar.S0();
            }
            return new PointF(fD3 * f10, fD4 * f10);
        }
        cVar.t();
        float fD5 = 0.0f;
        float fD6 = 0.0f;
        while (cVar.A()) {
            int iC0 = cVar.C0(f16629a);
            if (iC0 == 0) {
                fD5 = d(cVar);
            } else if (iC0 != 1) {
                cVar.K0();
                cVar.S0();
            } else {
                fD6 = d(cVar);
            }
        }
        cVar.w();
        return new PointF(fD5 * f10, fD6 * f10);
    }

    public static ArrayList c(e7.c cVar, float f10) {
        ArrayList arrayList = new ArrayList();
        cVar.s();
        while (cVar.w0() == 1) {
            cVar.s();
            arrayList.add(b(cVar, f10));
            cVar.u();
        }
        cVar.u();
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static float d(e7.c cVar) {
        int iW0 = cVar.w0();
        int iE = z.d.e(iW0);
        if (iE != 0) {
            if (iE == 6) {
                return (float) cVar.D();
            }
            throw new IllegalArgumentException("Unknown value for token of type ".concat(df.f.u(iW0)));
        }
        cVar.s();
        float fD = (float) cVar.D();
        while (cVar.A()) {
            cVar.S0();
        }
        cVar.u();
        return fD;
    }
}
