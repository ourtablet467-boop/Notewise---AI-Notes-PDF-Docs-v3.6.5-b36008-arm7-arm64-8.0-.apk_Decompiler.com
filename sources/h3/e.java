package h3;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f21584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f21585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f21586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f21587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f21588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f21589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean[] f21590g = new boolean[15];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21591h;

    public final boolean a() {
        return this.f21587d > 15 && this.f21591h == 0;
    }

    public final void b(long j11) {
        long j12 = this.f21587d;
        if (j12 == 0) {
            this.f21584a = j11;
        } else if (j12 == 1) {
            long j13 = j11 - this.f21584a;
            this.f21585b = j13;
            this.f21589f = j13;
            this.f21588e = 1L;
        } else {
            long j14 = j11 - this.f21586c;
            int i11 = (int) (j12 % 15);
            long jAbs = Math.abs(j14 - this.f21585b);
            boolean[] zArr = this.f21590g;
            if (jAbs <= 1000000) {
                this.f21588e++;
                this.f21589f += j14;
                if (zArr[i11]) {
                    zArr[i11] = false;
                    this.f21591h--;
                }
            } else if (!zArr[i11]) {
                zArr[i11] = true;
                this.f21591h++;
            }
        }
        this.f21587d++;
        this.f21586c = j11;
    }

    public final void c() {
        this.f21587d = 0L;
        this.f21588e = 0L;
        this.f21589f = 0L;
        this.f21591h = 0;
        Arrays.fill(this.f21590g, false);
    }
}
