package ng;

import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import na.sc;
import o40.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f30749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f30750b;

    public k(p localOverrideSettings, p remoteSettings) {
        Intrinsics.checkNotNullParameter(localOverrideSettings, "localOverrideSettings");
        Intrinsics.checkNotNullParameter(remoteSettings, "remoteSettings");
        this.f30749a = localOverrideSettings;
        this.f30750b = remoteSettings;
    }

    public final double a() {
        Double d11 = this.f30749a.d();
        if (d11 != null) {
            double dDoubleValue = d11.doubleValue();
            if (0.0d <= dDoubleValue && dDoubleValue <= 1.0d) {
                return dDoubleValue;
            }
        }
        Double d12 = this.f30750b.d();
        if (d12 != null) {
            double dDoubleValue2 = d12.doubleValue();
            if (0.0d <= dDoubleValue2 && dDoubleValue2 <= 1.0d) {
                return dDoubleValue2;
            }
        }
        return 1.0d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Object b(v40.c cVar) {
        j jVar;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i11 = jVar.f30748d;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                jVar.f30748d = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object obj = jVar.f30746b;
        u40.a aVar = u40.a.f40975b;
        int i12 = jVar.f30748d;
        if (i12 == 0) {
            sc.b(obj);
            jVar.f30748d = 1;
            if (this.f30749a.c(jVar) == aVar) {
            }
        }
        if (i12 == 1) {
            sc.b(obj);
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sc.b(obj);
        }
        jVar.f30748d = 2;
        return this.f30750b.c(jVar) == aVar ? aVar : w.f31517a;
    }
}
