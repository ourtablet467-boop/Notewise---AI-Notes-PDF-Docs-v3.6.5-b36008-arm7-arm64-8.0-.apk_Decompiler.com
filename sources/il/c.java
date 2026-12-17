package il;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oa.sa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum c {
    IAM("iam"),
    NOTIFICATION(RemoteMessageConst.NOTIFICATION);

    private final String nameValue;
    private static final /* synthetic */ w40.a $ENTRIES = sa.a(values());
    public static final a Companion = new a(null);

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:17:0x002d  */
        /* JADX WARN: Code duplicated, block: B:18:0x002f  */
        public final c fromString(String str) {
            c cVar;
            if (str != null) {
                c[] cVarArrValues = c.values();
                int length = cVarArrValues.length - 1;
                if (length >= 0) {
                    while (true) {
                        int i11 = length - 1;
                        cVar = cVarArrValues[length];
                        if (cVar.equalsName(str)) {
                            break;
                        }
                        if (i11 >= 0) {
                            length = i11;
                        }
                    }
                    if (cVar == null) {
                        return cVar;
                    }
                }
                cVar = null;
                if (cVar == null) {
                    return cVar;
                }
            }
            return c.NOTIFICATION;
        }

        private a() {
        }
    }

    c(String str) {
        this.nameValue = str;
    }

    public static final c fromString(String str) {
        return Companion.fromString(str);
    }

    public static w40.a getEntries() {
        return $ENTRIES;
    }

    public final boolean equalsName(String otherName) {
        Intrinsics.checkNotNullParameter(otherName, "otherName");
        return Intrinsics.areEqual(this.nameValue, otherName);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.nameValue;
    }
}
