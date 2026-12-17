package pe;

import com.huawei.hms.network.embedded.c4;
import w70.kPhI.mpuninjbYrVp;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements d {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f35326u;

    public a(int i11) {
        this.f35326u = i11;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return d.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        if (this.f35326u != ((a) ((d) obj)).f35326u) {
            return false;
        }
        Object obj2 = c.f35327b;
        return obj2.equals(obj2);
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (14552422 ^ this.f35326u) + (c.f35327b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f35326u + mpuninjbYrVp.caIWfF + c.f35327b + c4.f11940l;
    }
}
