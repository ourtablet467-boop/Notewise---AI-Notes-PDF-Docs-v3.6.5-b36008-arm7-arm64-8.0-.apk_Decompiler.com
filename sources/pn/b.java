package pn;

import android.util.LruCache;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class b extends LruCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f35464a;

    public b(int i11, a aVar) {
        super(i11);
        this.f35464a = aVar;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z5, Object obj, Object obj2, Object obj3) {
        super.entryRemoved(z5, obj, obj2, obj3);
        a aVar = this.f35464a;
        if (aVar != null) {
            aVar.b(obj, obj2, obj3);
        }
    }
}
