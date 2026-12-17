package n2;

import android.content.Context;
import android.telephony.TelephonyManager;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static void a(Context context, p pVar) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            telephonyManager.getClass();
            m mVar = new m(pVar);
            telephonyManager.registerTelephonyCallback(pVar.f29700a, mVar);
            telephonyManager.unregisterTelephonyCallback(mVar);
        } catch (RuntimeException unused) {
            pVar.c(5);
        }
    }
}
