package pi;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private final Long rywDelay;
    private final String rywToken;

    public b(String rywToken, Long l11) {
        Intrinsics.checkNotNullParameter(rywToken, "rywToken");
        this.rywToken = rywToken;
        this.rywDelay = l11;
    }

    public static /* synthetic */ b copy$default(b bVar, String str, Long l11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = bVar.rywToken;
        }
        if ((i11 & 2) != 0) {
            l11 = bVar.rywDelay;
        }
        return bVar.copy(str, l11);
    }

    public final String component1() {
        return this.rywToken;
    }

    public final Long component2() {
        return this.rywDelay;
    }

    public final b copy(String rywToken, Long l11) {
        Intrinsics.checkNotNullParameter(rywToken, "rywToken");
        return new b(rywToken, l11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.areEqual(this.rywToken, bVar.rywToken) && Intrinsics.areEqual(this.rywDelay, bVar.rywDelay)) {
            return true;
        }
        return false;
    }

    public final Long getRywDelay() {
        return this.rywDelay;
    }

    public final String getRywToken() {
        return this.rywToken;
    }

    public int hashCode() {
        int iHashCode = this.rywToken.hashCode() * 31;
        Long l11 = this.rywDelay;
        return iHashCode + (l11 == null ? 0 : l11.hashCode());
    }

    public String toString() {
        return "RywData(rywToken=" + this.rywToken + ", rywDelay=" + this.rywDelay + c4.f11940l;
    }
}
