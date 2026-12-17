package v1;

import android.os.Handler;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicInteger f42001f = new AtomicInteger();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f42002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d50.a f42003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f42004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f42005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f42006e;

    public m() {
        i eglSpecFactory = i.f41994c;
        Intrinsics.checkNotNullParameter(eglSpecFactory, "eglSpecFactory");
        j eglConfigFactory = j.f41997b;
        Intrinsics.checkNotNullParameter(eglConfigFactory, "eglConfigFactory");
        this.f42002a = eglSpecFactory;
        this.f42003b = eglConfigFactory;
        this.f42005d = new ArrayList();
        this.f42006e = new HashSet();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0074  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void c(m mVar) {
        HashSet hashSet = mVar.f42006e;
        Intrinsics.checkNotNullParameter("GLThread", DiagnosticsEntry.NAME_KEY);
        if (mVar.f42004c == null) {
            int i11 = r.f42022i;
            Intrinsics.checkNotNullParameter("starting thread...", RemoteMessageConst.MessageBody.MSG);
            r rVar = new r(mVar.f42003b, mVar.f42002a);
            rVar.start();
            if (!hashSet.isEmpty()) {
                ArrayList callbacks = new ArrayList(hashSet);
                Intrinsics.checkNotNullParameter(callbacks, "callbacks");
                Handler handler = rVar.f42028g;
                if (handler == null) {
                    throw new IllegalStateException("Did you forget to call GLThread.start()?");
                }
                if (!rVar.f42025d.get()) {
                    handler.post(new t2.q(14, rVar, callbacks));
                }
            }
            mVar.f42004c = rVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x005d  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void d(m mVar) {
        mVar.getClass();
        int i11 = r.f42022i;
        Intrinsics.checkNotNullParameter("stopping thread...", RemoteMessageConst.MessageBody.MSG);
        ArrayList arrayList = mVar.f42005d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        r rVar = mVar.f42004c;
        if (rVar != null) {
            t2.q qVar = new t2.q(12, arrayList2, mVar);
            AtomicBoolean atomicBoolean = rVar.f42025d;
            Handler handler = rVar.f42028g;
            if (handler == null) {
                throw new IllegalStateException("Did you forget to call GLThread.start()?");
            }
            if (!atomicBoolean.get()) {
                handler.post(new t2.q(15, rVar, qVar));
                atomicBoolean.set(true);
            }
        }
        mVar.f42004c = null;
        arrayList.clear();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        r rVar = this.f42004c;
        if (rVar != null) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            Handler handler = rVar.f42028g;
            if (handler == null) {
                throw new IllegalStateException("Did you forget to call GLThread.start()?");
            }
            if (!rVar.f42025d.get()) {
                handler.post(runnable);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b(k callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callback");
        this.f42006e.add(callbacks);
        r rVar = this.f42004c;
        if (rVar != null) {
            Intrinsics.checkNotNullParameter(callbacks, "callbacks");
            Handler handler = rVar.f42028g;
            if (handler == null) {
                throw new IllegalStateException("Did you forget to call GLThread.start()?");
            }
            if (!rVar.f42025d.get()) {
                handler.post(new n(rVar, callbacks, 0));
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void e(k callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callback");
        this.f42006e.remove(callbacks);
        r rVar = this.f42004c;
        if (rVar != null) {
            Intrinsics.checkNotNullParameter(callbacks, "callbacks");
            Handler handler = rVar.f42028g;
            if (handler == null) {
                throw new IllegalStateException("Did you forget to call GLThread.start()?");
            }
            if (!rVar.f42025d.get()) {
                handler.post(new n(rVar, callbacks, 1));
            }
        }
    }
}
