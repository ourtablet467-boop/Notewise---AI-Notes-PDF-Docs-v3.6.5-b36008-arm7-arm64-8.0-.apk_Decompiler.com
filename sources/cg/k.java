package cg;

import android.content.Context;
import android.content.pm.PackageManager;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f4278a;

    public static boolean a(Context context) {
        Boolean bool = f4278a;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            boolean z5 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("firebase_performance_logcat_enabled", false);
            f4278a = Boolean.valueOf(z5);
            return z5;
        } catch (PackageManager.NameNotFoundException | NullPointerException e10) {
            vf.a aVarD = vf.a.d();
            e10.getMessage();
            aVarD.a();
            return false;
        }
    }

    public static int b(long j11) {
        if (j11 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return j11 < -2147483648L ? IntCompanionObject.MIN_VALUE : (int) j11;
    }
}
