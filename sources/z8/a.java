package z8;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c9.a f47800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f47801b;

    public a(c9.a aVar, HashMap map) {
        this.f47800a = aVar;
        this.f47801b = map;
    }

    public final long a(q8.d dVar, long j11, int i11) {
        long time = j11 - this.f47800a.getTime();
        b bVar = (b) this.f47801b.get(dVar);
        long j12 = bVar.f47802a;
        int i12 = i11 - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i12) * j12 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j12 > 1 ? j12 : 2L) * ((long) i12)))), time), bVar.f47803b);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f47800a.equals(aVar.f47800a) && this.f47801b.equals(aVar.f47801b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.f47800a.hashCode() ^ 1000003) * 1000003) ^ this.f47801b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f47800a + ", values=" + this.f47801b + "}";
    }
}
