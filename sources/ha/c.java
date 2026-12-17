package ha;

import la.aa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient e f22157d;

    public c(e eVar) {
        this.f22157d = eVar;
    }

    @Override // ha.e, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f22157d.contains(obj);
    }

    @Override // ha.e
    public final e e() {
        return this.f22157d;
    }

    @Override // ha.e, java.util.List
    /* JADX INFO: renamed from: f */
    public final e subList(int i11, int i12) {
        e eVar = this.f22157d;
        aa.b(i11, i12, eVar.size());
        return eVar.subList(eVar.size() - i12, eVar.size() - i11).e();
    }

    @Override // java.util.List
    public final Object get(int i11) {
        e eVar = this.f22157d;
        aa.a(i11, eVar.size());
        return eVar.get((eVar.size() - 1) - i11);
    }

    @Override // ha.e, java.util.List
    public final int indexOf(Object obj) {
        e eVar = this.f22157d;
        int iLastIndexOf = eVar.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (eVar.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // ha.e, java.util.List
    public final int lastIndexOf(Object obj) {
        e eVar = this.f22157d;
        int iIndexOf = eVar.indexOf(obj);
        if (iIndexOf >= 0) {
            return (eVar.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22157d.size();
    }
}
