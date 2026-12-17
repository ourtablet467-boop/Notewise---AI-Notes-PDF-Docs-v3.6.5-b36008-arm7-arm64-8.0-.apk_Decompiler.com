package yg;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f46362b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static g f46363c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public sd.g f46364a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static g c() {
        g gVar;
        synchronized (f46362b) {
            e0.i("MlKitContext has not been initialized", f46363c != null);
            gVar = f46363c;
            e0.g(gVar);
        }
        return gVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static g d(Context context, Executor executor) {
        g gVar;
        Context context2 = context;
        synchronized (f46362b) {
            e0.i("MlKitContext is already initialized", f46363c == null);
            g gVar2 = new g();
            f46363c = gVar2;
            Context applicationContext = context2.getApplicationContext();
            if (applicationContext != null) {
                context2 = applicationContext;
            }
            ArrayList arrayListE = new oc.d(context2, new sd.d(MlKitComponentDiscoveryService.class, 0), false, 9).e();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            s2.d dVar = sd.f.f39252e0;
            arrayList.addAll(arrayListE);
            arrayList2.add(sd.b.c(context2, Context.class, new Class[0]));
            arrayList2.add(sd.b.c(gVar2, g.class, new Class[0]));
            sd.g gVar3 = new sd.g(executor, arrayList, arrayList2, dVar);
            gVar2.f46364a = gVar3;
            gVar3.j(true);
            gVar = f46363c;
        }
        return gVar;
    }

    public final Object a(Class cls) {
        e0.i("MlKitContext has been deleted", f46363c == this);
        e0.g(this.f46364a);
        return this.f46364a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
