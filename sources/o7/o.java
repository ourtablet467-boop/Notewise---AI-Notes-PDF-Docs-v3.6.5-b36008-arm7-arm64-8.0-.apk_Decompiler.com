package o7;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o implements Iterable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f31727b;

    public o(ArrayList arrayList) {
        this.f31727b = arrayList;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f31727b.iterator();
    }
}
