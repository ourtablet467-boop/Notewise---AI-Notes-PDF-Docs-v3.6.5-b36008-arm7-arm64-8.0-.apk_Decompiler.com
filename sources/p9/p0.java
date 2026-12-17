package p9;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.internal.p000firebaseauthapi.d4;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f34556g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static p0 f34557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static HandlerThread f34558i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f34559j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f34560a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f34561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile d4 f34562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v9.a f34563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f34564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f34565f;

    public p0(Context context, Looper looper) {
        o0 o0Var = new o0(this);
        this.f34561b = context.getApplicationContext();
        d4 d4Var = new d4(looper, o0Var);
        Looper.getMainLooper();
        this.f34562c = d4Var;
        this.f34563d = v9.a.b();
        this.f34564e = 5000L;
        this.f34565f = 300000L;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static p0 a(Context context) {
        synchronized (f34556g) {
            try {
                if (f34557h == null) {
                    if (!f34559j) {
                        context.getPackageName();
                        f34559j = true;
                    }
                    f34557h = new p0(context.getApplicationContext(), f34559j ? b().getLooper() : context.getMainLooper());
                }
            } finally {
            }
        }
        return f34557h;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static HandlerThread b() {
        synchronized (f34556g) {
            try {
                HandlerThread handlerThread = f34558i;
                if (handlerThread != null && handlerThread.isAlive()) {
                    return f34558i;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                f34558i = handlerThread2;
                handlerThread2.start();
                return f34558i;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final n9.b c(m0 m0Var, i0 i0Var, String str, Executor executor) {
        n9.b bVarA;
        HashMap map = this.f34560a;
        synchronized (map) {
            try {
                n0 n0Var = (n0) map.get(m0Var);
                if (executor == null) {
                    executor = null;
                }
                if (n0Var == null) {
                    n0Var = new n0(this, m0Var);
                    n0Var.f34540b.put(i0Var, i0Var);
                    bVarA = n0Var.a(str, executor);
                    map.put(m0Var, n0Var);
                } else {
                    this.f34562c.removeMessages(0, m0Var);
                    if (n0Var.f34540b.containsKey(i0Var)) {
                        String string = m0Var.toString();
                        StringBuilder sb2 = new StringBuilder(string.length() + 81);
                        sb2.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb2.append(string);
                        throw new IllegalStateException(sb2.toString());
                    }
                    n0Var.f34540b.put(i0Var, i0Var);
                    int i11 = n0Var.f34541c;
                    if (i11 == 1) {
                        i0Var.onServiceConnected(n0Var.f34545g, n0Var.f34543e);
                    } else if (i11 == 2) {
                        bVarA = n0Var.a(str, executor);
                    }
                    bVarA = null;
                }
                if (n0Var.f34542d) {
                    return n9.b.f29933g;
                }
                if (bVarA == null) {
                    bVarA = new n9.b(-1, null, null);
                }
                return bVarA;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public final void d(m0 m0Var, ServiceConnection serviceConnection) {
        e0.h(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f34560a;
        synchronized (map) {
            try {
                n0 n0Var = (n0) map.get(m0Var);
                if (n0Var == null) {
                    String string = m0Var.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 50);
                    sb2.append("Nonexistent connection status for service config: ");
                    sb2.append(string);
                    throw new IllegalStateException(sb2.toString());
                }
                if (!n0Var.f34540b.containsKey(serviceConnection)) {
                    String string2 = m0Var.toString();
                    StringBuilder sb3 = new StringBuilder(string2.length() + 76);
                    sb3.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb3.append(string2);
                    throw new IllegalStateException(sb3.toString());
                }
                n0Var.f34540b.remove(serviceConnection);
                if (n0Var.f34540b.isEmpty()) {
                    this.f34562c.sendMessageDelayed(this.f34562c.obtainMessage(0, m0Var), this.f34564e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
