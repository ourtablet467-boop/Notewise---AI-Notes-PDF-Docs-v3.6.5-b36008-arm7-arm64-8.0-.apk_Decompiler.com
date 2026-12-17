package g4;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f19887c;

    public f(long j11, byte[] bArr) {
        this.f19886b = j11;
        this.f19887c = bArr;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f19886b, ((f) obj).f19886b);
    }
}
