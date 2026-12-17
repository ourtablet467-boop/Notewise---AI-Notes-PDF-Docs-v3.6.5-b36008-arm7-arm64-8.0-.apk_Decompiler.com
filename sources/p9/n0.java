package p9;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import com.google.android.gms.common.internal.zzaf;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n0 implements ServiceConnection {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f34540b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34541c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IBinder f34543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m0 f34544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ComponentName f34545g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p0 f34546h;

    public n0(p0 p0Var, m0 m0Var) {
        this.f34546h = p0Var;
        this.f34544f = m0Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final n9.b a(String str, Executor executor) throws Throwable {
        try {
            Intent intentA = f0.a(this.f34546h.f34561b, this.f34544f);
            this.f34541c = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(w9.f.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                p0 p0Var = this.f34546h;
                v9.a aVar = p0Var.f34563d;
                Context context = p0Var.f34561b;
                m0 m0Var = this.f34544f;
                try {
                    boolean zD = aVar.d(context, str, intentA, this, 4225, executor);
                    this.f34542d = zD;
                    if (zD) {
                        p0Var.f34562c.sendMessageDelayed(p0Var.f34562c.obtainMessage(1, m0Var), p0Var.f34565f);
                        n9.b bVar = n9.b.f29933g;
                        StrictMode.setVmPolicy(vmPolicy);
                        return bVar;
                    }
                    this.f34541c = 2;
                    try {
                        p0Var.f34563d.c(p0Var.f34561b, this);
                    } catch (IllegalArgumentException unused) {
                    }
                    n9.b bVar2 = new n9.b(16, null, null);
                    StrictMode.setVmPolicy(vmPolicy);
                    return bVar2;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    StrictMode.setVmPolicy(vmPolicy);
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (zzaf e10) {
            return e10.f4916b;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        p0 p0Var = this.f34546h;
        synchronized (p0Var.f34560a) {
            try {
                p0Var.f34562c.removeMessages(1, this.f34544f);
                this.f34543e = iBinder;
                this.f34545g = componentName;
                Iterator it = this.f34540b.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f34541c = 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        p0 p0Var = this.f34546h;
        synchronized (p0Var.f34560a) {
            try {
                p0Var.f34562c.removeMessages(1, this.f34544f);
                this.f34543e = null;
                this.f34545g = componentName;
                Iterator it = this.f34540b.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f34541c = 2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
