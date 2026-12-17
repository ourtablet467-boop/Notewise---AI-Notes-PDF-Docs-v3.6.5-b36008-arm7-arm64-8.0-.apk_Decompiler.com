package oa;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o extends j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient la.ya f32275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f32276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f32277f = 1;

    public o(la.ya yaVar, Object[] objArr) {
        this.f32275d = yaVar;
        this.f32276e = objArr;
    }

    @Override // oa.e
    public final int a(Object[] objArr) {
        i nVar = this.f32193c;
        if (nVar == null) {
            nVar = new n(this);
            this.f32193c = nVar;
        }
        return nVar.a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f32275d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        i nVar = this.f32193c;
        if (nVar == null) {
            nVar = new n(this);
            this.f32193c = nVar;
        }
        return nVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f32277f;
    }
}
