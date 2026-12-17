package i0;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f22667d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static z f22670g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NotificationManager f22672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f22666c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static HashSet f22668e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f22669f = new Object();

    public a0(Context context) {
        this.f22671a = context;
        this.f22672b = (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(int i11, Notification notification) {
        NotificationManager notificationManager = this.f22672b;
        Bundle bundle = notification.extras;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            notificationManager.notify(null, i11, notification);
            return;
        }
        w wVar = new w(this.f22671a.getPackageName(), i11, notification);
        synchronized (f22669f) {
            try {
                if (f22670g == null) {
                    f22670g = new z(this.f22671a.getApplicationContext());
                }
                f22670g.f22741c.obtainMessage(0, wVar).sendToTarget();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        notificationManager.cancel(null, i11);
    }
}
