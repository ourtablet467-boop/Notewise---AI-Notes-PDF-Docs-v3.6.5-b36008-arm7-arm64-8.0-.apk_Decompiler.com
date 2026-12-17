package k2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f25544c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25545a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25546b = 0;

    static {
        n2.d0.F(0);
        n2.d0.F(1);
        n2.d0.F(2);
        n2.d0.F(3);
    }

    public l(b1 b1Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof l) {
                l lVar = (l) obj;
                if (this.f25545a != lVar.f25545a || this.f25546b != lVar.f25546b) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((16337 + this.f25545a) * 31) + this.f25546b) * 31;
    }
}
