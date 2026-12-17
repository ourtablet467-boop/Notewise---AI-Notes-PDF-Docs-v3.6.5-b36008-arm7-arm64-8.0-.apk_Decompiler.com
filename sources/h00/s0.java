package h00;

import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Random f21397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f21398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f21399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f21400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f21401e;

    public final long a() {
        long j11 = this.f21401e;
        double d11 = j11;
        this.f21401e = Math.min((long) (this.f21399c * d11), this.f21398b);
        double d12 = this.f21400d;
        double d13 = (-d12) * d11;
        double d14 = d12 * d11;
        tc.b.e(d14 >= d13);
        return j11 + ((long) ((this.f21397a.nextDouble() * (d14 - d13)) + d13));
    }
}
