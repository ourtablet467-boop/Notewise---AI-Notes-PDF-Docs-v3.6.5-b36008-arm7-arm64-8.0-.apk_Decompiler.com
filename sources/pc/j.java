package pc;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.review.internal.zzu;
import g60.v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final HashMap f35303n = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f35304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f35305b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f35310g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f35311h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ii.a f35314l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f35315m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f35307d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f35308e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f35309f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f35313j = new f(this, 0);
    public final AtomicInteger k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35306c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WeakReference f35312i = new WeakReference(null);

    public j(Context context, v vVar, Intent intent) {
        this.f35304a = context;
        this.f35305b = vVar;
        this.f35311h = intent;
    }

    public static void b(j jVar, oc.e eVar) {
        d dVar = jVar.f35315m;
        v vVar = jVar.f35305b;
        ArrayList arrayList = jVar.f35307d;
        int i11 = 0;
        if (dVar != null || jVar.f35310g) {
            if (!jVar.f35310g) {
                eVar.run();
                return;
            } else {
                vVar.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(eVar);
                return;
            }
        }
        vVar.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(eVar);
        ii.a aVar = new ii.a(jVar, 1);
        jVar.f35314l = aVar;
        jVar.f35310g = true;
        if (!jVar.f35304a.bindService(jVar.f35311h, aVar, 1)) {
            vVar.b("Failed to bind to the service.", new Object[0]);
            jVar.f35310g = false;
            int size = arrayList.size();
            loop0: while (true) {
                while (true) {
                    if (i11 >= size) {
                        break loop0;
                    }
                    Object obj = arrayList.get(i11);
                    i11++;
                    zzu zzuVar = new zzu();
                    TaskCompletionSource taskCompletionSource = ((e) obj).f35292b;
                    if (taskCompletionSource != null) {
                        taskCompletionSource.trySetException(zzuVar);
                    }
                }
            }
            arrayList.clear();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Handler a() {
        Handler handler;
        HashMap map = f35303n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f35306c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f35306c, 10);
                    handlerThread.start();
                    map.put(this.f35306c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f35306c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public final void c() {
        HashSet hashSet = this.f35308e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.f35306c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
