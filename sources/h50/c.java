package h50;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends a {
    static {
        new c((char) 1, (char) 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (isEmpty() && ((c) obj).isEmpty()) {
            return true;
        }
        c cVar = (c) obj;
        return this.f22027b == cVar.f22027b && this.f22028c == cVar.f22028c;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f22027b * 31) + this.f22028c;
    }

    public final boolean isEmpty() {
        return Intrinsics.compare((int) this.f22027b, (int) this.f22028c) > 0;
    }

    public final String toString() {
        return this.f22027b + ".." + this.f22028c;
    }
}
