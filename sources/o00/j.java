package o00;

import java.net.SocketAddress;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f31273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31274b;

    public j(f00.t tVar) {
        tc.b.k(tVar, "eag");
        List list = tVar.f18884a;
        this.f31273a = new String[list.size()];
        Iterator it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            this.f31273a[i11] = ((SocketAddress) it.next()).toString();
            i11++;
        }
        Arrays.sort(this.f31273a);
        this.f31274b = Arrays.hashCode(this.f31273a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (jVar.f31274b == this.f31274b) {
            String[] strArr = jVar.f31273a;
            int length = strArr.length;
            String[] strArr2 = this.f31273a;
            if (length == strArr2.length) {
                return Arrays.equals(strArr, strArr2);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f31274b;
    }

    public final String toString() {
        return Arrays.toString(this.f31273a);
    }
}
