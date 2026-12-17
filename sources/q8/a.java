package q8;

import u0.lb.gMKEqXwFUcyne;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f36676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f36677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f36678c;

    public static a a(Object obj) {
        return new a(obj, d.f36681b, null);
    }

    public static a b(Object obj) {
        return new a(obj, d.f36682c, null);
    }

    public final boolean equals(Object obj) {
        b bVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            b bVar2 = aVar.f36678c;
            if (this.f36676a.equals(aVar.f36676a) && this.f36677b.equals(aVar.f36677b) && ((bVar = this.f36678c) != null ? bVar.equals(bVar2) : bVar2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((1000003 * 1000003) ^ this.f36676a.hashCode()) * 1000003) ^ this.f36677b.hashCode()) * 1000003;
        b bVar = this.f36678c;
        return (iHashCode ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f36676a + ", priority=" + this.f36677b + ", productData=" + this.f36678c + ", eventContext=null}";
    }

    public a(Object obj, d dVar, b bVar) {
        if (obj != null) {
            this.f36676a = obj;
            this.f36677b = dVar;
            this.f36678c = bVar;
            return;
        }
        throw new NullPointerException(gMKEqXwFUcyne.nGUhFnbzwIIcX);
    }
}
