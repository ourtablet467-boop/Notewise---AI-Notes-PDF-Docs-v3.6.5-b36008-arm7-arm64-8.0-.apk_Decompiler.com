package j10;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f24451a;

    public b() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            throw new NullPointerException("Null entries");
        }
        this.f24451a = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            return this.f24451a.equals(((b) obj).f24451a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f24451a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ArrayBasedTraceState{entries=" + this.f24451a + "}";
    }
}
