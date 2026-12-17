package h4;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends g4.h implements Comparable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f21793l;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        h hVar = (h) obj;
        if (f(4) != hVar.f(4)) {
            if (f(4)) {
                return 1;
            }
            return -1;
        }
        long j11 = this.f36109h - hVar.f36109h;
        if (j11 == 0) {
            j11 = this.f21793l - hVar.f21793l;
            if (j11 == 0) {
                return 0;
            }
        }
        if (j11 > 0) {
            return 1;
        }
        return -1;
    }
}
