package ev;

import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.function.BinaryOperator;
import uc.a2;
import uc.c1;
import uc.c2;
import uc.j1;
import uc.u3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o implements BinaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18567a;

    public /* synthetic */ o(int i11) {
        this.f18567a = i11;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f18567a) {
            case 0:
                return Double.valueOf(Double.sum(((Double) obj).doubleValue(), ((Double) obj2).doubleValue()));
            case 1:
                return Float.valueOf(Float.sum(((Float) obj).floatValue(), ((Float) obj2).floatValue()));
            case 2:
                j1 j1Var = (j1) obj;
                j1 j1Var2 = (j1) obj2;
                j1Var.getClass();
                j1Var2.getClass();
                j1Var.b(j1Var.f41224b + j1Var2.f41224b);
                System.arraycopy(j1Var2.f41223a, 0, j1Var.f41223a, j1Var.f41224b, j1Var2.f41224b);
                j1Var.f41224b += j1Var2.f41224b;
                return j1Var;
            case 3:
                a2 a2Var = (a2) obj;
                a2Var.getClass();
                ArrayList arrayList = ((a2) obj2).f41115a;
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj3 = arrayList.get(i11);
                    i11++;
                    u3 u3Var = (u3) obj3;
                    tc.b.d(u3Var, "range must not be empty, but was %s", !u3Var.f41332b.equals(u3Var.f41333c));
                    a2Var.f41115a.add(u3Var);
                }
                return a2Var;
            case 4:
                c1 c1Var = (c1) obj;
                c1 c1Var2 = (c1) obj2;
                c1Var.getClass();
                c1Var2.getClass();
                c1Var.e(c1Var2.f41140a, c1Var2.f41141b);
                return c1Var;
            case 5:
                return ((c2) obj).g((c2) obj2);
            case 6:
                return Integer.valueOf(Integer.sum(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
            case 7:
                RectF rectF = (RectF) obj;
                rectF.union((RectF) obj2);
                return rectF;
            case 8:
                return Long.valueOf(Long.sum(((Long) obj).longValue(), ((Long) obj2).longValue()));
            case 9:
                return xt.c.c((String) obj, (String) obj2);
            case 10:
                return (Integer) obj;
            default:
                Path path = (Path) obj;
                path.op(path, (Path) obj2, Path.Op.UNION);
                return path;
        }
    }
}
