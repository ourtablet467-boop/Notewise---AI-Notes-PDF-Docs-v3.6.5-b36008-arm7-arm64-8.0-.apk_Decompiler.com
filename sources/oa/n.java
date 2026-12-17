package oa;

import java.util.AbstractMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f32264d;

    public n(o oVar) {
        this.f32264d = oVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i11) {
        o oVar = this.f32264d;
        na.zc.a(i11, oVar.f32277f);
        Object[] objArr = oVar.f32276e;
        int i12 = i11 + i11;
        Object obj = objArr[i12];
        obj.getClass();
        Object obj2 = objArr[i12 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32264d.f32277f;
    }
}
