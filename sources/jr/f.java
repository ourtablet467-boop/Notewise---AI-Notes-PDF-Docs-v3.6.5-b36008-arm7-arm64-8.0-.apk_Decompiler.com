package jr;

import android.graphics.PointF;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashMap f25273c;

    public /* synthetic */ f(int i11, HashMap map) {
        this.f25272b = i11;
        this.f25273c = map;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f25272b) {
            case 0:
                String userId = ((rn.d) obj).p().getUserId();
                HashMap map = this.f25273c;
                PointF pointF = (PointF) map.get(userId);
                pointF.getClass();
                float f10 = pointF.y;
                PointF pointF2 = (PointF) map.get(((rn.d) obj2).p().getUserId());
                pointF2.getClass();
                return Float.compare(f10, pointF2.y);
            case 1:
                co.g gVar = (co.g) obj;
                co.g gVar2 = (co.g) obj2;
                String strI = gVar.i();
                HashMap map2 = this.f25273c;
                Integer num = (Integer) map2.get(strI);
                Integer num2 = (Integer) map2.get(gVar2.i());
                return (num == null || num2 == null) ? Long.compare(gVar2.n(), gVar.n()) : num.compareTo(num2);
            default:
                co.g gVar3 = (co.g) obj;
                co.g gVar4 = (co.g) obj2;
                String strI2 = gVar3.i();
                HashMap map3 = this.f25273c;
                Integer num3 = (Integer) map3.get(strI2);
                Integer num4 = (Integer) map3.get(gVar4.i());
                return (num3 == null || num4 == null) ? Long.compare(gVar4.n(), gVar3.n()) : num3.compareTo(num4);
        }
    }
}
