package u4;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import na.cc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f40855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h0 f40856b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f40857c = null;

    public h(int i11) {
        this.f40855a = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f40855a == hVar.f40855a && Intrinsics.areEqual(this.f40856b, hVar.f40856b)) {
            Bundle source = this.f40857c;
            Bundle other = hVar.f40857c;
            if (Intrinsics.areEqual(source, other)) {
                return true;
            }
            if (source != null && other != null) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(other, "other");
                if (cc.a(source, other)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f40855a) * 31;
        h0 h0Var = this.f40856b;
        int iHashCode2 = iHashCode + (h0Var != null ? h0Var.hashCode() : 0);
        Bundle source = this.f40857c;
        if (source == null) {
            return iHashCode2;
        }
        Intrinsics.checkNotNullParameter(source, "source");
        return cc.b(source) + (iHashCode2 * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        s.f.v(h.class, sb2, "(0x");
        sb2.append(Integer.toHexString(this.f40855a));
        sb2.append(")");
        if (this.f40856b != null) {
            sb2.append(" navOptions=");
            sb2.append(this.f40856b);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
