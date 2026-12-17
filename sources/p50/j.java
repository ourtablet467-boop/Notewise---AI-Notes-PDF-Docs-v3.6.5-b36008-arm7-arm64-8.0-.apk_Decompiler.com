package p50;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f34326a;

    public j(Throwable th2) {
        this.f34326a = th2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return Intrinsics.areEqual(this.f34326a, ((j) obj).f34326a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th2 = this.f34326a;
        if (th2 != null) {
            return th2.hashCode();
        }
        return 0;
    }

    @Override // p50.k
    public final String toString() {
        return "Closed(" + this.f34326a + c4.f11940l;
    }
}
