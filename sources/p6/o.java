package p6;

import com.huawei.hms.network.embedded.c4;
import h6.i0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f34373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i0 f34374b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (Intrinsics.areEqual(this.f34373a, oVar.f34373a) && this.f34374b == oVar.f34374b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f34374b.hashCode() + (this.f34373a.hashCode() * 31);
    }

    public final String toString() {
        return "IdAndState(id=" + this.f34373a + ", state=" + this.f34374b + c4.f11940l;
    }
}
