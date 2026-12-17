package il;

import k50.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import oa.sa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum d {
    DIRECT,
    INDIRECT,
    UNATTRIBUTED,
    DISABLED;

    private static final /* synthetic */ w40.a $ENTRIES = sa.a(values());
    public static final a Companion = new a(null);

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0034  */
        /* JADX WARN: Code duplicated, block: B:18:0x0036  */
        public final d fromString(String str) {
            d dVar;
            if (str != null) {
                d[] dVarArrValues = d.values();
                int length = dVarArrValues.length - 1;
                if (length >= 0) {
                    while (true) {
                        int i11 = length - 1;
                        dVar = dVarArrValues[length];
                        if (r.l(dVar.name(), str, true)) {
                            break;
                        }
                        if (i11 >= 0) {
                            length = i11;
                        }
                    }
                    if (dVar == null) {
                        return dVar;
                    }
                }
                dVar = null;
                if (dVar == null) {
                    return dVar;
                }
            }
            return d.UNATTRIBUTED;
        }

        private a() {
        }
    }

    public static final d fromString(String str) {
        return Companion.fromString(str);
    }

    public static w40.a getEntries() {
        return $ENTRIES;
    }

    public final boolean isAttributed() {
        return isDirect() || isIndirect();
    }

    public final boolean isDirect() {
        return this == DIRECT;
    }

    public final boolean isDisabled() {
        return this == DISABLED;
    }

    public final boolean isIndirect() {
        return this == INDIRECT;
    }

    public final boolean isUnattributed() {
        return this == UNATTRIBUTED;
    }
}
