package bj;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import oa.sa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum b {
    SDK_BACKGROUND_THREADING("sdk_background_threading", a.APP_STARTUP),
    SDK_IDENTITY_VERIFICATION("sdk_identity_verification", a.IMMEDIATE);

    private static final /* synthetic */ w40.a $ENTRIES = sa.a(values());
    private final a activationMode;
    private final String key;

    b(String str, a aVar) {
        this.key = str;
        this.activationMode = aVar;
    }

    public static w40.a getEntries() {
        return $ENTRIES;
    }

    public final a getActivationMode() {
        return this.activationMode;
    }

    public final String getKey() {
        return this.key;
    }

    public final boolean isEnabledIn(Set<String> enabledKeys) {
        Intrinsics.checkNotNullParameter(enabledKeys, "enabledKeys");
        return enabledKeys.contains(this.key);
    }
}
