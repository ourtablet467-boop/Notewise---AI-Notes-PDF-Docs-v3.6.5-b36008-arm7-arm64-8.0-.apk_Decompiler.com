package u4;

import android.os.Bundle;
import com.huawei.hms.network.embedded.c4;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import na.ag;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f40824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f40825b;

    public a(int i11) {
        this.f40824a = i11;
        p40.a0.a();
        Bundle source = ag.a((o40.h[]) Arrays.copyOf(new o40.h[0], 0));
        Intrinsics.checkNotNullParameter(source, "source");
        this.f40825b = source;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj != null && Intrinsics.areEqual(a.class, obj.getClass()) && this.f40824a == ((a) obj).f40824a);
    }

    @Override // u4.b0
    public final int getActionId() {
        return this.f40824a;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        return this.f40825b;
    }

    public final int hashCode() {
        return 31 + this.f40824a;
    }

    public final String toString() {
        return k2.a.X(new StringBuilder("ActionOnlyNavDirections(actionId="), this.f40824a, c4.f11940l);
    }
}
