package pa;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class ze {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ye f35286a;

    public /* synthetic */ ze(ja.i iVar) {
        this.f35286a = (ye) iVar.f24945c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ze) {
            return p9.e0.k(this.f35286a, ((ze) obj).f35286a) && p9.e0.k(null, null) && p9.e0.k(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f35286a, null, null});
    }
}
