package kg;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {
    public static final c0 Companion = new c0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26307b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public /* synthetic */ d0(int i11, int i12, String str) {
        if (3 != (i11 & 3)) {
            e60.q0.g(i11, 3, b0.f26283a.getDescriptor());
            throw null;
        }
        this.f26306a = i12;
        this.f26307b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        if (this.f26306a == d0Var.f26306a && Intrinsics.areEqual(this.f26307b, d0Var.f26307b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f26307b.hashCode() + (Integer.hashCode(this.f26306a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessData(pid=");
        sb2.append(this.f26306a);
        sb2.append(", uuid=");
        return n2.q.k(sb2, this.f26307b, c4.f11940l);
    }

    public d0(int i11, String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.f26306a = i11;
        this.f26307b = uuid;
    }
}
