package oa;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends lg {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f31831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f31833e;

    public c(d dVar, int i11) {
        super(0, false);
        this.f31833e = dVar;
        Object[] objArr = dVar.f31851d;
        objArr.getClass();
        this.f31831c = objArr[i11];
        this.f31832d = i11;
    }

    public final void a() {
        int i11 = this.f31832d;
        Object obj = this.f31831c;
        d dVar = this.f31833e;
        if (i11 != -1 && i11 < dVar.size()) {
            int i12 = this.f31832d;
            Object[] objArr = dVar.f31851d;
            objArr.getClass();
            if (na.yc.a(obj, objArr[i12])) {
                return;
            }
        }
        Object obj2 = d.k;
        this.f31832d = dVar.f(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f31831c;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        d dVar = this.f31833e;
        Map mapA = dVar.a();
        if (mapA != null) {
            return mapA.get(this.f31831c);
        }
        a();
        int i11 = this.f31832d;
        if (i11 == -1) {
            return null;
        }
        Object[] objArr = dVar.f31852e;
        objArr.getClass();
        return objArr[i11];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        d dVar = this.f31833e;
        Map mapA = dVar.a();
        Object obj2 = this.f31831c;
        if (mapA != null) {
            return mapA.put(obj2, obj);
        }
        a();
        int i11 = this.f31832d;
        if (i11 == -1) {
            dVar.put(obj2, obj);
            return null;
        }
        Object[] objArr = dVar.f31852e;
        objArr.getClass();
        Object obj3 = objArr[i11];
        objArr[i11] = obj;
        return obj3;
    }
}
