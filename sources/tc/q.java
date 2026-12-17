package tc;

import com.huawei.hms.network.embedded.c4;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q implements p, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f40217b;

    public q(List list) {
        this.f40217b = list;
    }

    @Override // tc.p
    public final boolean apply(Object obj) {
        int i11 = 0;
        while (true) {
            List list = this.f40217b;
            if (i11 >= list.size()) {
                return true;
            }
            if (!((p) list.get(i11)).apply(obj)) {
                return false;
            }
            i11++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f40217b.equals(((q) obj).f40217b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f40217b.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Predicates.and(");
        Iterator it = this.f40217b.iterator();
        boolean z5 = true;
        while (true) {
            boolean z11 = z5;
            if (!it.hasNext()) {
                sb2.append(c4.f11940l);
                return sb2.toString();
            }
            Object next = it.next();
            if (!z11) {
                sb2.append(',');
            }
            sb2.append(next);
            z5 = false;
        }
    }
}
