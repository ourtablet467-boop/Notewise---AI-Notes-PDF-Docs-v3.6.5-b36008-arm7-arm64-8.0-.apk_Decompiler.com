package qn;

import io.ably.lib.types.PresenceMessage;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class n {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(PresenceMessage.Action action) {
        int i11 = m.f36837a[action.ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) {
            return;
        }
        if (i11 != 5) {
            throw new IncompatibleClassChangeError();
        }
    }

    public static String b(String str) {
        return df.f.k("note:", str);
    }
}
