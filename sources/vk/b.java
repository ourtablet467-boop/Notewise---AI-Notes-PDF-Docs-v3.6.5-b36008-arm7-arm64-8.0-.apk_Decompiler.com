package vk;

import android.app.Activity;
import gk.h;
import gk.j;
import gk.k;
import gk.m;
import o40.w;
import org.json.JSONArray;
import org.json.JSONObject;
import rk.d;
import t40.c;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface b {
    void addExternalClickListener(h hVar);

    void addExternalForegroundLifecycleListener(j jVar);

    Object canOpenNotification(Activity activity, JSONObject jSONObject, c<? super Boolean> cVar);

    Object canReceiveNotification(JSONObject jSONObject, c<? super Boolean> cVar);

    void externalNotificationWillShowInForeground(m mVar);

    void externalRemoteNotificationReceived(k kVar);

    Object notificationOpened(Activity activity, JSONArray jSONArray, c<? super w> cVar);

    Object notificationReceived(d dVar, c<? super w> cVar);

    void removeExternalClickListener(h hVar);

    void removeExternalForegroundLifecycleListener(j jVar);

    void setInternalNotificationLifecycleCallback(a aVar);
}
