package ie;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Iterable {
    public abstract boolean a(Object obj);

    public abstract Object b(we.h hVar);

    public abstract Comparator c();

    public abstract Object d();

    public abstract Object e();

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (c().equals(bVar.c()) && size() == bVar.size()) {
                    Iterator it = iterator();
                    Iterator it2 = bVar.iterator();
                    while (it.hasNext()) {
                        if (!((Map.Entry) it.next()).equals(it2.next())) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract int f(we.k kVar);

    public abstract b g(Object obj, Object obj2);

    public abstract Iterator h(Object obj);

    public final int hashCode() {
        int iHashCode = c().hashCode();
        Iterator it = iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    public abstract boolean isEmpty();

    public abstract b k(Object obj);

    public abstract int size();

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        Iterator it = iterator();
        boolean z5 = true;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (z5) {
                z5 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append("(");
            sb2.append(entry.getKey());
            sb2.append("=>");
            sb2.append(entry.getValue());
            sb2.append(")");
        }
        sb2.append("};");
        return sb2.toString();
    }
}
