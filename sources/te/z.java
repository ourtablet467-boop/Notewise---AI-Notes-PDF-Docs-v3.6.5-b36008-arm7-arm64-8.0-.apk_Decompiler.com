package te;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import tg.l2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f40347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f40348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f40349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final we.m f40350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f40351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f40352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f40353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f40354h;

    public z(we.m mVar, String str, List list, List list2, long j11, c cVar, c cVar2) {
        this.f40350d = mVar;
        this.f40351e = str;
        this.f40348b = list2;
        this.f40349c = list;
        this.f40352f = j11;
        this.f40353g = cVar;
        this.f40354h = cVar2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00e6 A[LOOP:1: B:4:0x0017->B:48:0x00e6, LOOP_END] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Pair a(we.d dVar, c cVar) {
        boolean z5;
        l2 l2Var = we.r.f44237d;
        we.j jVar = dVar.f44198b;
        ArrayList arrayListC = c(jVar);
        int size = arrayListC.size();
        int i11 = 0;
        boolean z11 = true;
        int i12 = 0;
        while (true) {
            while (true) {
                if (i12 >= size) {
                    if (cVar != null) {
                        boolean z12 = cVar.f40269a;
                        while (true) {
                            List list = this.f40348b;
                            if (i11 >= list.size()) {
                                break;
                            }
                            if (((p) list.get(i11)).f40317b.equals(jVar)) {
                                l2 l2Var2 = (l2) cVar.f40270b.get(i11);
                                if (we.r.t(l2Var, z11, l2Var2, z12) < 0) {
                                    l2Var = l2Var2;
                                    z11 = z12;
                                }
                            } else {
                                i11++;
                            }
                        }
                    }
                    return new Pair(l2Var, Boolean.valueOf(z11));
                }
                Object obj = arrayListC.get(i12);
                i12++;
                i iVar = (i) obj;
                l2 l2Var3 = we.r.f44237d;
                h hVar = iVar.f40303a;
                l2 value = iVar.f40304b;
                int iOrdinal = hVar.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    int iL = value.L();
                    switch (iL == 0 ? -1 : we.q.f44233a[z.d.e(iL)]) {
                        case 1:
                            value = we.r.f44236c;
                            break;
                        case 2:
                            value = we.r.f44242i;
                            break;
                        case 3:
                        case 4:
                            value = we.r.f44243j;
                            break;
                        case 5:
                            value = we.r.k;
                            break;
                        case 6:
                            value = we.r.f44244l;
                            break;
                        case 7:
                            value = we.r.f44245m;
                            break;
                        case 8:
                            value = we.r.f44246n;
                            break;
                        case 9:
                            value = we.r.f44247o;
                            break;
                        case 10:
                            value = we.r.f44248p;
                            break;
                        case 11:
                            value = !we.r.s(value) ? we.r.f44249q : we.r.f44241h;
                            break;
                        default:
                            throw new IllegalArgumentException("Unknown value type: ".concat(s.f.x(value.L())));
                    }
                } else if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        if (iOrdinal == 4) {
                            l2Var3 = value;
                            z5 = false;
                        } else if (iOrdinal != 5 && iOrdinal != 8) {
                        }
                        if (we.r.t(l2Var, z11, l2Var3, z5) < 0) {
                            z11 = z5;
                            l2Var = l2Var3;
                        }
                    }
                    z5 = true;
                    if (we.r.t(l2Var, z11, l2Var3, z5) < 0) {
                        z11 = z5;
                        l2Var = l2Var3;
                    }
                }
                l2Var3 = value;
                z5 = true;
                if (we.r.t(l2Var, z11, l2Var3, z5) < 0) {
                    z11 = z5;
                    l2Var = l2Var3;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e1 A[LOOP:1: B:4:0x0017->B:48:0x00e1, LOOP_END] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final Pair b(we.d dVar, c cVar) {
        boolean z5;
        l2 l2Var = we.r.f44239f;
        we.j jVar = dVar.f44198b;
        ArrayList arrayListC = c(jVar);
        int size = arrayListC.size();
        int i11 = 0;
        boolean z11 = true;
        int i12 = 0;
        while (true) {
            while (true) {
                if (i12 >= size) {
                    if (cVar != null) {
                        boolean z12 = cVar.f40269a;
                        while (true) {
                            List list = this.f40348b;
                            if (i11 >= list.size()) {
                                break;
                            }
                            if (((p) list.get(i11)).f40317b.equals(jVar)) {
                                l2 l2Var2 = (l2) cVar.f40270b.get(i11);
                                if (we.r.x(l2Var, z11, l2Var2, z12) > 0) {
                                    l2Var = l2Var2;
                                    z11 = z12;
                                }
                            } else {
                                i11++;
                            }
                        }
                    }
                    return new Pair(l2Var, Boolean.valueOf(z11));
                }
                Object obj = arrayListC.get(i12);
                i12++;
                i iVar = (i) obj;
                l2 l2Var3 = we.r.f44239f;
                h hVar = iVar.f40303a;
                l2 value = iVar.f40304b;
                int iOrdinal = hVar.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1 || iOrdinal == 2) {
                        l2Var3 = value;
                    } else if (iOrdinal != 3) {
                        if (iOrdinal == 4 || iOrdinal == 5) {
                            Intrinsics.checkNotNullParameter(value, "value");
                            int iL = value.L();
                            switch (iL == 0 ? -1 : we.q.f44233a[z.d.e(iL)]) {
                                case 1:
                                    l2Var3 = we.r.f44242i;
                                    break;
                                case 2:
                                    l2Var3 = we.r.f44243j;
                                    break;
                                case 3:
                                case 4:
                                    l2Var3 = we.r.k;
                                    break;
                                case 5:
                                    l2Var3 = we.r.f44244l;
                                    break;
                                case 6:
                                    l2Var3 = we.r.f44245m;
                                    break;
                                case 7:
                                    l2Var3 = we.r.f44246n;
                                    break;
                                case 8:
                                    l2Var3 = we.r.f44247o;
                                    break;
                                case 9:
                                    l2Var3 = we.r.f44248p;
                                    break;
                                case 10:
                                    l2Var3 = we.r.f44241h;
                                    break;
                                case 11:
                                    if (we.r.s(value)) {
                                        l2Var3 = we.r.f44249q;
                                    }
                                    break;
                                default:
                                    throw new IllegalArgumentException("Unknown value type: ".concat(s.f.x(value.L())));
                            }
                        } else if (iOrdinal == 8) {
                            l2Var3 = value;
                        }
                    }
                    z5 = true;
                    if (we.r.x(l2Var, z11, l2Var3, z5) > 0) {
                        z11 = z5;
                        l2Var = l2Var3;
                    }
                } else {
                    l2Var3 = value;
                }
                z5 = false;
                if (we.r.x(l2Var, z11, l2Var3, z5) > 0) {
                    z11 = z5;
                    l2Var = l2Var3;
                }
            }
        }
    }

    public final ArrayList c(we.j jVar) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            for (j jVar2 : this.f40349c) {
                if (jVar2 instanceof i) {
                    i iVar = (i) jVar2;
                    if (iVar.f40305c.equals(jVar)) {
                        arrayList.add(iVar);
                    }
                }
            }
            return arrayList;
        }
    }

    public final boolean d() {
        return we.h.f(this.f40350d) && this.f40351e == null && this.f40349c.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0087  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:43:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x009b  */
    /* JADX WARN: Code duplicated, block: B:51:0x009e  */
    public final boolean equals(Object obj) {
        c cVar;
        c cVar2;
        if (this == obj) {
            return true;
        }
        if (obj != null && z.class == obj.getClass()) {
            z zVar = (z) obj;
            c cVar3 = zVar.f40354h;
            c cVar4 = zVar.f40353g;
            String str = zVar.f40351e;
            String str2 = this.f40351e;
            if (str2 != null) {
                if (!str2.equals(str)) {
                    return false;
                }
                if (this.f40352f != zVar.f40352f && this.f40348b.equals(zVar.f40348b) && this.f40349c.equals(zVar.f40349c) && this.f40350d.equals(zVar.f40350d)) {
                    cVar = this.f40353g;
                    if (cVar != null) {
                        if (!cVar.equals(cVar4)) {
                            return false;
                        }
                        cVar2 = this.f40354h;
                        if (cVar2 != null) {
                            return cVar2.equals(cVar3);
                        }
                        if (cVar3 == null) {
                            return true;
                        }
                    } else {
                        if (cVar4 != null) {
                            return false;
                        }
                        cVar2 = this.f40354h;
                        if (cVar2 != null) {
                            return cVar2.equals(cVar3);
                        }
                        if (cVar3 == null) {
                            return true;
                        }
                    }
                }
                return false;
            }
            if (str != null) {
                return false;
            }
            if (this.f40352f != zVar.f40352f) {
                return false;
            }
            cVar = this.f40353g;
            if (cVar != null) {
                if (!cVar.equals(cVar4)) {
                    return false;
                }
                cVar2 = this.f40354h;
                if (cVar2 != null) {
                    return cVar2.equals(cVar3);
                }
                if (cVar3 == null) {
                    return true;
                }
            } else {
                if (cVar4 != null) {
                    return false;
                }
                cVar2 = this.f40354h;
                if (cVar2 != null) {
                    return cVar2.equals(cVar3);
                }
                if (cVar3 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f40348b.hashCode() * 31;
        int iHashCode2 = 0;
        String str = this.f40351e;
        int iHashCode3 = (this.f40350d.hashCode() + ((this.f40349c.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31;
        long j11 = this.f40352f;
        int i11 = (iHashCode3 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        c cVar = this.f40353g;
        int iHashCode4 = (i11 + (cVar != null ? cVar.hashCode() : 0)) * 31;
        c cVar2 = this.f40354h;
        if (cVar2 != null) {
            iHashCode2 = cVar2.hashCode();
        }
        return iHashCode4 + iHashCode2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Query(");
        sb2.append(this.f40350d.c());
        String str = this.f40351e;
        if (str != null) {
            sb2.append(" collectionGroup=");
            sb2.append(str);
        }
        List list = this.f40349c;
        if (!list.isEmpty()) {
            sb2.append(" where ");
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (i11 > 0) {
                    sb2.append(" and ");
                }
                sb2.append(list.get(i11));
            }
        }
        List list2 = this.f40348b;
        if (!list2.isEmpty()) {
            sb2.append(" order by ");
            for (int i12 = 0; i12 < list2.size(); i12++) {
                if (i12 > 0) {
                    sb2.append(", ");
                }
                sb2.append(list2.get(i12));
            }
        }
        sb2.append(")");
        return sb2.toString();
    }
}
