package pf;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w implements Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f35425g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Boolean f35426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Boolean f35427i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f35428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gf.e f35429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PowerManager.WakeLock f35430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f35431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f35432f;

    public w(u uVar, Context context, gf.e eVar, long j11) {
        this.f35431e = uVar;
        this.f35428b = context;
        this.f35432f = j11;
        this.f35429c = eVar;
        this.f35430d = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static boolean a(Context context) {
        boolean zBooleanValue;
        synchronized (f35425g) {
            try {
                Boolean bool = f35427i;
                if (bool == null) {
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0;
                        if (!zBooleanValue) {
                            Log.isLoggable("FirebaseMessaging", 3);
                        }
                    }
                    f35427i = Boolean.valueOf(zBooleanValue);
                } else {
                    zBooleanValue = bool.booleanValue();
                }
                f35427i = Boolean.valueOf(zBooleanValue);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zBooleanValue;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static boolean b(Context context) {
        boolean zBooleanValue;
        synchronized (f35425g) {
            try {
                Boolean bool = f35426h;
                if (bool == null) {
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0;
                        if (!zBooleanValue) {
                            Log.isLoggable("FirebaseMessaging", 3);
                        }
                    }
                    f35426h = Boolean.valueOf(zBooleanValue);
                } else {
                    zBooleanValue = bool.booleanValue();
                }
                f35426h = Boolean.valueOf(zBooleanValue);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zBooleanValue;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized boolean c() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f35428b.getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Throwable th2) {
            throw th2;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f35431e;
        Context context = this.f35428b;
        boolean zB = b(context);
        PowerManager.WakeLock wakeLock = this.f35430d;
        if (zB) {
            wakeLock.acquire(f.f35366a);
        }
        try {
            try {
                try {
                    uVar.d(true);
                    if (!this.f35429c.e()) {
                        uVar.d(false);
                        if (b(context)) {
                            try {
                                wakeLock.release();
                            } catch (RuntimeException unused) {
                            }
                        }
                    } else if (!a(context) || c()) {
                        if (uVar.e()) {
                            uVar.d(false);
                        } else {
                            uVar.f(this.f35432f);
                        }
                        if (b(context)) {
                            wakeLock.release();
                        }
                    } else {
                        v vVar = new v();
                        vVar.f35424a = this;
                        Log.isLoggable("FirebaseMessaging", 3);
                        context.registerReceiver(vVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                        if (b(context)) {
                            try {
                                wakeLock.release();
                            } catch (RuntimeException unused2) {
                            }
                        }
                    }
                } catch (RuntimeException unused3) {
                }
            } catch (IOException e10) {
                e10.getMessage();
                uVar.d(false);
                if (b(context)) {
                    wakeLock.release();
                }
            }
        } catch (Throwable th2) {
            if (b(context)) {
                try {
                    wakeLock.release();
                } catch (RuntimeException unused4) {
                }
            }
            throw th2;
        }
    }
}
