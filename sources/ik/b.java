package ik;

import fk.XuY.lBAtoRHGDs;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements hk.a {
    @Override // hk.a
    public void trackInfluenceOpenEvent() {
    }

    @Override // hk.a
    public void trackOpenedEvent(String notificationId, String campaign) {
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
        Intrinsics.checkNotNullParameter(campaign, "campaign");
    }

    @Override // hk.a
    public void trackReceivedEvent(String str, String campaign) {
        Intrinsics.checkNotNullParameter(str, lBAtoRHGDs.ZvxMigjnvaFFX);
        Intrinsics.checkNotNullParameter(campaign, "campaign");
    }
}
