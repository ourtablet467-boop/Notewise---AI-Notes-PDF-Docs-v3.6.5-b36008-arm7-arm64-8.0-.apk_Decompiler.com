package kg;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v0 implements s0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final double f26447f = Math.random();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f26448g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dd.h f26449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kf.e f26450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ng.k f26451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f26452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t40.i f26453e;

    public v0(dd.h firebaseApp, kf.e firebaseInstallations, ng.k sessionSettings, l eventGDTLogger, t40.i backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(firebaseInstallations, "firebaseInstallations");
        Intrinsics.checkNotNullParameter(sessionSettings, "sessionSettings");
        Intrinsics.checkNotNullParameter(eventGDTLogger, "eventGDTLogger");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.f26449a = firebaseApp;
        this.f26450b = firebaseInstallations;
        this.f26451c = sessionSettings;
        this.f26452d = eventGDTLogger;
        this.f26453e = backgroundDispatcher;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00de  */
    /* JADX WARN: Code duplicated, block: B:51:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final Object a(v0 v0Var, v40.c cVar) {
        u0 u0Var;
        Boolean boolA;
        ng.k kVar = v0Var.f26451c;
        if (cVar instanceof u0) {
            u0Var = (u0) cVar;
            int i11 = u0Var.f26445d;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                u0Var.f26445d = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                u0Var = new u0(v0Var, cVar);
            }
        } else {
            u0Var = new u0(v0Var, cVar);
        }
        Object objB = u0Var.f26443b;
        u40.a aVar = u40.a.f40975b;
        int i12 = u0Var.f26445d;
        boolean zBooleanValue = true;
        if (i12 == 0) {
            sc.b(objB);
            lg.c cVar2 = lg.c.f27706a;
            u0Var.f26445d = 1;
            objB = cVar2.b(u0Var);
            if (objB == aVar) {
            }
            return aVar;
        }
        if (i12 == 1) {
            sc.b(objB);
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sc.b(objB);
        }
        boolA = kVar.f30749a.a();
        if (boolA != null || (boolA = kVar.f30750b.a()) != null) {
            zBooleanValue = boolA.booleanValue();
        }
        if (zBooleanValue) {
            return f26447f <= kVar.a() ? Boolean.TRUE : Boolean.FALSE;
        }
        return Boolean.FALSE;
        Collection collectionValues = ((Map) objB).values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            do {
                if (it.hasNext()) {
                }
            } while (!((yd.j) it.next()).f46228a.c());
            u0Var.f26445d = 2;
            if (kVar.b(u0Var) == aVar) {
                return aVar;
            }
            boolA = kVar.f30749a.a();
            if (boolA != null) {
                if (zBooleanValue) {
                    return Boolean.FALSE;
                }
                if (f26447f <= kVar.a()) {
                }
            }
            zBooleanValue = boolA.booleanValue();
            if (zBooleanValue) {
                return Boolean.FALSE;
            }
            if (f26447f <= kVar.a()) {
            }
        }
        return Boolean.FALSE;
    }
}
