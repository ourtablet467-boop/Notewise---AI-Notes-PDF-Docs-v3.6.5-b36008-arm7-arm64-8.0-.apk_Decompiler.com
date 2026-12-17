package b10;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f2079b;

    public f(String str, i iVar) {
        if (str == null) {
            throw new NullPointerException("Null key");
        }
        this.f2078a = str;
        if (iVar == null) {
            throw new NullPointerException("Null value");
        }
        this.f2079b = iVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f2078a.equals(fVar.f2078a) && this.f2079b.equals(fVar.f2079b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f2078a.hashCode() ^ 1000003) * 1000003) ^ this.f2079b.hashCode();
    }

    public final String toString() {
        return "KeyValueImpl{key=" + this.f2078a + ", value=" + this.f2079b + "}";
    }
}
