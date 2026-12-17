package z3;

import gt.ZllD.AZrwAcPg;
import n2.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f47340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f47341c;

    public a(long j11, long j12, int i11) {
        this.f47339a = i11;
        switch (i11) {
            case 1:
                this.f47340b = j11;
                this.f47341c = j12;
                break;
            default:
                this.f47340b = j12;
                this.f47341c = j11;
                break;
        }
    }

    public static long d(long j11, r rVar) {
        long jZ = rVar.z();
        if ((128 & jZ) != 0) {
            return 8589934591L & ((((jZ & 1) << 32) | rVar.B()) + j11);
        }
        return -9223372036854775807L;
    }

    @Override // z3.b
    public final String toString() {
        switch (this.f47339a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb2.append(this.f47340b);
                sb2.append(", identifier= ");
                return a2.b.j(sb2, this.f47341c, " }");
            default:
                StringBuilder sb3 = new StringBuilder(AZrwAcPg.VjPmuizOJx);
                sb3.append(this.f47340b);
                sb3.append(", playbackPositionUs= ");
                return a2.b.j(sb3, this.f47341c, " }");
        }
    }
}
