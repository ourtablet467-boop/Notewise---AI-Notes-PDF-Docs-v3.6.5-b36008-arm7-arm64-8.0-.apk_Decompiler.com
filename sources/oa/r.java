package oa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r implements v {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f32328u;

    public r(int i11) {
        this.f32328u = i11;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return v.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof v) {
                if (this.f32328u == ((r) ((v) obj)).f32328u) {
                    Object obj2 = u.f32372b;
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
        return (this.f32328u ^ 14552422) + (u.f32372b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f32328u + "intEncoding=" + u.f32372b + com.huawei.hms.network.embedded.c4.f11940l;
    }
}
