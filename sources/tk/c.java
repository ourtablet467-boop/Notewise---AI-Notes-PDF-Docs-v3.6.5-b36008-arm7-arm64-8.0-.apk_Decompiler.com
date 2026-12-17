package tk;

import android.app.Notification;
import i0.r;
import o40.w;
import org.json.JSONObject;
import rk.d;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface c {
    void createGenericPendingIntentsForGroup(r rVar, com.onesignal.notifications.internal.display.impl.a aVar, JSONObject jSONObject, String str, int i11);

    Object createGrouplessSummaryNotification(d dVar, com.onesignal.notifications.internal.display.impl.a aVar, int i11, int i12, t40.c<? super w> cVar);

    Notification createSingleNotificationBeforeSummaryBuilder(d dVar, r rVar);

    Object createSummaryNotification(d dVar, com.onesignal.notifications.internal.display.impl.b.a aVar, int i11, t40.c<? super w> cVar);

    Object updateSummaryNotification(d dVar, t40.c<? super w> cVar);
}
