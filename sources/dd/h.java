package dd;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Trace;
import android.text.TextUtils;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.strings.TTnD.CqsJUZKtUNme;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import na.dg;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class h {
    public static final Object k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final w.e f16863l = new w.e(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f16866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final sd.g f16867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f16868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f16869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final sd.l f16870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final jf.b f16871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f16872i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CopyOnWriteArrayList f16873j;

    public h(Context context, i iVar, String str) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f16868e = atomicBoolean;
        this.f16869f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f16872i = copyOnWriteArrayList;
        this.f16873j = new CopyOnWriteArrayList();
        this.f16864a = context;
        e0.d(str);
        this.f16865b = str;
        this.f16866c = iVar;
        a aVar = FirebaseInitProvider.f9644b;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        boolean z5 = false;
        ArrayList arrayListE = new oc.d(context, new sd.d(ComponentDiscoveryService.class, 0), z5, 9).e();
        Trace.endSection();
        Trace.beginSection("Runtime");
        td.j jVar = td.j.f40260b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(arrayListE);
        int i11 = 2;
        arrayList.add(new kf.b(new FirebaseCommonRegistrar(), i11));
        arrayList.add(new kf.b(new ExecutorsRegistrar(), i11));
        arrayList2.add(sd.b.c(context, Context.class, new Class[0]));
        arrayList2.add(sd.b.c(this, h.class, new Class[0]));
        arrayList2.add(sd.b.c(iVar, i.class, new Class[0]));
        vf.b bVar = new vf.b(28);
        if (dg.a(context) && FirebaseInitProvider.f9645c.get()) {
            arrayList2.add(sd.b.c(aVar, a.class, new Class[0]));
        }
        sd.g gVar = new sd.g(jVar, arrayList, arrayList2, bVar);
        this.f16867d = gVar;
        Trace.endSection();
        this.f16870g = new sd.l(new d(0, this, context));
        this.f16871h = gVar.d(ff.e.class);
        e eVar = new e(this);
        a();
        if (atomicBoolean.get()) {
            com.google.android.gms.common.api.internal.c.f4722f.f4723b.get();
        }
        copyOnWriteArrayList.add(eVar);
        Trace.endSection();
    }

    public static ArrayList c() {
        ArrayList arrayList = new ArrayList();
        synchronized (k) {
            try {
                for (h hVar : (w.d) f16863l.values()) {
                    hVar.a();
                    arrayList.add(hVar.f16865b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static h d() {
        h hVar;
        synchronized (k) {
            try {
                hVar = (h) f16863l.get("[DEFAULT]");
                if (hVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + w9.c.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((ff.e) hVar.f16871h.get()).c();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hVar;
    }

    public static h h(Context context, i iVar, String str) {
        h hVar;
        AtomicReference atomicReference = f.f16860a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = f.f16860a;
            if (atomicReference2.get() == null) {
                f fVar = new f();
                do {
                    if (atomicReference2.compareAndSet(null, fVar)) {
                        com.google.android.gms.common.api.internal.c.b(application);
                        com.google.android.gms.common.api.internal.c.f4722f.a(fVar);
                        break;
                    }
                } while (atomicReference2.get() == null);
            }
        }
        String strTrim = str.trim();
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            w.e eVar = f16863l;
            e0.i("FirebaseApp name " + strTrim + " already exists!", !eVar.containsKey(strTrim));
            e0.h(context, "Application context cannot be null.");
            hVar = new h(context, iVar, strTrim);
            eVar.put(strTrim, hVar);
        }
        hVar.g();
        return hVar;
    }

    public static void i(Context context) {
        synchronized (k) {
            try {
                if (f16863l.containsKey("[DEFAULT]")) {
                    d();
                    return;
                }
                i iVarA = i.a(context);
                if (iVarA == null) {
                    return;
                }
                h(context, iVarA, "[DEFAULT]");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void a() {
        e0.i("FirebaseApp was deleted", !this.f16869f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.f16867d.a(cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        hVar.a();
        return this.f16865b.equals(hVar.f16865b);
    }

    public final String f() {
        StringBuilder sb2 = new StringBuilder();
        a();
        sb2.append(w9.b.b(this.f16865b.getBytes(Charset.defaultCharset())));
        sb2.append("+");
        a();
        sb2.append(w9.b.b(this.f16866c.f16875b.getBytes(Charset.defaultCharset())));
        return sb2.toString();
    }

    public final void g() {
        Context context = this.f16864a;
        if (dg.a(context)) {
            a();
            a();
            this.f16867d.j("[DEFAULT]".equals(this.f16865b));
            ((ff.e) this.f16871h.get()).c();
            return;
        }
        a();
        AtomicReference atomicReference = g.f16861b;
        if (atomicReference.get() == null) {
            g gVar = new g(context);
            while (!atomicReference.compareAndSet(null, gVar)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            context.registerReceiver(gVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        }
    }

    public final int hashCode() {
        return this.f16865b.hashCode();
    }

    public final boolean j() {
        boolean z5;
        a();
        of.a aVar = (of.a) this.f16870g.get();
        synchronized (aVar) {
            z5 = aVar.f32552a;
        }
        return z5;
    }

    public final String toString() {
        oc.d dVar = new oc.d(this);
        dVar.b(this.f16865b, DiagnosticsEntry.NAME_KEY);
        dVar.b(this.f16866c, "options");
        return dVar.toString();
    }

    public static h e(String str) {
        h hVar;
        String str2;
        String str3 = CqsJUZKtUNme.GTL;
        synchronized (k) {
            try {
                hVar = (h) f16863l.get(str.trim());
                if (hVar == null) {
                    ArrayList arrayListC = c();
                    if (arrayListC.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", arrayListC);
                    }
                    throw new IllegalStateException(str3 + str + " doesn't exist. " + str2);
                }
                ((ff.e) hVar.f16871h.get()).c();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hVar;
    }
}
