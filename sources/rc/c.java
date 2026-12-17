package rc;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IInterface;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.af;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final HashMap f37983o = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f37984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e0 f37985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37986c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f37990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f37991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h0 f37992i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ii.a f37995m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public IInterface f37996n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f37987d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f37988e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f37989f = new Object();
    public final pc.f k = new pc.f(this, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicInteger f37994l = new AtomicInteger(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final WeakReference f37993j = new WeakReference(null);

    public c(Context context, e0 e0Var, String str, Intent intent, h0 h0Var) {
        this.f37984a = context;
        this.f37985b = e0Var;
        this.f37986c = str;
        this.f37991h = intent;
        this.f37992i = h0Var;
    }

    public static /* bridge */ /* synthetic */ void b(c cVar, f0 f0Var) {
        IInterface iInterface = cVar.f37996n;
        ArrayList arrayList = cVar.f37987d;
        e0 e0Var = cVar.f37985b;
        int i11 = 0;
        if (iInterface != null || cVar.f37990g) {
            if (!cVar.f37990g) {
                f0Var.run();
                return;
            } else {
                e0Var.c("Waiting to bind to the service.", new Object[0]);
                arrayList.add(f0Var);
                return;
            }
        }
        e0Var.c("Initiate binding to the service.", new Object[0]);
        arrayList.add(f0Var);
        ii.a aVar = new ii.a(cVar);
        cVar.f37995m = aVar;
        cVar.f37990g = true;
        if (!cVar.f37984a.bindService(cVar.f37991h, aVar, 1)) {
            e0Var.c("Failed to bind to the service.", new Object[0]);
            cVar.f37990g = false;
            int size = arrayList.size();
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                ((f0) obj).a(new af());
            }
            arrayList.clear();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Handler a() {
        Handler handler;
        HashMap map = f37983o;
        synchronized (map) {
            try {
                String str = this.f37986c;
                if (!map.containsKey(str)) {
                    HandlerThread handlerThread = new HandlerThread(str, 10);
                    handlerThread.start();
                    map.put(str, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public final void c(f0 f0Var, TaskCompletionSource taskCompletionSource) {
        a().post(new g0(this, f0Var.c(), taskCompletionSource, f0Var));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f37989f) {
            try {
                this.f37988e.remove(taskCompletionSource);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        a().post(new b(this));
    }
}
