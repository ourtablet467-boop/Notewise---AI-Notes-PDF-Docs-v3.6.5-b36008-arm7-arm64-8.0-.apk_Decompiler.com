package na;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class bc {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final void a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        throw new IllegalArgumentException(df.f.l("No valid saved state was found for the key '", key, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
    }
}
