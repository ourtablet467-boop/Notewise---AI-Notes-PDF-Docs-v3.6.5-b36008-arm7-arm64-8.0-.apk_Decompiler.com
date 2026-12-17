package nu;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements BiFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wt.b f31033b;

    public /* synthetic */ f(wt.b bVar, int i11) {
        this.f31032a = i11;
        this.f31033b = bVar;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f31032a) {
            case 0:
                List list = (List) obj2;
                wt.b bVar = this.f31033b;
                if (list != null) {
                    list.add(bVar);
                    return list;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(bVar);
                return arrayList;
            default:
                LinkedList linkedList = (LinkedList) obj2;
                linkedList.remove(this.f31033b);
                return linkedList;
        }
    }
}
