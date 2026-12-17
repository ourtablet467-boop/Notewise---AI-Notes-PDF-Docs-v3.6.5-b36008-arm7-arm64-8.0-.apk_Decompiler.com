package p00;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34065a;

    public f(String str) {
        this.f34065a = str;
    }

    public final Object a(g gVar) {
        Object obj = gVar.f34066a.get(this);
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(this.f34065a);
    }

    public final void b(g gVar, Object obj) {
        HashMap map = gVar.f34066a;
        if (obj == null) {
            map.remove(this);
        } else {
            map.put(this, obj);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        return this.f34065a.equals(((f) obj).f34065a);
    }

    public final int hashCode() {
        return this.f34065a.hashCode();
    }

    public final String toString() {
        return a2.b.k(new StringBuilder("Prop{name='"), this.f34065a, "'}");
    }
}
