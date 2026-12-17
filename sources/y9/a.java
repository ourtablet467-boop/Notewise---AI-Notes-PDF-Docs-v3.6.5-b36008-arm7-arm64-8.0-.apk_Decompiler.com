package y9;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f46018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f46019b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized boolean a(Context context) {
        Boolean bool;
        try {
            Context applicationContext = context.getApplicationContext();
            Context context2 = f46018a;
            if (context2 != null && (bool = f46019b) != null && context2 == applicationContext) {
                return bool.booleanValue();
            }
            f46019b = null;
            Boolean boolValueOf = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
            f46019b = boolValueOf;
            f46018a = applicationContext;
            return boolValueOf.booleanValue();
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
