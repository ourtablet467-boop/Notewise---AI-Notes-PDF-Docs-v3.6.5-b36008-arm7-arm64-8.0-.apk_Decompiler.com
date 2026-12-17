package re;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f38138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final te.h f38139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f38140c;

    public u(p pVar, te.h hVar, Object obj) {
        this.f38138a = pVar;
        this.f38139b = hVar;
        this.f38140c = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u.class == obj.getClass()) {
            u uVar = (u) obj;
            if (this.f38139b == uVar.f38139b && Objects.equals(this.f38138a, uVar.f38138a) && Objects.equals(this.f38140c, uVar.f38140c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        p pVar = this.f38138a;
        int iHashCode2 = (pVar != null ? pVar.f38135a.hashCode() : 0) * 31;
        te.h hVar = this.f38139b;
        int iHashCode3 = (iHashCode2 + (hVar != null ? hVar.hashCode() : 0)) * 31;
        Object obj = this.f38140c;
        if (obj != null) {
            iHashCode = obj.hashCode();
        }
        return iHashCode3 + iHashCode;
    }
}
