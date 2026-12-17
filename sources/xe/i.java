package xe;

import com.huawei.hms.network.embedded.c4;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import la.y;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f45229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dd.m f45230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f45231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f45232d;

    public i(int i11, dd.m mVar, ArrayList arrayList, List list) {
        y.b(!list.isEmpty(), "Cannot create an empty mutation batch", new Object[0]);
        this.f45229a = i11;
        this.f45230b = mVar;
        this.f45231c = arrayList;
        this.f45232d = list;
    }

    public final f a(we.k kVar, f fVar) {
        dd.m mVar;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            ArrayList arrayList = this.f45231c;
            int size = arrayList.size();
            mVar = this.f45230b;
            if (i12 >= size) {
                break;
            }
            h hVar = (h) arrayList.get(i12);
            if (hVar.f45226a.equals(kVar.f44214a)) {
                fVar = hVar.a(kVar, fVar, mVar);
            }
            i12++;
        }
        while (true) {
            List list = this.f45232d;
            if (i11 >= list.size()) {
                return fVar;
            }
            h hVar2 = (h) list.get(i11);
            if (hVar2.f45226a.equals(kVar.f44214a)) {
                fVar = hVar2.a(kVar, fVar, mVar);
            }
            i11++;
        }
    }

    public final HashSet b() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f45232d.iterator();
        while (it.hasNext()) {
            hashSet.add(((h) it.next()).f45226a);
        }
        return hashSet;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && i.class == obj.getClass()) {
                i iVar = (i) obj;
                if (this.f45229a == iVar.f45229a && this.f45230b.equals(iVar.f45230b) && this.f45231c.equals(iVar.f45231c) && this.f45232d.equals(iVar.f45232d)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f45232d.hashCode() + ((this.f45231c.hashCode() + ((this.f45230b.hashCode() + (this.f45229a * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MutationBatch(batchId=");
        sb2.append(this.f45229a);
        sb2.append(", localWriteTime=");
        sb2.append(this.f45230b);
        sb2.append(", baseMutations=");
        sb2.append(this.f45231c);
        sb2.append(", mutations=");
        return n2.q.l(sb2, this.f45232d, c4.f11940l);
    }
}
