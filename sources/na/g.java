package na;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g implements j {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f30154u;

    public g(int i11) {
        this.f30154u = i11;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return j.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof j) {
                if (this.f30154u == ((g) ((j) obj)).f30154u) {
                    Object obj2 = i.f30182b;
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
        return (this.f30154u ^ 14552422) + (i.f30182b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f30154u + "intEncoding=" + i.f30182b + com.huawei.hms.network.embedded.c4.f11940l;
    }
}
