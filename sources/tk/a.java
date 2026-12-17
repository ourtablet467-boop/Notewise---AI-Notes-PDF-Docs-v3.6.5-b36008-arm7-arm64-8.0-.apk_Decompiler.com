package tk;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import i0.r;
import org.json.JSONObject;
import rk.d;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface a {
    void addNotificationActionButtons(JSONObject jSONObject, com.onesignal.notifications.internal.display.impl.a aVar, r rVar, int i11, String str);

    void addXiaomiSettings(com.onesignal.notifications.internal.display.impl.b.a aVar, Notification notification);

    com.onesignal.notifications.internal.display.impl.b.a getBaseOneSignalNotificationBuilder(d dVar);

    Bitmap getDefaultLargeIcon();

    int getDefaultSmallIconId();

    int getGroupAlertBehavior();

    Intent getNewBaseDismissIntent(int i11);

    PendingIntent getNewDismissActionPendingIntent(int i11, Intent intent);

    CharSequence getTitle(JSONObject jSONObject);

    void removeNotifyOptions(r rVar);
}
