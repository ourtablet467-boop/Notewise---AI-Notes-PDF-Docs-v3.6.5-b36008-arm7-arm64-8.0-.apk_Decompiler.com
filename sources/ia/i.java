package ia;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i extends e implements Set {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f23245d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient h f23246c;

    public h e() {
        h hVarF = this.f23246c;
        if (hVarF == null) {
            hVarF = f();
            this.f23246c = hVarF;
        }
        return hVarF;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004e A[ADDED_TO_REGION, REMOVE] */
    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof i) || !(this instanceof l) || !(((i) obj) instanceof l) || obj.hashCode() == 0) {
                if (obj != this) {
                    if (obj instanceof Set) {
                        Set set = (Set) obj;
                        try {
                            if (size() != set.size() || !containsAll(set)) {
                            }
                        } catch (ClassCastException | NullPointerException unused) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public h f() {
        Object[] array = toArray(e.f23237b);
        f fVar = h.f23244c;
        return h.f(array, array.length);
    }
}
