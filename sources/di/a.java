package di;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.onesignal.user.internal.operations.impl.executors.jQz.pXMeoIIoiRI;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zC = true;
        if (intent == null) {
            Pattern pattern = yh.a.f46394a;
            String str = pXMeoIIoiRI.gtcw;
            if (!TextUtils.isEmpty(str)) {
                yh.a.b(str, false);
            }
        } else if (intent instanceof b) {
            Pattern pattern2 = yh.a.f46394a;
            if (!TextUtils.isEmpty("safe intent")) {
                yh.a.b("safe intent", false);
            }
            zC = ((b) intent).c();
        } else {
            try {
                intent.getStringExtra("ANYTHING");
                zC = false;
            } catch (Throwable unused) {
            }
        }
        if (zC) {
            Pattern pattern3 = yh.a.f46394a;
            if (!TextUtils.isEmpty("hasIntentBomb")) {
                yh.a.b("hasIntentBomb", false);
            }
        }
        if (zC) {
            return;
        }
        onReceiveMsg(context, new b(intent));
    }

    public abstract void onReceiveMsg(Context context, Intent intent);
}
