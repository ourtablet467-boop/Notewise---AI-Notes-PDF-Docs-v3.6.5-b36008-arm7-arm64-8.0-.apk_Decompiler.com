package dl;

import com.huawei.agconnect.config.naP.hQxdeJovh;
import io.realm.internal.OsResults;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import la.h7;
import na.sc;
import oa.w0;
import p40.p;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f17006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f17008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f17009d;

    public j(c7.d osTopLevelFields, c7.c osPerEventFields) {
        Intrinsics.checkNotNullParameter(osTopLevelFields, "osTopLevelFields");
        Intrinsics.checkNotNullParameter(osPerEventFields, "osPerEventFields");
        this.f17006a = osTopLevelFields;
        this.f17007b = osPerEventFields;
        this.f17008c = new Object();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Object a(j jVar, v40.c cVar) {
        g frame;
        if (cVar instanceof g) {
            frame = (g) cVar;
            int i11 = frame.f16997d;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                frame.f16997d = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                frame = new g(jVar, cVar);
            }
        } else {
            frame = new g(jVar, cVar);
        }
        Object objE = frame.f16995b;
        Object obj = u40.a.f40975b;
        int i12 = frame.f16997d;
        if (i12 == 0) {
            sc.b(objE);
            frame.f16997d = 1;
            objE = jVar.e(frame);
            if (objE == obj) {
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sc.b(objE);
            return objE;
        }
        sc.b(objE);
        x20.m mVar = ((t20.d) objE).f39745e.f39738b;
        frame.f16997d = 2;
        t40.k kVar = new t40.k(w0.b(frame));
        u20.b bVarL = mVar.f44895b.f44879d.L();
        bVarL.c(10L, TimeUnit.SECONDS);
        kVar.resumeWith(bVarL);
        Object objB = kVar.b();
        if (objB == obj) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objB == obj ? obj : objB;
    }

    public abstract Object b(int i11);

    public abstract Object c(int i11, OsResults osResults);

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public Object e(v40.c cVar) {
        i iVar;
        j jVar;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i11 = iVar.f17005e;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                iVar.f17005e = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                iVar = new i(this, cVar);
            }
        } else {
            iVar = new i(this, cVar);
        }
        Object objC = iVar.f17003c;
        u40.a aVar = u40.a.f40975b;
        int i12 = iVar.f17005e;
        if (i12 == 0) {
            sc.b(objC);
            c7.d dVar = (c7.d) this.f17006a;
            iVar.f17002b = this;
            iVar.f17005e = 1;
            objC = dVar.C(iVar);
            if (objC == aVar) {
                return aVar;
            }
            jVar = this;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jVar = iVar.f17002b;
            sc.b(objC);
        }
        Map map = (Map) objC;
        synchronized (jVar.f17008c) {
            try {
                t20.d dVar2 = (t20.d) jVar.f17009d;
                if (dVar2 != null) {
                    return dVar2;
                }
                t20.d dVarF = jVar.f(map);
                jVar.f17009d = dVarF;
                return dVarF;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract t20.d f(Map map);

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Object d(j jVar, v40.c cVar) {
        h hVar;
        if (cVar instanceof h) {
            hVar = (h) cVar;
            int i11 = hVar.f17001e;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                hVar.f17001e = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                hVar = new h(jVar, cVar);
            }
        } else {
            hVar = new h(jVar, cVar);
        }
        Object objE = hVar.f16999c;
        u40.a aVar = u40.a.f40975b;
        int i12 = hVar.f17001e;
        if (i12 == 0) {
            sc.b(objE);
            hVar.f16998b = jVar;
            hVar.f17001e = 1;
            objE = jVar.e(hVar);
            if (objE == aVar) {
                return aVar;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jVar = hVar.f16998b;
            sc.b(objE);
        }
        h10.e eVarA = ((t20.d) objE).f39745e.f39738b.b("loggerBuilder").build().a();
        Intrinsics.checkNotNullExpressionValue(eVarA, "logRecordBuilder(...)");
        c7.c cVar2 = (c7.c) jVar.f17007b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        String string = uuidRandomUUID.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        linkedHashMap.put("log.record.uid", string);
        f fVar = (f) cVar2.f4150c;
        h7.a(linkedHashMap, "ossdk.app_id", fVar.getAppId());
        h7.a(linkedHashMap, "ossdk.onesignal_id", fVar.getOnesignalId());
        h7.a(linkedHashMap, "ossdk.push_subscription_id", fVar.getPushSubscriptionId());
        linkedHashMap.put("app.state", fVar.getAppState());
        linkedHashMap.put("process.uptime", String.valueOf(fVar.getProcessUptime()));
        linkedHashMap.put("thread.name", fVar.getCurrentThreadName());
        List enabledFeatureFlags = fVar.getEnabledFeatureFlags();
        if (!enabledFeatureFlags.isEmpty()) {
            linkedHashMap.put("ossdk.feature_flags", p.D(p.K(enabledFeatureFlags), ",", null, null, null, 62));
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap(...)");
        Intrinsics.checkNotNullParameter(eVarA, "<this>");
        Intrinsics.checkNotNullParameter(mapUnmodifiableMap, hQxdeJovh.sDTNtgrdsvdE);
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            String str = (String) entry.getKey();
            eVarA.c(g10.d.a(b10.d.f2069b, str), (String) entry.getValue());
        }
        return eVarA;
    }

    public j(io.realm.e eVar, OsResults osResults, Class cls, String str) {
        this.f17006a = eVar;
        this.f17007b = osResults;
        this.f17008c = cls;
        this.f17009d = str;
    }
}
