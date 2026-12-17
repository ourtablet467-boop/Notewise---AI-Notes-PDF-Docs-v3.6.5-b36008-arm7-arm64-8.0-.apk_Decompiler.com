package kg;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f26343d;

    public g0(String processName, int i11, int i12, boolean z5) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        this.f26340a = processName;
        this.f26341b = i11;
        this.f26342c = i12;
        this.f26343d = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        if (Intrinsics.areEqual(this.f26340a, g0Var.f26340a) && this.f26341b == g0Var.f26341b && this.f26342c == g0Var.f26342c && this.f26343d == g0Var.f26343d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f26343d) + n2.q.b(this.f26342c, n2.q.b(this.f26341b, this.f26340a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessDetails(processName=");
        sb2.append(this.f26340a);
        sb2.append(", pid=");
        sb2.append(this.f26341b);
        sb2.append(", importance=");
        sb2.append(this.f26342c);
        sb2.append(", isDefaultProcess=");
        return a2.b.l(sb2, this.f26343d, c4.f11940l);
    }
}
