package ol;

import k50.r;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oa.sa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum j {
    IOS_PUSH("iOSPush"),
    ANDROID_PUSH("AndroidPush"),
    FIREOS_PUSH("FireOSPush"),
    CHROME_EXTENSION("ChromeExtensionPush"),
    CHROME_PUSH("ChromePush"),
    WINDOWS_PUSH("WindowsPush"),
    SAFARI_PUSH("SafariPush"),
    SAFARI_PUSH_LEGACY("SafariLegacyPush"),
    FIREFOX_PUSH("FirefoxPush"),
    MACOS_PUSH("macOSPush"),
    EMAIL("Email"),
    HUAWEI_PUSH("HuaweiPush"),
    SMS("SMS");

    private final String value;
    private static final /* synthetic */ w40.a $ENTRIES = sa.a(values());
    public static final a Companion = new a(null);

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        public final j fromDeviceType(aj.a type) {
            Intrinsics.checkNotNullParameter(type, "type");
            int i11 = i.$EnumSwitchMapping$0[type.ordinal()];
            if (i11 == 1) {
                return j.ANDROID_PUSH;
            }
            if (i11 == 2) {
                return j.FIREOS_PUSH;
            }
            if (i11 == 3) {
                return j.HUAWEI_PUSH;
            }
            throw new NoWhenBranchMatchedException();
        }

        public final j fromString(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            for (j jVar : j.values()) {
                if (r.l(jVar.getValue(), type, true)) {
                    return jVar;
                }
            }
            return null;
        }

        private a() {
        }
    }

    j(String str) {
        this.value = str;
    }

    public static w40.a getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
