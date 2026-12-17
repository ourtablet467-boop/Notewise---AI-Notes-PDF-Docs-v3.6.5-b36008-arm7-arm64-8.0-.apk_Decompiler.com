package hm;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p40.d implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f22240b;

    public a(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f22240b = new ArrayList(list);
    }

    @Override // p40.a
    public final int a() {
        return this.f22240b.size();
    }

    @Override // java.util.List
    public final Object get(int i11) {
        return this.f22240b.get(i11);
    }

    @Override // p40.a, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return this.f22240b.toArray(new Object[0]);
    }
}
