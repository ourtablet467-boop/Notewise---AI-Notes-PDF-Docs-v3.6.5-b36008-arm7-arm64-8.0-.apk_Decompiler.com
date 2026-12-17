package ka;

import java.util.AbstractMap;
import java.util.Objects;
import na.y0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f26202d;

    public h(i iVar) {
        this.f26202d = iVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i11) {
        i iVar = this.f26202d;
        y0.a(i11, iVar.f26205f);
        Object[] objArr = iVar.f26204e;
        int i12 = i11 + i11;
        Object obj = objArr[i12];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i12 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26202d.f26205f;
    }
}
