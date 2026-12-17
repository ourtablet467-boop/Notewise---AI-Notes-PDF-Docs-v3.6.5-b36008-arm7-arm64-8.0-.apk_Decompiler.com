package m30;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u20.c f28377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f28378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l30.a f28379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Supplier f28380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n30.d f28381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f28382g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f28376a = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile u20.b f28383h = null;

    public k(u20.c cVar, c cVar2, l30.a aVar, Supplier supplier, n30.d dVar, List list) {
        this.f28377b = cVar;
        this.f28378c = cVar2;
        this.f28379d = aVar;
        this.f28380e = supplier;
        this.f28381f = dVar;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((j) it.next());
        }
        this.f28382g = arrayList.isEmpty() ? e.f28360b : arrayList.size() == 1 ? (j) arrayList.get(0) : new d(new ArrayList(arrayList));
    }
}
