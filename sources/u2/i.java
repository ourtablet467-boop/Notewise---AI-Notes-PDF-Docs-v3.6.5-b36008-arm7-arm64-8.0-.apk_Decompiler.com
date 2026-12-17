package u2;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i implements c3.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f40759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f40760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f40761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f40762e;

    public i(h hVar, long j11, long j12) {
        this.f40759b = j11;
        this.f40760c = j12;
        this.f40761d = j11 - 1;
        this.f40762e = hVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // c3.l
    public final long c() {
        long j11 = this.f40761d;
        if (j11 < this.f40759b || j11 > this.f40760c) {
            throw new NoSuchElementException();
        }
        return this.f40762e.e(j11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // c3.l
    public final long h() {
        long j11 = this.f40761d;
        if (j11 < this.f40759b || j11 > this.f40760c) {
            throw new NoSuchElementException();
        }
        return this.f40762e.d(j11);
    }

    @Override // c3.l
    public final boolean next() {
        long j11 = this.f40761d + 1;
        this.f40761d = j11;
        return !(j11 > this.f40760c);
    }
}
