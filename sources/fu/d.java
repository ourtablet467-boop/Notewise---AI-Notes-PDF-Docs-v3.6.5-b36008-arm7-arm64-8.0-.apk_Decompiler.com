package fu;

import android.graphics.PointF;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PointF f19453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f19454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public oz.m f19456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f1 f19457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public oz.i f19460h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte f19461i;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final e a() {
        PointF pointF;
        f1 f1Var;
        if (this.f19461i == 7 && (pointF = this.f19453a) != null && (f1Var = this.f19457e) != null) {
            return new e(pointF, this.f19454b, this.f19455c, this.f19456d, f1Var, this.f19458f, this.f19459g, this.f19460h);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f19453a == null) {
            sb2.append(" pivot");
        }
        if ((this.f19461i & 1) == 0) {
            sb2.append(" shouldKeepPivotDistance");
        }
        if ((this.f19461i & 2) == 0) {
            sb2.append(" shouldAllowAlignmentOffsetSnap");
        }
        if (this.f19457e == null) {
            sb2.append(" referenceAngles");
        }
        if ((this.f19461i & 4) == 0) {
            sb2.append(" shouldDrawAngleGuideline");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }

    public final void b(boolean z5) {
        this.f19458f = z5;
        this.f19461i = (byte) (this.f19461i | 4);
    }

    public final void c(boolean z5) {
        this.f19454b = z5;
        this.f19461i = (byte) (this.f19461i | 1);
    }
}
