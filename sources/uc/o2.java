package uc;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o2 extends e5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f41273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Iterator f41274c;

    public /* synthetic */ o2(Iterator it, int i11) {
        this.f41273b = i11;
        this.f41274c = it;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f41273b) {
            case 0:
                break;
        }
        return this.f41274c.hasNext();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f41273b) {
            case 0:
                return this.f41274c.next();
            default:
                Map.Entry entry = (Map.Entry) this.f41274c.next();
                entry.getClass();
                return new f3(entry);
        }
    }
}
