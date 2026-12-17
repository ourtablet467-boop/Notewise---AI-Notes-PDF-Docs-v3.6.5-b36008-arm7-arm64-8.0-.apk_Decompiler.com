package uc;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class x4 extends s4 implements Set {
    @Override // uc.s4
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Set b() {
        return (Set) ((Collection) this.f41343b);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean equals(Object obj) {
        boolean zEquals;
        if (obj == this) {
            return true;
        }
        synchronized (this.f41344c) {
            zEquals = b().equals(obj);
        }
        return zEquals;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int iHashCode;
        synchronized (this.f41344c) {
            iHashCode = b().hashCode();
        }
        return iHashCode;
    }
}
