package fu;

import android.graphics.Matrix;
import android.graphics.RectF;
import pu.a0;
import pu.x;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f19445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f19446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f19448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Float f19449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f1 f19450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d50.c f19451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f19452h;

    public c(RectF rectF, Matrix matrix, int i11, Float f10, Float f11, f1 f1Var, d50.c cVar, boolean z5) {
        this.f19445a = rectF;
        this.f19446b = matrix;
        this.f19447c = i11;
        this.f19448d = f10;
        this.f19449e = f11;
        this.f19450f = f1Var;
        this.f19451g = cVar;
        this.f19452h = z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static b a() {
        b bVar = new b();
        x xVar = a0.f35666e;
        if (xVar == null) {
            throw new NullPointerException("Null referenceAspectRatiosGuidelinesGetter");
        }
        bVar.f19442g = xVar;
        return bVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Code duplicated, block: B:26:0x005d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    public final boolean equals(Object obj) {
        Float f10;
        if (obj != this) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                Float f11 = cVar.f19449e;
                Float f12 = cVar.f19448d;
                if (this.f19445a.equals(cVar.f19445a) && this.f19446b.equals(cVar.f19446b) && z.d.b(this.f19447c, cVar.f19447c)) {
                    Float f13 = this.f19448d;
                    if (f13 == null) {
                        if (f12 == null) {
                            f10 = this.f19449e;
                            if (f10 == null) {
                                if (f11 == null) {
                                    if (this.f19450f.equals(cVar.f19450f) && this.f19451g.equals(cVar.f19451g) && this.f19452h == cVar.f19452h) {
                                    }
                                }
                            } else if (f10.equals(f11)) {
                                if (this.f19450f.equals(cVar.f19450f)) {
                                }
                            }
                        }
                    } else if (f13.equals(f12)) {
                        f10 = this.f19449e;
                        if (f10 == null) {
                            if (f11 == null) {
                                if (this.f19450f.equals(cVar.f19450f)) {
                                }
                            }
                        } else if (f10.equals(f11)) {
                            if (this.f19450f.equals(cVar.f19450f)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f19445a.hashCode() ^ 1000003) * 1000003) ^ this.f19446b.hashCode()) * 1000003) ^ z.d.e(this.f19447c)) * 1000003;
        int iHashCode2 = 0;
        Float f10 = this.f19448d;
        int iHashCode3 = (iHashCode ^ (f10 == null ? 0 : f10.hashCode())) * 1000003;
        Float f11 = this.f19449e;
        if (f11 != null) {
            iHashCode2 = f11.hashCode();
        }
        return ((((((iHashCode3 ^ iHashCode2) * 1000003) ^ this.f19450f.hashCode()) * 1000003) ^ this.f19451g.hashCode()) * 1000003) ^ (this.f19452h ? 1231 : 1237);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("SketchSnapReasonForResizing{constraint=");
        sb2.append(this.f19445a);
        sb2.append(", displayMatrix=");
        sb2.append(this.f19446b);
        sb2.append(", selectedControlPoint=");
        int i11 = this.f19447c;
        if (i11 == 1) {
            str = "TOP_LEFT";
        } else if (i11 == 2) {
            str = "TOP_RIGHT";
        } else if (i11 != 3) {
            str = i11 != 4 ? "null" : "BOTTOM_LEFT";
        } else {
            str = "BOTTOM_RIGHT";
        }
        sb2.append(str);
        sb2.append(", minPassiveDistanceToPivotHorizontal=");
        sb2.append(this.f19448d);
        sb2.append(", minPassiveDistanceToPivotVertical=");
        sb2.append(this.f19449e);
        sb2.append(", referenceAspectRatios=");
        sb2.append(this.f19450f);
        sb2.append(", referenceAspectRatiosGuidelinesGetter=");
        sb2.append(this.f19451g);
        sb2.append(", shouldKeepAspectRatio=");
        return df.f.n(sb2, this.f19452h, "}");
    }
}
