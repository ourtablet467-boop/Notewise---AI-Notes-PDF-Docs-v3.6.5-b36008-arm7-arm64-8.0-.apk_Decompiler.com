package j2;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntentFilter f24461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BroadcastReceiver f24462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f24464d;

    public a(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
        this.f24461a = intentFilter;
        this.f24462b = broadcastReceiver;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("Receiver{");
        sb2.append(this.f24462b);
        sb2.append(" filter=");
        sb2.append(this.f24461a);
        if (this.f24464d) {
            sb2.append(" DEAD");
        }
        sb2.append("}");
        return sb2.toString();
    }
}
