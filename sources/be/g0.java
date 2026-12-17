package be;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f2794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2795b;

    public g0(List list, String str) {
        this.f2794a = list;
        this.f2795b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r1) {
            g0 g0Var = (g0) ((r1) obj);
            String str = g0Var.f2795b;
            if (this.f2794a.equals(g0Var.f2794a)) {
                String str2 = this.f2795b;
                if (str2 == null) {
                    if (str == null) {
                        return true;
                    }
                } else if (str2.equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f2794a.hashCode() ^ 1000003) * 1000003;
        String str = this.f2795b;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FilesPayload{files=");
        sb2.append(this.f2794a);
        sb2.append(", orgId=");
        return a2.b.k(sb2, this.f2795b, "}");
    }
}
