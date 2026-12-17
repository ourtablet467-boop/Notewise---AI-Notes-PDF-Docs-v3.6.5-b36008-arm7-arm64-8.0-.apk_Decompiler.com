package p6;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f34343b;

    public c(String key, Long l11) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f34342a = key;
        this.f34343b = l11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Intrinsics.areEqual(this.f34342a, cVar.f34342a) && Intrinsics.areEqual(this.f34343b, cVar.f34343b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f34342a.hashCode() * 31;
        Long l11 = this.f34343b;
        return iHashCode + (l11 == null ? 0 : l11.hashCode());
    }

    public final String toString() {
        return "Preference(key=" + this.f34342a + ", value=" + this.f34343b + c4.f11940l;
    }
}
