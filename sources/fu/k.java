package fu;

import cy.p2;
import cy.t2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.stream.Stream;
import pu.a0;
import uc.b0;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements BiFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19491a;

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f19491a) {
            case 0:
                Stream streamSorted = ((List) obj2).stream().sorted(Comparator.comparingDouble(new e30.c(2)));
                int i11 = f1.f41183c;
                return (List) streamSorted.collect(b0.f41128a);
            case 1:
                hu.m mVar = (hu.m) obj2;
                return new hu.m(false, 0, 0, mVar.f22584e, mVar.f22585f);
            case 2:
                hu.m mVar2 = (hu.m) obj2;
                return new hu.m(false, 0, 0, mVar2.f22584e, mVar2.f22585f);
            case 3:
                hu.m mVar3 = (hu.m) obj2;
                return new hu.m(mVar3.f22581b, mVar3.f22582c, mVar3.f22583d, null, false);
            case 4:
                hu.m mVar4 = (hu.m) obj2;
                return new hu.m(mVar4.f22581b, mVar4.f22582c, mVar4.f22583d, null, false);
            case 5:
                ArrayList arrayList = new ArrayList((List) obj);
                arrayList.addAll((List) obj2);
                return arrayList;
            case 6:
                return Integer.valueOf(Integer.sum(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
            case 7:
                f1 f1Var = a0.f35662a;
                return Boolean.TRUE;
            case 8:
                p2 p2Var = (p2) obj;
                p2Var.s((t2) obj2);
                return p2Var;
            case 9:
                p2 p2Var2 = (p2) obj;
                p2Var2.t((t2) obj2);
                return p2Var2;
            case 10:
                oz.m mVar5 = (oz.m) obj;
                oz.m mVar6 = (oz.m) obj2;
                float f10 = mVar6.f33690b;
                float f11 = mVar6.f33691c;
                float f12 = mVar6.f33692d;
                float f13 = mVar6.f33693e;
                float f14 = mVar5.f33693e;
                float f15 = mVar5.f33691c;
                float f16 = mVar5.f33692d;
                float f17 = mVar5.f33690b;
                double d11 = mVar5.f33694f;
                if (Double.isNaN(d11) || Double.isInfinite(d11)) {
                    float fMin = Math.min(Math.min(f11, f13), Math.min(f15, f14));
                    float fMax = Math.max(Math.max(f11, f13), Math.max(f15, f14));
                    return new oz.m(mVar5.f33690b, f15 < f14 ? fMin : fMax, mVar5.f33692d, f15 < f14 ? fMax : fMin, mVar5.f33694f, mVar5.f33695g);
                }
                float fMin2 = Math.min(Math.min(f10, f12), Math.min(f17, f16));
                float fMax2 = Math.max(Math.max(f10, f12), Math.max(f17, f16));
                float f18 = f17 < f16 ? fMin2 : fMax2;
                float f19 = f17 < f16 ? fMax2 : fMin2;
                float f21 = mVar5.f33694f;
                float f22 = mVar5.f33695g;
                return new oz.m(f18, (f21 * f18) + f22, f19, (f21 * f19) + f22, f21, f22);
            default:
                ((Map) obj2).forEach(new bs.e(6));
                return null;
        }
    }
}
