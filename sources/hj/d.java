package hj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public static final void clearLegacyPlayerId(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        bVar.saveString(com.onesignal.common.threading.b.BASE_THREAD_NAME, "GT_PLAYER_ID", null);
    }

    public static final String getLegacyAppId(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return a.getString$default(bVar, com.onesignal.common.threading.b.BASE_THREAD_NAME, "GT_APP_ID", null, 4, null);
    }

    public static final String getLegacyPlayerId(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return a.getString$default(bVar, com.onesignal.common.threading.b.BASE_THREAD_NAME, "GT_PLAYER_ID", null, 4, null);
    }

    public static final String getLegacyUserSyncValues(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return a.getString$default(bVar, com.onesignal.common.threading.b.BASE_THREAD_NAME, "ONESIGNAL_USERSTATE_SYNCVALYES_CURRENT_STATE", null, 4, null);
    }
}
