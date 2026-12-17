package p6;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34356c;

    public f(String workSpecId, int i11, int i12) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        this.f34354a = workSpecId;
        this.f34355b = i11;
        this.f34356c = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (Intrinsics.areEqual(this.f34354a, fVar.f34354a) && this.f34355b == fVar.f34355b && this.f34356c == fVar.f34356c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f34356c) + n2.q.b(this.f34355b, this.f34354a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SystemIdInfo(workSpecId=");
        sb2.append(this.f34354a);
        sb2.append(", generation=");
        sb2.append(this.f34355b);
        sb2.append(", systemId=");
        return k2.a.X(sb2, this.f34356c, c4.f11940l);
    }
}
