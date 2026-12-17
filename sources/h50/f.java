package h50;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f22041e = new f(1, 0, 1);

    @Override // h50.d
    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        if (isEmpty() && ((f) obj).isEmpty()) {
            return true;
        }
        f fVar = (f) obj;
        return this.f22034b == fVar.f22034b && this.f22035c == fVar.f22035c;
    }

    @Override // h50.d
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f22034b * 31) + this.f22035c;
    }

    @Override // h50.d
    public final boolean isEmpty() {
        return this.f22034b > this.f22035c;
    }

    @Override // h50.d
    public final String toString() {
        return this.f22034b + ".." + this.f22035c;
    }
}
