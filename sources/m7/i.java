package m7;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i8.c f28567b = new i8.c(0);

    @Override // m7.e
    public final void a(MessageDigest messageDigest) {
        int i11 = 0;
        while (true) {
            i8.c cVar = this.f28567b;
            if (i11 >= cVar.f43706d) {
                return;
            }
            h hVar = (h) cVar.g(i11);
            Object objK = this.f28567b.k(i11);
            g gVar = hVar.f28564b;
            if (hVar.f28566d == null) {
                hVar.f28566d = hVar.f28565c.getBytes(e.f28560a);
            }
            gVar.d(hVar.f28566d, objK, messageDigest);
            i11++;
        }
    }

    public final Object c(h hVar) {
        i8.c cVar = this.f28567b;
        return cVar.containsKey(hVar) ? cVar.get(hVar) : hVar.f28563a;
    }

    @Override // m7.e
    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f28567b.equals(((i) obj).f28567b);
        }
        return false;
    }

    @Override // m7.e
    public final int hashCode() {
        return this.f28567b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.f28567b + '}';
    }
}
