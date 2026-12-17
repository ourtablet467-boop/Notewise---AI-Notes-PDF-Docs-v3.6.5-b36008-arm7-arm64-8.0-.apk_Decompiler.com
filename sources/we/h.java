package we;

import java.util.Collections;
import java.util.List;
import la.y;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final up.n f44205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ie.d f44206d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f44207b;

    static {
        up.n nVar = new up.n(8);
        f44205c = nVar;
        f44206d = new ie.d(nVar, Collections.EMPTY_LIST);
    }

    public h(m mVar) {
        y.b(f(mVar), "Not a document key path: %s", mVar);
        this.f44207b = mVar;
    }

    public static h b() {
        List list = Collections.EMPTY_LIST;
        m mVar = m.f44224c;
        return new h(list.isEmpty() ? m.f44224c : new m(list));
    }

    public static h c(String str) {
        m mVarM = m.m(str);
        boolean z5 = false;
        if (mVarM.f44200b.size() > 4 && mVarM.g(0).equals("projects") && mVarM.g(2).equals("databases") && mVarM.g(4).equals("documents")) {
            z5 = true;
        }
        y.b(z5, "Tried to parse an invalid key: %s", mVarM);
        return new h((m) mVarM.k());
    }

    public static boolean f(m mVar) {
        return mVar.f44200b.size() % 2 == 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(h hVar) {
        return this.f44207b.compareTo(hVar.f44207b);
    }

    public final String d() {
        m mVar = this.f44207b;
        return mVar.g(mVar.f44200b.size() - 2);
    }

    public final m e() {
        return (m) this.f44207b.l();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        return this.f44207b.equals(((h) obj).f44207b);
    }

    public final int hashCode() {
        return this.f44207b.hashCode();
    }

    public final String toString() {
        return this.f44207b.c();
    }
}
