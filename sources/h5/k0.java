package h5;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_vision_digital_ink.ia;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import io.realm.internal.OsList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import na.ie;
import na.rc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f21906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f21907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f21908c;

    public k0() {
        this.f21908c = new AtomicInteger(0);
        this.f21907b = new AtomicBoolean(false);
        this.f21906a = new ae.s(17);
    }

    public r5.j a() {
        ((a0) this.f21906a).a();
        return ((AtomicBoolean) this.f21907b).compareAndSet(false, true) ? (r5.j) ((o40.l) this.f21908c).getValue() : h();
    }

    public abstract void b(Object obj);

    public h6.l0 c() {
        h6.l0 l0VarD = d();
        h6.f fVar = ((p6.p) this.f21907b).f34384j;
        boolean z5 = !fVar.f22085i.isEmpty() || fVar.f22081e || fVar.f22079c || fVar.f22080d;
        p6.p pVar = (p6.p) this.f21907b;
        if (pVar.f34390q) {
            if (z5) {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
            }
            if (pVar.f34381g > 0) {
                throw new IllegalArgumentException("Expedited jobs cannot be delayed");
            }
        }
        String str = pVar.f34397x;
        if (str == null) {
            List listG = k50.r.G(pVar.f34377c, new String[]{"."}, 6);
            String strS = listG.size() == 1 ? (String) listG.get(0) : (String) p40.p.E(listG);
            if (strS.length() > 127) {
                strS = k50.s.S(127, strS);
            }
            pVar.f34397x = strS;
        } else if (str.length() > 127) {
            ((p6.p) this.f21907b).f34397x = k50.s.S(127, str);
        }
        UUID id2 = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(id2, "randomUUID(...)");
        Intrinsics.checkNotNullParameter(id2, "id");
        this.f21906a = id2;
        String newId = id2.toString();
        Intrinsics.checkNotNullExpressionValue(newId, "toString(...)");
        p6.p other = (p6.p) this.f21907b;
        Intrinsics.checkNotNullParameter(newId, "newId");
        Intrinsics.checkNotNullParameter(other, "other");
        this.f21907b = new p6.p(newId, other.f34376b, other.f34377c, other.f34378d, new h6.j(other.f34379e), new h6.j(other.f34380f), other.f34381g, other.f34382h, other.f34383i, new h6.f(other.f34384j), other.k, other.f34385l, other.f34386m, other.f34387n, other.f34388o, other.f34389p, other.f34390q, other.f34391r, other.f34392s, other.f34394u, other.f34395v, other.f34396w, other.f34397x, other.f34398y, 524288);
        return l0VarD;
    }

    public abstract h6.l0 d();

    public Task e(Executor executor, Callable callable, CancellationToken cancellationToken) {
        p9.e0.j(((AtomicInteger) this.f21908c).get() > 0);
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        ((ae.s) this.f21906a).q(new ia(this, cancellationToken, cancellationTokenSource, callable, taskCompletionSource, 5), new j.l(executor, cancellationToken, cancellationTokenSource, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void f(int i11) {
        OsList osList = (OsList) this.f21907b;
        long jW = osList.W();
        int i12 = jW < 2147483647L ? (int) jW : Integer.MAX_VALUE;
        if (i11 < 0 || i12 < i11) {
            StringBuilder sbM = a2.b.m(i11, "Invalid index ", ", size is ");
            sbM.append(osList.W());
            throw new IndexOutOfBoundsException(sbM.toString());
        }
    }

    public abstract void g(Object obj);

    public r5.j h() {
        String sql = i();
        a0 a0Var = (a0) this.f21906a;
        a0Var.getClass();
        Intrinsics.checkNotNullParameter(sql, "sql");
        a0Var.a();
        a0Var.b();
        return a0Var.l().k0().S(sql);
    }

    public abstract String i();

    public abstract Object j(int i11);

    public abstract k0 k();

    public void l(int i11) {
        ((OsList) this.f21907b).z(i11);
    }

    public abstract void m(int i11, Object obj);

    public abstract void n();

    public abstract void o();

    public void p(r5.j statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        if (statement == ((r5.j) ((o40.l) this.f21908c).getValue())) {
            ((AtomicBoolean) this.f21907b).set(false);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public k0 q(long j11) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        ((p6.p) this.f21907b).f34381g = timeUnit.toMillis(j11);
        if (LongCompanionObject.MAX_VALUE - System.currentTimeMillis() > ((p6.p) this.f21907b).f34381g) {
            return k();
        }
        throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
    }

    public void r(int i11) {
        ((OsList) this.f21907b).Q(i11);
    }

    public abstract void s(int i11, Object obj);

    public void t(Executor executor) {
        p9.e0.j(((AtomicInteger) this.f21908c).get() > 0);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((ae.s) this.f21906a).q(new r70.x(28, this, taskCompletionSource), executor);
        taskCompletionSource.getTask();
    }

    public k0(String str, Rect rect, List list, String str2) {
        this.f21906a = str;
        this.f21907b = new Rect(rect);
        Point[] pointArr = new Point[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            pointArr[i11] = new Point((Point) list.get(i11));
        }
        this.f21908c = str2;
    }

    public k0(ae.s sVar) {
        this.f21908c = new AtomicInteger(0);
        this.f21907b = new AtomicBoolean(false);
        this.f21906a = sVar;
    }

    public k0(a0 database) {
        Intrinsics.checkNotNullParameter(database, "database");
        this.f21906a = database;
        this.f21907b = new AtomicBoolean(false);
        this.f21908c = rc.b(new androidx.lifecycle.w0(this, 9));
    }

    public k0(io.realm.e eVar, OsList osList, Class cls) {
        this.f21906a = eVar;
        this.f21908c = cls;
        this.f21907b = osList;
    }

    public k0(Class workerClass) {
        Intrinsics.checkNotNullParameter(workerClass, "workerClass");
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        this.f21906a = uuidRandomUUID;
        String id2 = ((UUID) this.f21906a).toString();
        Intrinsics.checkNotNullExpressionValue(id2, "toString(...)");
        String workerClassName_ = workerClass.getName();
        Intrinsics.checkNotNullExpressionValue(workerClassName_, "getName(...)");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(workerClassName_, "workerClassName_");
        this.f21907b = new p6.p(id2, (h6.i0) null, workerClassName_, (String) null, (h6.j) null, (h6.j) null, 0L, 0L, 0L, (h6.f) null, 0, (h6.a) null, 0L, 0L, 0L, 0L, false, (h6.f0) null, 0, 0L, 0, 0, (String) null, (Boolean) null, 33554426);
        String name = workerClass.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.f21908c = ie.b(name);
    }
}
