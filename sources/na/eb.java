package na;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;
import rs.tYZV.rDwfgPvJwavdOj;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eb {
    public static final boolean b(h5.c cVar, int i11, int i12) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        if (i11 > i12 && cVar.f21856l) {
            return false;
        }
        Set set = cVar.f21857m;
        return cVar.k && (set == null || !set.contains(Integer.valueOf(i11)));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0021  */
    /* JADX WARN: Code duplicated, block: B:19:0x002f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0031  */
    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093 A[EDGE_INSN: B:45:0x0093->B:41:0x0093 BREAK  A[LOOP:0: B:11:0x0017->B:49:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0074 A[SYNTHETIC] */
    public static final List a(f2.d dVar, int i11, int i12) {
        TreeMap treeMap;
        o40.h hVar;
        Iterator it;
        boolean z5;
        int iIntValue;
        TreeMap treeMap2;
        Intrinsics.checkNotNullParameter(dVar, rDwfgPvJwavdOj.NzbiCc);
        if (i11 == i12) {
            return p40.s.f34277b;
        }
        boolean z11 = i12 > i11;
        ArrayList arrayList = new ArrayList();
        do {
            if (!z11) {
                if (i11 <= i12) {
                    return arrayList;
                }
                if (z11) {
                    treeMap2 = (TreeMap) dVar.f18909a.get(Integer.valueOf(i11));
                    if (treeMap2 == null) {
                        hVar = null;
                    } else {
                        hVar = new o40.h(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) dVar.f18909a.get(Integer.valueOf(i11));
                    if (treeMap == null) {
                        hVar = null;
                    } else {
                        hVar = new o40.h(treeMap, treeMap.keySet());
                    }
                }
                if (hVar == null) {
                    Map map = (Map) hVar.f31491b;
                    it = ((Iterable) hVar.f31492c).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z5 = false;
                            break;
                            break;
                        }
                        iIntValue = ((Number) it.next()).intValue();
                        if (!z11) {
                            if (i11 + 1 <= iIntValue) {
                                continue;
                            }
                        } else if (i12 <= iIntValue) {
                            continue;
                        }
                    }
                } else {
                    break;
                    break;
                }
            } else {
                if (i11 >= i12) {
                    return arrayList;
                }
                if (z11) {
                    treeMap2 = (TreeMap) dVar.f18909a.get(Integer.valueOf(i11));
                    if (treeMap2 == null) {
                        hVar = null;
                    } else {
                        hVar = new o40.h(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) dVar.f18909a.get(Integer.valueOf(i11));
                    if (treeMap == null) {
                        hVar = null;
                    } else {
                        hVar = new o40.h(treeMap, treeMap.keySet());
                    }
                }
                if (hVar == null) {
                    Map map2 = (Map) hVar.f31491b;
                    it = ((Iterable) hVar.f31492c).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z5 = false;
                            break;
                        }
                        iIntValue = ((Number) it.next()).intValue();
                        if (!z11) {
                            if (i12 <= iIntValue && iIntValue < i11) {
                                Object obj = map2.get(Integer.valueOf(iIntValue));
                                Intrinsics.checkNotNull(obj);
                                arrayList.add(obj);
                                z5 = true;
                                i11 = iIntValue;
                                break;
                                break;
                            }
                        } else if (i11 + 1 <= iIntValue && iIntValue <= i12) {
                            Object obj2 = map2.get(Integer.valueOf(iIntValue));
                            Intrinsics.checkNotNull(obj2);
                            arrayList.add(obj2);
                            z5 = true;
                            i11 = iIntValue;
                            break;
                        }
                    }
                } else {
                    break;
                }
            }
        } while (z5);
        return null;
    }
}
