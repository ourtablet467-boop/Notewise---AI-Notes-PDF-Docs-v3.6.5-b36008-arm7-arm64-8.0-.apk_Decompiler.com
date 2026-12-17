package la;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f27264u;

    public a(int i11) {
        this.f27264u = i11;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return e.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof e) {
                if (this.f27264u == ((a) ((e) obj)).f27264u) {
                    Object obj2 = d.f27295b;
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
        return (this.f27264u ^ 14552422) + (d.f27295b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f27264u + "intEncoding=" + d.f27295b + com.huawei.hms.network.embedded.c4.f11940l;
    }
}
