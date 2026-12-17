package s8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f39138a;

    public q(Integer num) {
        this.f39138a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        Integer num = this.f39138a;
        q qVar = (q) ((c0) obj);
        if (num == null) {
            return qVar.f39138a == null;
        }
        return num.equals(qVar.f39138a);
    }

    public final int hashCode() {
        Integer num = this.f39138a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f39138a + "}";
    }
}
