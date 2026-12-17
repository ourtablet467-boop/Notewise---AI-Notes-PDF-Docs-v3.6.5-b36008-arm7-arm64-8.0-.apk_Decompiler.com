package na;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends ii {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f30085d;

    public c(d dVar) {
        this.f30085d = dVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i11) {
        d dVar = this.f30085d;
        lc.a(i11, dVar.f30099f);
        Object[] objArr = dVar.f30098e;
        int i12 = i11 + i11;
        Object obj = objArr[i12];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i12 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f30085d.f30099f;
    }
}
