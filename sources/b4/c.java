package b4;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2386d;

    public c(long j11, long j12, long j13) {
        this.f2384b = j11;
        this.f2385c = j12;
        this.f2386d = j13;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f2384b, ((c) obj).f2384b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f2384b == cVar.f2384b && this.f2385c == cVar.f2385c && this.f2386d == cVar.f2386d;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f2384b), Long.valueOf(this.f2385c), Long.valueOf(this.f2386d));
    }
}
