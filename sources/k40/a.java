package k40;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f25814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f25815b;

    public a(Object obj, Object obj2) {
        this.f25814a = obj;
        this.f25815b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        Object obj2 = aVar.f25814a;
        Object obj3 = this.f25814a;
        if (obj2 != obj3 && (obj2 == null || !obj2.equals(obj3))) {
            return false;
        }
        Object obj4 = aVar.f25815b;
        Object obj5 = this.f25815b;
        if (obj4 != obj5) {
            return obj4 != null && obj4.equals(obj5);
        }
        return true;
    }

    public final int hashCode() {
        Object obj = this.f25814a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f25815b;
        return (obj2 != null ? obj2.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "Pair{" + String.valueOf(this.f25814a) + " " + String.valueOf(this.f25815b) + "}";
    }
}
