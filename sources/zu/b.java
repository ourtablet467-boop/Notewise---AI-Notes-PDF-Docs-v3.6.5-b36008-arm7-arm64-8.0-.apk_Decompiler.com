package zu;

import at.t0;
import at.x0;
import av.d;
import av.e;
import com.google.common.util.concurrent.j0;
import com.google.common.util.concurrent.k0;
import com.google.common.util.concurrent.m0;
import java.time.Duration;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Duration f48072h = Duration.ofMillis(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bq.a f48073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k0 f48074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f48075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f48076d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f48077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m0 f48078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t0 f48079g;

    public b(bq.a aVar, k0 k0Var, j0 j0Var) {
        this.f48073a = aVar;
        this.f48074b = k0Var;
        this.f48075c = j0Var;
    }

    public final boolean a(x0 x0Var, boolean z5) {
        if (this.f48077e == null) {
            return true;
        }
        this.f48073a.a(x0Var.f1637e, x0Var.f1641i, x0Var.f1642j, x0Var.c(), x0Var.b(), x0Var.f1635c, 0);
        e eVar = this.f48077e;
        if (eVar instanceof av.a) {
            this.f48076d.add((av.a) eVar);
            this.f48077e = null;
            return false;
        }
        if (eVar instanceof d) {
            d dVar = (d) eVar;
            dVar.c();
            m0 m0Var = this.f48078f;
            if (m0Var != null) {
                m0Var.cancel(true);
                this.f48078f = null;
            }
            if (!z5) {
                this.f48078f = this.f48074b.e(new a(this, dVar, 0), Duration.ofSeconds(0L), f48072h);
                return false;
            }
        } else if (eVar instanceof av.b) {
            t0 t0Var = this.f48079g;
            if (t0Var != null) {
                t0Var.f1591a.h(new at.m0(4, 0));
            }
            this.f48077e = null;
            return true;
        }
        return false;
    }
}
