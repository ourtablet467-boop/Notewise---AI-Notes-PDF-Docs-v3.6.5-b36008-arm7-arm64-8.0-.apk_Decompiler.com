package lg;

import com.huawei.hms.network.embedded.c4;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import yd.j;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CountDownLatch f27696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f27697b;

    public a(CountDownLatch latch) {
        Intrinsics.checkNotNullParameter(latch, "latch");
        this.f27696a = latch;
        this.f27697b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.areEqual(this.f27696a, aVar.f27696a) && Intrinsics.areEqual(this.f27697b, aVar.f27697b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f27696a.hashCode() * 31;
        j jVar = this.f27697b;
        return iHashCode + (jVar == null ? 0 : jVar.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.f27696a + ", subscriber=" + this.f27697b + c4.f11940l;
    }
}
