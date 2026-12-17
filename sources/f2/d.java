package f2;

import j3.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;
import la.q8;
import oa.vc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f18909a;

    public d(int i11) {
        switch (i11) {
            case 1:
                this.f18909a = new LinkedHashMap();
                break;
            case 2:
                this.f18909a = new LinkedHashMap();
                break;
            default:
                this.f18909a = new LinkedHashMap();
                break;
        }
    }

    public void a(i iVar) {
        long[] jArr = iVar.f24615e;
        if (jArr.length > 0) {
            Long lValueOf = Long.valueOf(jArr[0]);
            LinkedHashMap linkedHashMap = this.f18909a;
            if (!linkedHashMap.containsKey(lValueOf)) {
                linkedHashMap.put(Long.valueOf(iVar.f24615e[0]), iVar);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void b(i50.c clazz, d50.a initializer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        LinkedHashMap linkedHashMap = this.f18909a;
        if (!linkedHashMap.containsKey(clazz)) {
            linkedHashMap.put(clazz, new f(clazz, initializer));
            return;
        }
        throw new IllegalArgumentException(("A `initializer` with the same `clazz` has already been added: " + q8.a(clazz) + '.').toString());
    }

    public void c(k5.a migration) {
        Intrinsics.checkNotNullParameter(migration, "migration");
        int i11 = migration.f25816a;
        int i12 = migration.f25817b;
        Integer numValueOf = Integer.valueOf(i11);
        LinkedHashMap linkedHashMap = this.f18909a;
        Object treeMap = linkedHashMap.get(numValueOf);
        if (treeMap == null) {
            treeMap = new TreeMap();
            linkedHashMap.put(numValueOf, treeMap);
        }
        TreeMap treeMap2 = (TreeMap) treeMap;
        if (treeMap2.containsKey(Integer.valueOf(i12))) {
            Objects.toString(treeMap2.get(Integer.valueOf(i12)));
            migration.toString();
        }
        treeMap2.put(Integer.valueOf(i12), migration);
    }

    public a00.d d() {
        Collection initializers = this.f18909a.values();
        Intrinsics.checkNotNullParameter(initializers, "initializers");
        f[] fVarArr = (f[]) initializers.toArray(new f[0]);
        return new a00.d((f[]) Arrays.copyOf(fVarArr, fVarArr.length));
    }

    public i e() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (i iVar : this.f18909a.values()) {
            arrayList.add(iVar.f24612b);
            arrayList2.add(iVar.f24613c);
            arrayList3.add(iVar.f24614d);
            arrayList4.add(iVar.f24615e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long length = 0;
        for (int[] iArr2 : iArr) {
            length += (long) iArr2.length;
        }
        int i11 = (int) length;
        tc.b.c(length, "the total number of elements (%s) in the arrays must fit in an int", length == ((long) i11));
        int[] iArr3 = new int[i11];
        int length2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, length2, iArr4.length);
            length2 += iArr4.length;
        }
        return new i(iArr3, vc.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), vc.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), vc.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }
}
