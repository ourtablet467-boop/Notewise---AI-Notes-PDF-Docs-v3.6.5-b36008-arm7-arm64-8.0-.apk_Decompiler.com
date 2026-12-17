package d9;

import android.util.SparseArray;
import java.util.HashMap;
import n2.q;
import q8.d;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseArray f16663a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f16664b;

    static {
        HashMap map = new HashMap();
        f16664b = map;
        map.put(d.f36681b, 0);
        map.put(d.f36682c, 1);
        map.put(d.f36683d, 2);
        for (d dVar : map.keySet()) {
            f16663a.append(((Integer) f16664b.get(dVar)).intValue(), dVar);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int a(d dVar) {
        Integer num = (Integer) f16664b.get(dVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + dVar);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static d b(int i11) {
        d dVar = (d) f16663a.get(i11);
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException(q.g(i11, "Unknown Priority for value "));
    }
}
