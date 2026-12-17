package bt;

import android.graphics.RectF;
import android.util.Range;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import uc.l0;
import uc.n0;
import uc.t3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3597b;

    public /* synthetic */ p(int i11) {
        this.f3597b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iBitCount;
        int iBitCount2;
        switch (this.f3597b) {
            case 0:
                es.c cVar = (es.c) obj2;
                float fWidth = cVar.f18246d.width();
                RectF rectF = cVar.f18246d;
                return Double.compare(rectF.height() * fWidth, rectF.height() * ((es.c) obj).f18246d.width());
            case 1:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 2:
                iBitCount = ((k2.t) obj2).f25630j;
                iBitCount2 = ((k2.t) obj).f25630j;
                break;
            case 3:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                int iIntValue = -1;
                if (num.intValue() != -1) {
                    if (num2.intValue() == -1) {
                        return 1;
                    }
                    iIntValue = num.intValue() - num2.intValue();
                } else if (num2.intValue() == -1) {
                    return 0;
                }
                return iIntValue;
            case 4:
                return Integer.compare(((e3.f) ((List) obj).get(0)).f17641g, ((e3.f) ((List) obj2).get(0)).f17641g);
            case 5:
                List list = (List) obj;
                List list2 = (List) obj2;
                int i11 = 9;
                return l0.g(e3.m.c((e3.m) Collections.max(list, new p(8)), (e3.m) Collections.max(list2, new p(8)))).a(list.size(), list2.size()).b((e3.m) Collections.max(list, new p(i11)), (e3.m) Collections.max(list2, new p(i11)), new p(i11)).f();
            case 6:
                return ((e3.e) Collections.max((List) obj)).compareTo((e3.e) Collections.max((List) obj2));
            case 7:
                return ((e3.j) ((List) obj).get(0)).compareTo((e3.j) ((List) obj2).get(0));
            case 8:
                return e3.m.c((e3.m) obj, (e3.m) obj2);
            case 9:
                e3.m mVar = (e3.m) obj;
                e3.m mVar2 = (e3.m) obj2;
                boolean z5 = mVar.f17663f;
                int i12 = mVar.k;
                t3 t3VarA = (z5 && mVar.f17666i) ? e3.n.f17683l : e3.n.f17683l.a();
                mVar.f17664g.getClass();
                n0 n0VarB = n0.f41261a.d(mVar.f17682z, mVar2.f17682z).b(Integer.valueOf(mVar.f17668l), Integer.valueOf(mVar2.f17668l), t3VarA);
                if (mVar.f17678v && mVar.f17680x) {
                    n0VarB = n0VarB.a(mVar.f17681y, mVar2.f17681y);
                }
                return n0VarB.d(mVar.f17679w, mVar2.f17679w).b(Integer.valueOf(i12), Integer.valueOf(mVar2.k), t3VarA).f();
            case 10:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 11:
                String name = ((File) obj).getName();
                int i13 = ee.b.f18061f;
                return name.substring(0, i13).compareTo(((File) obj2).getName().substring(0, i13));
            case 12:
                es.c cVar2 = (es.c) obj;
                es.c cVar3 = (es.c) obj2;
                int iCompare = Float.compare(cVar2.f18246d.width() * cVar2.f18246d.height(), cVar3.f18246d.width() * cVar3.f18246d.height());
                return iCompare != 0 ? iCompare : Integer.compare(cVar2.l(), cVar3.l());
            case 13:
                return Float.compare(((Float) obj).floatValue(), ((Float) obj2).floatValue());
            case 14:
                dt.e eVar = (dt.e) obj;
                dt.e eVar2 = (dt.e) obj2;
                return Double.compare(eVar2.f17049a.height() * eVar2.f17049a.width(), eVar.f17049a.height() * eVar.f17049a.width());
            case 15:
                return ((f3.q) obj).f18976a - ((f3.q) obj2).f18976a;
            case 16:
                return Float.compare(((f3.q) obj).f18978c, ((f3.q) obj2).f18978c);
            case 17:
                return Integer.compare(((h4.d) obj2).f21753b, ((h4.d) obj).f21753b);
            case 18:
                return Integer.compare(((Integer) ((Map.Entry) obj).getValue()).intValue(), ((Integer) ((Map.Entry) obj2).getValue()).intValue()) * (-1);
            case 19:
                return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
            case 20:
                return Integer.compare(((p4.d) obj).f34226a.f34229b, ((p4.d) obj2).f34226a.f34229b);
            case 21:
                return Long.compare(((p4.c) obj).f34223b, ((p4.c) obj2).f34223b);
            case 22:
                return ((wt.b) obj).f44542j.compareTo(((wt.b) obj2).f44542j);
            case 23:
                return Float.compare(((Float) ((Range) obj).getLower()).floatValue(), ((Float) ((Range) obj2).getLower()).floatValue());
            case 24:
                eo.f fVar = (eo.f) obj;
                eo.f fVar2 = (eo.f) obj2;
                px.b bVar = fVar.f18174b;
                px.b bVar2 = px.b.NOTE_WRITE_OPERATION_TYPE_CREATE_ACCESS;
                if (bVar.equals(bVar2)) {
                    return -1;
                }
                if (fVar2.f18174b.equals(bVar2)) {
                    return 1;
                }
                return Long.compare(fVar.f18177e, fVar2.f18177e);
            case 25:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i14 = 0; i14 < bArr.length; i14++) {
                    byte b11 = bArr[i14];
                    byte b12 = bArr2[i14];
                    if (b11 != b12) {
                        return b11 - b12;
                    }
                }
                return 0;
            case 26:
                iBitCount = Integer.bitCount(((Integer) obj2).intValue());
                iBitCount2 = Integer.bitCount(((Integer) obj).intValue());
                break;
            case 27:
                t4.c0 c0Var = (t4.c0) obj;
                t4.c0 c0Var2 = (t4.c0) obj2;
                int iCompare2 = Integer.compare(c0Var2.f39766b, c0Var.f39766b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompareTo = c0Var.f39767c.compareTo(c0Var2.f39767c);
                return iCompareTo != 0 ? iCompareTo : c0Var.f39768d.compareTo(c0Var2.f39768d);
            case 28:
                t4.c0 c0Var3 = (t4.c0) obj;
                t4.c0 c0Var4 = (t4.c0) obj2;
                int iCompare3 = Integer.compare(c0Var4.f39765a, c0Var3.f39765a);
                if (iCompare3 != 0) {
                    return iCompare3;
                }
                int iCompareTo2 = c0Var4.f39767c.compareTo(c0Var3.f39767c);
                return iCompareTo2 != 0 ? iCompareTo2 : c0Var4.f39768d.compareTo(c0Var3.f39768d);
            default:
                v2.b bVar3 = (v2.b) obj;
                v2.b bVar4 = (v2.b) obj2;
                int iCompare4 = Integer.compare(bVar3.f42056c, bVar4.f42056c);
                return iCompare4 != 0 ? iCompare4 : bVar3.f42055b.compareTo(bVar4.f42055b);
        }
        return iBitCount - iBitCount2;
    }
}
