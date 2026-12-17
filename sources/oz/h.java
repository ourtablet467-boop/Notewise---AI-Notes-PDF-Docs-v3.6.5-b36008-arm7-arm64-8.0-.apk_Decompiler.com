package oz;

import android.app.ActivityManager;
import android.content.Context;
import com.huawei.hms.network.embedded.m2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile g f33676a;

    public static g a(Context context) {
        g gVar;
        g gVar2;
        g gVar3 = g.GLES32;
        g gVar4 = g.GLES20;
        if (f33676a != null) {
            gVar2 = f33676a;
        } else {
            synchronized (h.class) {
                try {
                    if (f33676a != null) {
                        gVar2 = f33676a;
                    } else {
                        ActivityManager activityManager = (ActivityManager) context.getSystemService(m2.f12812b);
                        if (activityManager == null) {
                            f33676a = gVar4;
                            gVar2 = f33676a;
                        } else {
                            int i11 = activityManager.getDeviceConfigurationInfo().reqGlEsVersion;
                            if (i11 >= 196610) {
                                gVar = gVar3;
                            } else {
                                gVar = g.GLES31;
                                if (i11 < 196609) {
                                    gVar = g.GLES30;
                                    if (i11 < 196608) {
                                        gVar = gVar4;
                                    }
                                }
                            }
                            f33676a = gVar;
                            String.format("Detected OpenGL ES version: %s (code: 0x%08X)", f33676a, Integer.valueOf(i11));
                            gVar2 = f33676a;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        int i12 = gVar2.f33675b;
        if (i12 >= 196610) {
            return gVar3;
        }
        if (i12 >= 131072) {
            return gVar2;
        }
        gVar2.toString();
        gVar4.toString();
        return gVar4;
    }
}
