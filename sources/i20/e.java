package i20;

import android.graphics.RectF;
import fu.k;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f22917b;

    public /* synthetic */ e(int i11, HashMap map) {
        this.f22916a = i11;
        this.f22917b = map;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        String str = (String) obj;
        switch (this.f22916a) {
            case 0:
                this.f22917b.put(str, Collections.singletonList((String) obj2));
                break;
            case 1:
                this.f22917b.merge(str, Collections.singletonList((String) obj2), new k(5));
                break;
            case 2:
                this.f22917b.compute(str, new nu.b(0, (List) obj2));
                break;
            case 3:
                this.f22917b.compute(str, new nu.b(1, (List) obj2));
                break;
            case 4:
                RectF rectF = (RectF) obj2;
                RectF rectF2 = new RectF(rectF);
                HashMap map = this.f22917b;
                RectF rectF3 = (RectF) map.getOrDefault(str, rectF2);
                rectF3.getClass();
                rectF3.union(rectF);
                map.put(str, rectF3);
                break;
            default:
                RectF rectF4 = (RectF) obj2;
                RectF rectF5 = new RectF(rectF4);
                HashMap map2 = this.f22917b;
                map2.putIfAbsent(str, rectF5);
                RectF rectF6 = (RectF) map2.get(str);
                rectF6.getClass();
                rectF6.union(rectF4);
                break;
        }
    }
}
