package re;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.protobuf.m f38091b;

    public d(com.google.protobuf.m mVar) {
        this.f38091b = mVar;
    }

    public static d a(byte[] bArr) {
        la.b0.a(bArr, "Provided bytes array must not be null.");
        return new d(com.google.protobuf.m.f(bArr, 0, bArr.length));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return cf.w.d(this.f38091b, ((d) obj).f38091b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            if (this.f38091b.equals(((d) obj).f38091b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f38091b.hashCode();
    }

    public final String toString() {
        return "Blob { bytes=" + cf.w.h(this.f38091b) + " }";
    }
}
