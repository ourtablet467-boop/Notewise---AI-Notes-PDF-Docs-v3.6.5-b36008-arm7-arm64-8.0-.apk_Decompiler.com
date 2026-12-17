package ay;

import cy.o3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o3 f1835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f1836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f f1837f;

    public f(String str, String str2, o3 o3Var) {
        this.f1836e = new ArrayList();
        this.f1832a = str;
        this.f1833b = str2;
        this.f1834c = 2;
        this.f1835d = o3Var;
    }

    public final ArrayList a(HashSet hashSet) {
        if (hashSet.contains(this)) {
            return new ArrayList();
        }
        hashSet.add(this);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f1836e;
        int size = arrayList2.size();
        int i11 = 0;
        while (true) {
            while (i11 < size) {
                Object obj = arrayList2.get(i11);
                i11++;
                f fVar = (f) obj;
                if (fVar.f1834c == 2) {
                    o3 o3Var = fVar.f1835d;
                    if (o3Var != null) {
                        arrayList.add(o3Var);
                    }
                } else {
                    arrayList.addAll(fVar.a(hashSet));
                }
            }
            return arrayList;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        return this.f1832a.equals(((f) obj).f1832a);
    }

    public final int hashCode() {
        return Objects.hash(this.f1832a);
    }

    public f(String str, String str2) {
        this.f1836e = new ArrayList();
        this.f1832a = str;
        this.f1833b = str2;
        this.f1834c = 1;
        this.f1835d = null;
    }
}
