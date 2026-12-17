package b10;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends g10.b implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Comparator f2063d = Comparator.comparing(new ap.e(25));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f2064e;

    static {
        a aVar;
        ArrayList arrayList = new ArrayList();
        if (arrayList.size() != 2 || arrayList.get(0) == null) {
            Object[] array = arrayList.toArray();
            for (int i11 = 0; i11 < array.length; i11 += 2) {
                g10.d dVar = (g10.d) array[i11];
                if (dVar != null && dVar.f19838b.isEmpty()) {
                    array[i11] = null;
                }
            }
            aVar = new a(array, f2063d);
        } else {
            aVar = new a(arrayList.toArray());
        }
        f2064e = aVar;
    }

    public final c c() {
        return new c(new ArrayList(Arrays.asList(this.f19834b)));
    }
}
