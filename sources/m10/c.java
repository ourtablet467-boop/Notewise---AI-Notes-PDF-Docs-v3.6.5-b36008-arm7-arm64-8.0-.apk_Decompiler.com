package m10;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f28265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28266b;

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return ((c) obj).f28265a == this.f28265a;
        }
        return ((a) obj).get() == this.f28265a;
    }

    public final int hashCode() {
        return this.f28266b;
    }
}
