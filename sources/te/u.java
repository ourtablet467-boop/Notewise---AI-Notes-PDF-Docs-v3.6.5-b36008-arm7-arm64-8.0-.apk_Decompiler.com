package te;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f40341a;

    public u(r query) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.f40341a = query;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof u) && Intrinsics.areEqual(this.f40341a, ((u) obj).f40341a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f40341a.hashCode();
    }

    @Override // te.v
    public final String toString() {
        return "QueryWrapper(query=" + this.f40341a + c4.f11940l;
    }
}
