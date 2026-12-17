package ae;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f325c = new j(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f327b;

    public j(int i11, int i12) {
        this.f326a = i11;
        this.f327b = i12;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        s.f.v(j.class, sb2, "[position = ");
        sb2.append(this.f326a);
        sb2.append(", length = ");
        return a2.b.g(this.f327b, "]", sb2);
    }
}
