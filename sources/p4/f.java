package p4;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f34233c;

    public f(int i11, b bVar) {
        this.f34232b = i11;
        this.f34233c = bVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f34232b, ((f) obj).f34232b);
    }
}
