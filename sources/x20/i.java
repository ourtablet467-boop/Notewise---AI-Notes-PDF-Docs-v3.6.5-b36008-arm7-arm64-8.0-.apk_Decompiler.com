package x20;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f44881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f44882c = new AtomicBoolean(false);

    public i(ArrayList arrayList) {
        this.f44881b = arrayList;
    }

    @Override // x20.g
    public final void C(l10.a aVar, n nVar) {
        ArrayList arrayList = this.f44881b;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ((g) obj).C(aVar, nVar);
        }
    }

    @Override // x20.g
    public final u20.b L() {
        ArrayList arrayList = this.f44881b;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            arrayList2.add(((g) obj).L());
        }
        return u20.b.d(arrayList2);
    }

    @Override // x20.g
    public final u20.b shutdown() {
        if (this.f44882c.getAndSet(true)) {
            return u20.b.f40805e;
        }
        ArrayList arrayList = this.f44881b;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            arrayList2.add(((g) obj).shutdown());
        }
        return u20.b.d(arrayList2);
    }
}
