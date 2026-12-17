package e3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17597b;

    public a(long j11, long j12) {
        this.f17596a = j11;
        this.f17597b = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f17596a == aVar.f17596a && this.f17597b == aVar.f17597b;
    }

    public final int hashCode() {
        return (((int) this.f17596a) * 31) + ((int) this.f17597b);
    }
}
