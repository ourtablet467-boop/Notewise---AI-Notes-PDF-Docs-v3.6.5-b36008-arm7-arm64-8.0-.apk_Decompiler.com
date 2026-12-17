package p40;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f34281b;

    public w(int i11, Object obj) {
        this.f34280a = i11;
        this.f34281b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f34280a == wVar.f34280a && Intrinsics.areEqual(this.f34281b, wVar.f34281b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f34280a) * 31;
        Object obj = this.f34281b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f34280a + ", value=" + this.f34281b + c4.f11940l;
    }
}
