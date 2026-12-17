package wi;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    private final boolean isEnabled;
    private final kj.c logLevel;

    /* JADX WARN: Multi-variable type inference failed */
    public h() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public final kj.c getLogLevel() {
        return this.logLevel;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public h(kj.c cVar, boolean z5) {
        this.logLevel = cVar;
        this.isEnabled = z5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ h(kj.c cVar, boolean z5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        cVar = (i11 & 1) != 0 ? null : cVar;
        if ((i11 & 2) != 0) {
            if (cVar != null) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        this(cVar, z5);
    }
}
