package r;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class f implements Iterable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f37212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f37213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakHashMap f37214d = new WeakHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37215e = 0;

    public c a(Object obj) {
        c cVar = this.f37212b;
        while (cVar != null && !cVar.f37205b.equals(obj)) {
            cVar = cVar.f37207d;
        }
        return cVar;
    }

    public Object b(Object obj) {
        c cVarA = a(obj);
        if (cVarA == null) {
            return null;
        }
        this.f37215e--;
        WeakHashMap weakHashMap = this.f37214d;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((e) it.next()).a(cVarA);
            }
        }
        c cVar = cVarA.f37208e;
        if (cVar != null) {
            cVar.f37207d = cVarA.f37207d;
        } else {
            this.f37212b = cVarA.f37207d;
        }
        c cVar2 = cVarA.f37207d;
        if (cVar2 != null) {
            cVar2.f37208e = cVar;
        } else {
            this.f37213c = cVar;
        }
        cVarA.f37207d = null;
        cVarA.f37208e = null;
        return cVarA.f37206c;
    }

    public final boolean equals(Object obj) {
        b bVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f37215e != fVar.f37215e) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = fVar.iterator();
        while (true) {
            bVar = (b) it;
            if (!bVar.hasNext()) {
                break;
            }
            b bVar2 = (b) it2;
            if (!bVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) bVar.next();
            Object next = bVar2.next();
            if (entry != null || next == null) {
                if (entry == null || entry.equals(next)) {
                }
            }
            return false;
        }
        return (bVar.hasNext() || ((b) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) bVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        b bVar = new b(this.f37212b, this.f37213c, 0);
        this.f37214d.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            while (true) {
                b bVar = (b) it;
                if (!bVar.hasNext()) {
                    sb2.append("]");
                    return sb2.toString();
                }
                sb2.append(((Map.Entry) bVar.next()).toString());
                if (bVar.hasNext()) {
                    sb2.append(", ");
                }
            }
        }
    }
}
