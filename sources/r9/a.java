package r9;

import android.os.IBinder;
import android.os.IInterface;
import p9.k;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends k {
    @Override // p9.f, com.google.android.gms.common.api.c
    public final int a() {
        return 253600000;
    }

    @Override // p9.f
    public final IInterface f(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientNotificationTelemetryService");
        return iInterfaceQueryLocalInterface instanceof b ? (b) iInterfaceQueryLocalInterface : new b(iBinder, "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService", 3);
    }

    @Override // p9.f
    public final n9.d[] i() {
        return fa.b.f19162c;
    }

    @Override // p9.f
    public final String o() {
        return "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService";
    }

    @Override // p9.f
    public final String p() {
        return "com.google.android.gms.common.telemetry.notification.service.START";
    }

    @Override // p9.f
    public final boolean q() {
        return true;
    }
}
