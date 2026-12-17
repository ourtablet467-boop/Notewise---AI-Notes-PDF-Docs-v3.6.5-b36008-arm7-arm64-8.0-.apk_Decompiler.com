package f3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18955b;

    public /* synthetic */ h(long j11, boolean z5, int i11) {
        this.f18954a = i11;
        this.f18955b = j11;
    }

    public static h a(int i11, int i12, String str) {
        if (i11 < i12) {
            long j11 = 0;
            int i13 = i11;
            while (true) {
                if (i13 >= i12) {
                    break;
                }
                char cCharAt = str.charAt(i13);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                j11 = (j11 * 10) + ((long) (cCharAt - '0'));
                if (j11 <= 2147483647L) {
                    i13++;
                }
            }
            if (i13 != i11) {
                return new h(j11, i13);
            }
        }
        return null;
    }

    public static h b(j3.n nVar, n2.r rVar) {
        nVar.v(rVar.f29710a, 0, 8);
        rVar.M(0);
        int iM = rVar.m();
        return new h(rVar.q(), false, iM);
    }

    public h(long j11, int i11) {
        this.f18955b = j11;
        this.f18954a = i11;
    }

    public h(int i11, long j11) {
        tc.b.e(j11 >= 0);
        this.f18954a = i11;
        this.f18955b = j11;
    }
}
