package h6;

import android.app.Notification;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Notification f22123c;

    public p(int i11, Notification notification, int i12) {
        this.f22121a = i11;
        this.f22123c = notification;
        this.f22122b = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f22121a == pVar.f22121a && this.f22122b == pVar.f22122b) {
            return this.f22123c.equals(pVar.f22123c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f22123c.hashCode() + (((this.f22121a * 31) + this.f22122b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f22121a + ", mForegroundServiceType=" + this.f22122b + ", mNotification=" + this.f22123c + '}';
    }
}
