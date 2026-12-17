package nu;

import android.graphics.RectF;
import java.util.List;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements BiFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f31008b;

    public /* synthetic */ b(int i11, List list) {
        this.f31007a = i11;
        this.f31008b = list;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        RectF rectF = (RectF) obj2;
        switch (this.f31007a) {
            case 0:
                RectF rectFD = pu.c.d(this.f31008b);
                if (rectF == null) {
                    return rectFD;
                }
                rectF.union(rectFD);
                return rectF;
            case 1:
                RectF rectFD2 = pu.c.d(this.f31008b);
                if (rectF == null) {
                    return rectFD2;
                }
                rectF.union(rectFD2);
                return rectF;
            case 2:
                List list = this.f31008b;
                if (rectF == null) {
                    return pu.c.d(list);
                }
                rectF.union(pu.c.d(list));
                return rectF;
            default:
                List list2 = this.f31008b;
                if (rectF == null) {
                    return pu.c.d(list2);
                }
                rectF.union(pu.c.d(list2));
                return rectF;
        }
    }
}
