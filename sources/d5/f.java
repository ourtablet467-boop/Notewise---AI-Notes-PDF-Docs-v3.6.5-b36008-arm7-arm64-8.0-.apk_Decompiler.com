package d5;

import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;
import androidx.lifecycle.q;
import kotlin.jvm.internal.Intrinsics;
import la.l6;
import n50.e0;
import n50.n;
import o40.w;
import oa.w0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class f extends l6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MeasurementManager f16562a;

    public f(MeasurementManager mMeasurementManager) {
        Intrinsics.checkNotNullParameter(mMeasurementManager, "mMeasurementManager");
        this.f16562a = mMeasurementManager;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Object h(f fVar, a aVar, t40.c<? super w> cVar) {
        new n(1, w0.b(cVar)).s();
        MeasurementManager measurementManager = fVar.f16562a;
        throw null;
    }

    public static Object i(f fVar, t40.c<? super Integer> frame) {
        n nVar = new n(1, w0.b(frame));
        nVar.s();
        fVar.f16562a.getMeasurementApiStatus(new e(0), new r0.b(nVar));
        Object objR = nVar.r();
        if (objR == u40.a.f40975b) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR;
    }

    public static Object j(f fVar, Uri uri, InputEvent inputEvent, t40.c<? super w> frame) {
        n nVar = new n(1, w0.b(frame));
        nVar.s();
        fVar.f16562a.registerSource(uri, inputEvent, new e(0), new r0.b(nVar));
        Object objR = nVar.r();
        u40.a aVar = u40.a.f40975b;
        if (objR == aVar) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR == aVar ? objR : w.f31517a;
    }

    public static Object k(f fVar, g gVar, t40.c<? super w> cVar) {
        Object objH = e0.h(new q(fVar, null, 1), cVar);
        return objH == u40.a.f40975b ? objH : w.f31517a;
    }

    public static Object l(f fVar, Uri uri, t40.c<? super w> frame) {
        n nVar = new n(1, w0.b(frame));
        nVar.s();
        fVar.f16562a.registerTrigger(uri, new e(0), new r0.b(nVar));
        Object objR = nVar.r();
        u40.a aVar = u40.a.f40975b;
        if (objR == aVar) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR == aVar ? objR : w.f31517a;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Object m(f fVar, h hVar, t40.c<? super w> cVar) {
        new n(1, w0.b(cVar)).s();
        MeasurementManager measurementManager = fVar.f16562a;
        throw null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Object n(f fVar, i iVar, t40.c<? super w> cVar) {
        new n(1, w0.b(cVar)).s();
        MeasurementManager measurementManager = fVar.f16562a;
        throw null;
    }

    @Override // la.l6
    public Object a(a aVar, t40.c<? super w> cVar) {
        return h(this, aVar, cVar);
    }

    @Override // la.l6
    public Object b(t40.c<? super Integer> cVar) {
        return i(this, cVar);
    }

    @Override // la.l6
    public Object c(Uri uri, InputEvent inputEvent, t40.c<? super w> cVar) {
        return j(this, uri, inputEvent, cVar);
    }

    @Override // la.l6
    public Object d(g gVar, t40.c<? super w> cVar) {
        return k(this, gVar, cVar);
    }

    @Override // la.l6
    public Object e(Uri uri, t40.c<? super w> cVar) {
        return l(this, uri, cVar);
    }

    @Override // la.l6
    public Object f(h hVar, t40.c<? super w> cVar) {
        return m(this, hVar, cVar);
    }

    @Override // la.l6
    public Object g(i iVar, t40.c<? super w> cVar) {
        return n(this, iVar, cVar);
    }
}
