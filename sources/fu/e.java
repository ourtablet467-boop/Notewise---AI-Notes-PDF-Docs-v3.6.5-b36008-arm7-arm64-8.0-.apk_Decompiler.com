package fu;

import android.graphics.PointF;
import pu.a0;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PointF f19462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final oz.m f19465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f1 f19466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f19467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f19468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final oz.i f19469h;

    public e(PointF pointF, boolean z5, boolean z11, oz.m mVar, f1 f1Var, boolean z12, int i11, oz.i iVar) {
        this.f19462a = pointF;
        this.f19463b = z5;
        this.f19464c = z11;
        this.f19465d = mVar;
        this.f19466e = f1Var;
        this.f19467f = z12;
        this.f19468g = i11;
        this.f19469h = iVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static d a() {
        d dVar = new d();
        f1 f1Var = a0.f35662a;
        if (f1Var == null) {
            throw new NullPointerException("Null referenceAngles");
        }
        dVar.f19457e = f1Var;
        dVar.f19455c = true;
        dVar.f19461i = (byte) (dVar.f19461i | 2);
        dVar.b(false);
        dVar.f19459g = 0;
        dVar.f19460h = null;
        return dVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:30:0x006d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    /* JADX WARN: Code duplicated, block: B:40:0x0088  */
    public final boolean equals(Object obj) {
        int i11;
        oz.i iVar;
        if (obj != this) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                oz.i iVar2 = eVar.f19469h;
                int i12 = eVar.f19468g;
                oz.m mVar = eVar.f19465d;
                if (this.f19462a.equals(eVar.f19462a) && this.f19463b == eVar.f19463b && this.f19464c == eVar.f19464c) {
                    oz.m mVar2 = this.f19465d;
                    if (mVar2 == null) {
                        if (mVar == null) {
                            if (this.f19466e.equals(eVar.f19466e) && this.f19467f == eVar.f19467f) {
                                i11 = this.f19468g;
                                if (i11 == 0) {
                                    if (i12 == 0) {
                                        iVar = this.f19469h;
                                        if (iVar == null) {
                                            if (iVar2 == null) {
                                            }
                                        } else if (iVar.equals(iVar2)) {
                                        }
                                    }
                                } else if (z.d.b(i11, i12)) {
                                    iVar = this.f19469h;
                                    if (iVar == null) {
                                        if (iVar2 == null) {
                                        }
                                    } else if (iVar.equals(iVar2)) {
                                    }
                                }
                            }
                        }
                    } else if (mVar2.equals(mVar)) {
                        if (this.f19466e.equals(eVar.f19466e)) {
                            i11 = this.f19468g;
                            if (i11 == 0) {
                                if (i12 == 0) {
                                    iVar = this.f19469h;
                                    if (iVar == null) {
                                        if (iVar2 == null) {
                                        }
                                    } else if (iVar.equals(iVar2)) {
                                    }
                                }
                            } else if (z.d.b(i11, i12)) {
                                iVar = this.f19469h;
                                if (iVar == null) {
                                    if (iVar2 == null) {
                                    }
                                } else if (iVar.equals(iVar2)) {
                                }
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
        int i11 = 1237;
        int iHashCode = (((((this.f19462a.hashCode() ^ 1000003) * 1000003) ^ (this.f19463b ? 1231 : 1237)) * 1000003) ^ (this.f19464c ? 1231 : 1237)) * 1000003;
        int iHashCode2 = 0;
        oz.m mVar = this.f19465d;
        int iHashCode3 = (((iHashCode ^ (mVar == null ? 0 : mVar.hashCode())) * 1000003) ^ this.f19466e.hashCode()) * 1000003;
        if (this.f19467f) {
            i11 = 1231;
        }
        int i12 = (iHashCode3 ^ i11) * 1000003;
        int i13 = this.f19468g;
        int iE = (i12 ^ (i13 == 0 ? 0 : z.d.e(i13))) * 1000003;
        oz.i iVar = this.f19469h;
        if (iVar != null) {
            iHashCode2 = iVar.hashCode();
        }
        return iE ^ iHashCode2;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("SketchSnapReasonForRotating{pivot=");
        sb2.append(this.f19462a);
        sb2.append(", shouldKeepPivotDistance=");
        sb2.append(this.f19463b);
        sb2.append(", shouldAllowAlignmentOffsetSnap=");
        sb2.append(this.f19464c);
        sb2.append(", referenceLine=");
        sb2.append(this.f19465d);
        sb2.append(", referenceAngles=");
        sb2.append(this.f19466e);
        sb2.append(", shouldDrawAngleGuideline=");
        sb2.append(this.f19467f);
        sb2.append(", drawAngleAtLocation=");
        int i11 = this.f19468g;
        if (i11 != 1) {
            str = i11 != 2 ? "null" : "START";
        } else {
            str = "MIDDLE";
        }
        sb2.append(str);
        sb2.append(", ellipseTransform=");
        sb2.append(this.f19469h);
        sb2.append("}");
        return sb2.toString();
    }
}
