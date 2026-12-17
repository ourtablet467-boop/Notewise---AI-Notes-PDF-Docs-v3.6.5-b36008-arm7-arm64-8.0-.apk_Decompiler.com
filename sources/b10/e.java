package b10;

import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public interface e {
    static a a(g10.d dVar, Object obj) {
        return (dVar == null || dVar.f19838b.isEmpty() || obj == null) ? a.f2064e : new a(new Object[]{dVar, obj});
    }

    static a e(g10.d dVar, Object obj, g10.d dVar2, Boolean bool) {
        if (dVar != null) {
            String str = dVar.f19838b;
            if (!str.isEmpty() && obj != null) {
                if (dVar2 != null) {
                    String str2 = dVar2.f19838b;
                    if (!str2.isEmpty()) {
                        if (str.equals(str2)) {
                            return a(dVar2, bool);
                        }
                        return str.compareTo(str2) > 0 ? new a(new Object[]{dVar2, bool, dVar, obj}) : new a(new Object[]{dVar, obj, dVar2, bool});
                    }
                }
                return a(dVar, obj);
            }
        }
        return a(dVar2, bool);
    }

    void forEach(BiConsumer biConsumer);

    boolean isEmpty();

    int size();
}
