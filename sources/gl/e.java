package gl;

import a30.f;
import com.huawei.hms.network.embedded.c4;
import dl.m;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import la.c8;
import n50.e0;
import na.sc;
import o40.w;
import v40.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f20625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.onesignal.debug.internal.logging.otel.android.c f20626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.onesignal.debug.internal.logging.otel.android.a f20627c;

    public e(m openTelemetryRemote, com.onesignal.debug.internal.logging.otel.android.c platformProvider, com.onesignal.debug.internal.logging.otel.android.a logger) {
        Intrinsics.checkNotNullParameter(openTelemetryRemote, "openTelemetryRemote");
        Intrinsics.checkNotNullParameter(platformProvider, "platformProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f20625a = openTelemetryRemote;
        this.f20626b = platformProvider;
        this.f20627c = logger;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Object a(v40.c cVar) {
        d dVar;
        e eVar;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i11 = dVar.f20624e;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                dVar.f20624e = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object obj = dVar.f20622c;
        u40.a aVar = u40.a.f40975b;
        int i12 = dVar.f20624e;
        if (i12 == 0) {
            sc.b(obj);
            com.onesignal.debug.internal.logging.otel.android.c cVar2 = this.f20626b;
            Iterator it = c8.a(cVar2.getMinFileAgeForReadMillis(), cVar2.getCrashStoragePath()).f56b.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            b(it);
            long minFileAgeForReadMillis = cVar2.getMinFileAgeForReadMillis();
            dVar.f20621b = this;
            dVar.f20624e = 1;
            if (e0.i(minFileAgeForReadMillis, dVar) == aVar) {
                return aVar;
            }
            eVar = this;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar = dVar.f20621b;
            sc.b(obj);
        }
        com.onesignal.debug.internal.logging.otel.android.c cVar3 = eVar.f20626b;
        Iterator it2 = c8.a(cVar3.getMinFileAgeForReadMillis(), cVar3.getCrashStoragePath()).f56b.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        eVar.b(it2);
        return w.f31517a;
    }

    public final void b(Iterator it) {
        f fVar = (f) this.f20625a.f17015g.getValue();
        boolean z5 = false;
        while (it.hasNext() && !z5) {
            u20.b bVarO = fVar.o((Collection) it.next());
            com.onesignal.debug.internal.logging.otel.android.a aVar = this.f20627c;
            aVar.debug("Sending OneSignal crash report");
            bVarO.c(30L, TimeUnit.SECONDS);
            z5 = !bVarO.b();
            aVar.debug("Done OneSignal crash report, failed: " + z5);
        }
    }

    public final Object c(i iVar) {
        String remoteLogLevel = this.f20626b.getRemoteLogLevel();
        w wVar = w.f31517a;
        com.onesignal.debug.internal.logging.otel.android.a aVar = this.f20627c;
        if (remoteLogLevel != null && !Intrinsics.areEqual(remoteLogLevel, "NONE")) {
            aVar.info("OtelCrashUploader: starting");
            Object objA = a(iVar);
            return objA == u40.a.f40975b ? objA : wVar;
        }
        aVar.info("OtelCrashUploader: remote logging disabled (level: " + remoteLogLevel + c4.f11940l);
        return wVar;
    }
}
