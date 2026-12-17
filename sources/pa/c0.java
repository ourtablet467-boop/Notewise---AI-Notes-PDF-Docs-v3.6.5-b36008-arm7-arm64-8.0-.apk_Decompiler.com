package pa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements f0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f34657u;

    public c0(int i11) {
        this.f34657u = i11;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return f0.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof f0) {
                if (this.f34657u == ((c0) ((f0) obj)).f34657u) {
                    Object obj2 = e0.f34686b;
                    if (obj2.equals(obj2)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f34657u ^ 14552422) + (e0.f34686b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f34657u + "intEncoding=" + e0.f34686b + com.huawei.hms.network.embedded.c4.f11940l;
    }
}
