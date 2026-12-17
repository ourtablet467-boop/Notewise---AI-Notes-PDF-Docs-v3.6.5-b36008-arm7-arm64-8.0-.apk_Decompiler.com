package kg;

import android.util.Log;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ng.k f26344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x0 f26345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s0 f26346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l1 f26347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g1.h f26348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f0 f26349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t40.i f26350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k0 f26351h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f26352i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f26353j;
    public String k;

    public g1(ng.k sessionsSettings, x0 sessionGenerator, s0 sessionFirelogPublisher, l1 timeProvider, g1.h sessionDataStore, f0 processDataManager, t40.i backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(sessionsSettings, "sessionsSettings");
        Intrinsics.checkNotNullParameter(sessionGenerator, "sessionGenerator");
        Intrinsics.checkNotNullParameter(sessionFirelogPublisher, "sessionFirelogPublisher");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(sessionDataStore, "sessionDataStore");
        Intrinsics.checkNotNullParameter(processDataManager, "processDataManager");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.f26344a = sessionsSettings;
        this.f26345b = sessionGenerator;
        this.f26346c = sessionFirelogPublisher;
        this.f26347d = timeProvider;
        this.f26348e = sessionDataStore;
        this.f26349f = processDataManager;
        this.f26350g = backgroundDispatcher;
        d1 d1Var = d1.f26308b;
        this.k = "";
        n50.e0.u(n50.e0.b(backgroundDispatcher), null, null, new c1(this, null, 0), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public static final Object a(g1 g1Var, String str, d1 d1Var, t40.c cVar) {
        f1 f1Var;
        if (cVar instanceof f1) {
            f1Var = (f1) cVar;
            int i11 = f1Var.f26335f;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                f1Var.f26335f = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                f1Var = new f1(g1Var, cVar);
            }
        } else {
            f1Var = new f1(g1Var, cVar);
        }
        Object objB = f1Var.f26333d;
        u40.a aVar = u40.a.f40975b;
        int i12 = f1Var.f26335f;
        if (i12 == 0) {
            sc.b(objB);
            if (Intrinsics.areEqual(g1Var.k, str)) {
                return o40.w.f31517a;
            }
            g1Var.k = str;
            lg.c cVar2 = lg.c.f27706a;
            f1Var.f26331b = str;
            f1Var.f26332c = d1Var;
            f1Var.f26335f = 1;
            objB = cVar2.b(f1Var);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d1Var = f1Var.f26332c;
            str = f1Var.f26331b;
            sc.b(objB);
        }
        for (yd.j jVar : ((Map) objB).values()) {
            lg.e eVar = new lg.e(str);
            jVar.getClass();
            Objects.toString(eVar);
            Log.isLoggable("FirebaseCrashlytics", 3);
            yd.i iVar = jVar.f46229b;
            synchronized (iVar) {
                try {
                    if (!Objects.equals(iVar.f46227c, str)) {
                        ee.d dVar = iVar.f46225a;
                        String str2 = iVar.f46226b;
                        if (str2 != null) {
                            try {
                                dVar.d(str2, "aqs.".concat(str)).createNewFile();
                            } catch (IOException unused) {
                            }
                        }
                        iVar.f46227c = str;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            int iOrdinal = d1Var.ordinal();
            if (iOrdinal == 0) {
                lg.d.f27708b.toString();
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                lg.d.f27708b.toString();
            }
        }
        return o40.w.f31517a;
    }

    public final void b() {
        this.f26352i = false;
        if (this.f26351h == null) {
            return;
        }
        this.f26349f.a();
        n50.e0.u(n50.e0.b(this.f26350g), null, null, new c1(this, null, 1), 3);
    }

    public final void c() {
        this.f26352i = true;
        k0 k0Var = this.f26351h;
        if (k0Var == null) {
            this.f26353j = true;
            return;
        }
        t40.c cVar = null;
        if (k0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localSessionData");
            k0Var = null;
        }
        this.f26349f.a();
        if (e(k0Var) || d(k0Var)) {
            n50.e0.u(n50.e0.b(this.f26350g), null, null, new c5.c(this, k0Var, cVar, 14), 3);
        }
    }

    public final boolean d(k0 k0Var) {
        Map processDataMap = k0Var.f26397c;
        boolean z5 = true;
        f0 f0Var = this.f26349f;
        if (processDataMap == null) {
            f0Var.a();
            return true;
        }
        f0Var.getClass();
        Intrinsics.checkNotNullParameter(processDataMap, "processDataMap");
        d0 d0Var = (d0) processDataMap.get(f0Var.a());
        if (d0Var != null && d0Var.f26306a == f0Var.f26327c && Intrinsics.areEqual(d0Var.f26307b, (String) f0Var.f26328d.getValue())) {
            z5 = false;
        }
        if (z5) {
            f0Var.a();
        }
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0050  */
    /* JADX WARN: Code duplicated, block: B:13:0x005b  */
    /* JADX WARN: Code duplicated, block: B:18:0x006e  */
    public final boolean e(k0 k0Var) {
        l50.b bVarB;
        long jE;
        k1 time = k0Var.f26396b;
        p0 p0Var = k0Var.f26395a;
        boolean z5 = false;
        if (time == null) {
            String str = p0Var.f26417a;
            return false;
        }
        k1 k1VarA = this.f26347d.a();
        Intrinsics.checkNotNullParameter(time, "time");
        l50.a aVar = l50.b.f27100c;
        long jF = l50.d.f(k1VarA.f26398a - time.f26398a, l50.e.MILLISECONDS);
        ng.k kVar = this.f26344a;
        l50.b bVarB2 = kVar.f30749a.b();
        if (bVarB2 != null) {
            jE = bVarB2.f27104b;
            if (jE <= 0 || l50.b.f(jE)) {
                bVarB = kVar.f30750b.b();
                if (bVarB != null) {
                    jE = bVarB.f27104b;
                    if (jE > 0 || l50.b.f(jE)) {
                        jE = l50.d.e(30, l50.e.MINUTES);
                    }
                } else {
                    jE = l50.d.e(30, l50.e.MINUTES);
                }
            }
        } else {
            bVarB = kVar.f30750b.b();
            if (bVarB != null) {
                jE = bVarB.f27104b;
                if (jE > 0) {
                    jE = l50.d.e(30, l50.e.MINUTES);
                } else {
                    jE = l50.d.e(30, l50.e.MINUTES);
                }
            } else {
                jE = l50.d.e(30, l50.e.MINUTES);
            }
        }
        if (l50.b.c(jF, jE) > 0) {
            z5 = true;
        }
        if (z5) {
            String str2 = p0Var.f26417a;
        }
        return z5;
    }
}
