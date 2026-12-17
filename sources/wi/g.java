package wi;

import com.huawei.hms.network.embedded.c4;
import f60.y;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p40.s;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public static final a Companion = new a(null);
    private static final g EMPTY = new g(s.f34277b, null);
    private final List<String> enabledKeys;
    private final y metadata;

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g getEMPTY() {
            return g.EMPTY;
        }

        private a() {
        }
    }

    public g(List<String> enabledKeys, y yVar) {
        Intrinsics.checkNotNullParameter(enabledKeys, "enabledKeys");
        this.enabledKeys = enabledKeys;
        this.metadata = yVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ g copy$default(g gVar, List list, y yVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = gVar.enabledKeys;
        }
        if ((i11 & 2) != 0) {
            yVar = gVar.metadata;
        }
        return gVar.copy(list, yVar);
    }

    public final List<String> component1() {
        return this.enabledKeys;
    }

    public final y component2() {
        return this.metadata;
    }

    public final g copy(List<String> enabledKeys, y yVar) {
        Intrinsics.checkNotNullParameter(enabledKeys, "enabledKeys");
        return new g(enabledKeys, yVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (Intrinsics.areEqual(this.enabledKeys, gVar.enabledKeys) && Intrinsics.areEqual(this.metadata, gVar.metadata)) {
            return true;
        }
        return false;
    }

    public final List<String> getEnabledKeys() {
        return this.enabledKeys;
    }

    public final y getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        int iHashCode = this.enabledKeys.hashCode() * 31;
        y yVar = this.metadata;
        return iHashCode + (yVar == null ? 0 : yVar.f19041b.hashCode());
    }

    public String toString() {
        return "RemoteFeatureFlagsResult(enabledKeys=" + this.enabledKeys + ", metadata=" + this.metadata + c4.f11940l;
    }
}
