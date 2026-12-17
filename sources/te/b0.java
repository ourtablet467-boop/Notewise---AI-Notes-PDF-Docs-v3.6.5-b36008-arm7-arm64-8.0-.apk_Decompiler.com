package te;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;
import oa.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f40268a;

    public b0(z target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.f40268a = target;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof b0) && Intrinsics.areEqual(this.f40268a, ((b0) obj).f40268a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f40268a.hashCode();
    }

    public final String toString() {
        return "TargetWrapper(target=" + this.f40268a + c4.f11940l;
    }
}
