package ia;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient String f23255e = "FIDO";

    @Override // ia.e
    public final int a(Object[] objArr) {
        objArr[0] = this.f23255e;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f23255e.equals(obj);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // ia.i
    public final h e() {
        f fVar = h.f23244c;
        Object[] objArr = {this.f23255e};
        for (int i11 = 0; i11 < 1; i11++) {
            if (objArr[i11] == null) {
                throw new NullPointerException(n2.q.g(i11, "at index "));
            }
        }
        return h.f(objArr, 1);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f23255e.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        j jVar = new j();
        jVar.f23248b = this.f23255e;
        return jVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return df.f.l("[", this.f23255e.toString(), "]");
    }
}
