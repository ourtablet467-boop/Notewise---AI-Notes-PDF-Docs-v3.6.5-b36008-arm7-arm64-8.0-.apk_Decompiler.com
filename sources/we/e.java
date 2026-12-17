package we;

import cf.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import la.y;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements Comparable, Iterable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f44200b;

    public e(List list) {
        this.f44200b = list;
    }

    public final e a(String str) {
        ArrayList arrayList = new ArrayList(this.f44200b);
        arrayList.add(str);
        return e(arrayList);
    }

    public final e b(e eVar) {
        ArrayList arrayList = new ArrayList(this.f44200b);
        arrayList.addAll(eVar.f44200b);
        return e(arrayList);
    }

    public abstract String c();

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final int compareTo(e eVar) {
        int size = this.f44200b.size();
        int size2 = eVar.f44200b.size();
        for (int i11 = 0; i11 < size && i11 < size2; i11++) {
            String strG = g(i11);
            String strG2 = eVar.g(i11);
            int iCompare = 1;
            boolean z5 = strG.startsWith("__id") && strG.endsWith("__");
            boolean z11 = strG2.startsWith("__id") && strG2.endsWith("__");
            if (z5 && !z11) {
                iCompare = -1;
            } else if (z5 || !z11) {
                iCompare = (z5 && z11) ? Long.compare(Long.parseLong(strG.substring(4, strG.length() - 2)), Long.parseLong(strG2.substring(4, strG2.length() - 2))) : w.e(strG, strG2);
            }
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(size, size2);
    }

    public abstract e e(List list);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && compareTo((e) obj) == 0;
    }

    public final String f() {
        return (String) a2.b.d(1, this.f44200b);
    }

    public final String g(int i11) {
        return (String) this.f44200b.get(i11);
    }

    public final boolean h(e eVar) {
        List list = this.f44200b;
        if (list.size() <= eVar.f44200b.size()) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (g(i11).equals(eVar.g(i11))) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f44200b.hashCode() + ((getClass().hashCode() + 37) * 37);
    }

    public final boolean isEmpty() {
        return this.f44200b.size() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f44200b.iterator();
    }

    public final e k() {
        List list = this.f44200b;
        int size = list.size();
        y.b(size >= 5, "Can't call popFirst with count > length() (%d > %d)", 5, Integer.valueOf(size));
        return new m(list.subList(5, size));
    }

    public final e l() {
        List list = this.f44200b;
        return e(list.subList(0, list.size() - 1));
    }

    public final String toString() {
        return c();
    }
}
