package ay;

import cy.k6;
import cy.m6;
import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Stream;
import oa.nb;
import uc.c2;
import uc.e5;
import uc.h2;
import xy.q2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m6 f1829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k6 f1830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h2 f1831g;

    public e(String str, String str2, String str3, long j11, m6 m6Var, k6 k6Var, h2 h2Var) {
        this.f1825a = str;
        this.f1826b = str2;
        this.f1827c = str3;
        this.f1828d = j11;
        this.f1830f = k6Var;
        this.f1829e = m6Var;
        this.f1831g = h2Var;
    }

    public final h2 a() {
        Stream streamFilter = this.f1831g.stream().map(new ap.e(12)).filter(new yn.d(24));
        int i11 = h2.f41204c;
        return (h2) streamFilter.collect(uc.b0.f41129b);
    }

    public final bo.b0 b(long j11, String str) {
        bo.c0 c0VarX = bo.d0.x();
        c0VarX.o(this.f1830f);
        e5 it = this.f1831g.iterator();
        loop0: while (true) {
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                d0 d0Var = (d0) it.next();
                String str2 = d0Var.f1824c;
                if (str2 != null) {
                    c0VarX.m(str2);
                } else {
                    String str3 = d0Var.f1823b;
                    if (str3 != null) {
                        c0VarX.n(str3);
                    }
                }
            }
        }
        m6 m6Var = this.f1829e;
        if (m6Var != null) {
            c0VarX.p(nb.v(m6Var));
        }
        bo.a0 a0VarS = bo.b0.s();
        a0VarS.m(this.f1825a);
        a0VarS.p(str);
        a0VarS.o(this.f1826b);
        a0VarS.q(this.f1827c);
        a0VarS.j(this.f1828d);
        a0VarS.n(j11);
        a0VarS.l((bo.d0) c0VarX.m19build());
        return (bo.b0) a0VarS.m19build();
    }

    public final co.l c(long j11, String str) {
        co.l lVar = new co.l();
        lVar.f4396b = this.f1825a;
        lVar.f4397c = str;
        lVar.f4398d = this.f1826b;
        lVar.f4399e = this.f1827c;
        bo.c0 c0VarX = bo.d0.x();
        c0VarX.o(this.f1830f);
        h2 h2Var = this.f1831g;
        int i11 = 24;
        Stream streamFilter = h2Var.stream().map(new ap.e(12)).filter(new yn.d(i11));
        int i12 = h2.f41204c;
        Collector collector = uc.b0.f41129b;
        c0VarX.j((Iterable) streamFilter.collect(collector));
        c0VarX.l((Iterable) h2Var.stream().map(new ap.e(15)).filter(new yn.d(i11)).collect(collector));
        m6 m6Var = this.f1829e;
        if (m6Var != null) {
            c0VarX.p(nb.v(m6Var));
        }
        lVar.r(((bo.d0) c0VarX.m19build()).toByteArray());
        lVar.f4400f = this.f1828d;
        lVar.f4401g = j11;
        return lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f1825a, ((e) obj).f1825a);
    }

    public final int hashCode() {
        return Objects.hash(this.f1825a);
    }

    public e(q2 q2Var, String str, String str2, long j11) {
        this.f1825a = q2Var.getId();
        this.f1826b = str;
        this.f1827c = str2;
        this.f1828d = j11;
        this.f1830f = q2Var.u();
        if (q2Var.w()) {
            this.f1829e = nb.o(q2Var.v());
        } else {
            this.f1829e = null;
        }
        c2 c2Var = new c2(0);
        Stream map = q2Var.s().stream().map(new ap.e(13));
        int i11 = h2.f41204c;
        Collector collector = uc.b0.f41129b;
        c2Var.b((Iterable) map.collect(collector));
        c2Var.b((Iterable) q2Var.t().stream().map(new ap.e(14)).collect(collector));
        this.f1831g = c2Var.f();
    }

    public e(co.l lVar) {
        bo.d0 d0VarU;
        this.f1825a = lVar.h();
        this.f1826b = lVar.m();
        this.f1827c = lVar.o();
        this.f1828d = lVar.i();
        try {
            d0VarU = bo.d0.z(lVar.j());
        } catch (Throwable unused) {
            d0VarU = bo.d0.u();
        }
        if (d0VarU.w()) {
            this.f1829e = nb.o(d0VarU.v());
        } else {
            this.f1829e = null;
        }
        this.f1830f = d0VarU.t();
        c2 c2Var = new c2(0);
        Stream map = d0VarU.r().stream().map(new ap.e(13));
        int i11 = h2.f41204c;
        Collector collector = uc.b0.f41129b;
        c2Var.b((Iterable) map.collect(collector));
        c2Var.b((Iterable) d0VarU.s().stream().map(new ap.e(14)).collect(collector));
        this.f1831g = c2Var.f();
    }

    public e(ao.p pVar) {
        bo.d0 d0VarU;
        this.f1825a = pVar.getId();
        this.f1826b = pVar.getNoteId();
        this.f1827c = pVar.getPageId();
        this.f1828d = pVar.getCreationTimestamp().getTime();
        re.d groupData = pVar.getGroupData();
        try {
            d0VarU = bo.d0.z(groupData == null ? new byte[0] : groupData.f38091b.u());
        } catch (Throwable unused) {
            d0VarU = bo.d0.u();
        }
        if (d0VarU.w()) {
            this.f1829e = nb.o(d0VarU.v());
        } else {
            this.f1829e = null;
        }
        this.f1830f = d0VarU.t();
        c2 c2Var = new c2(0);
        Stream map = d0VarU.r().stream().map(new ap.e(13));
        int i11 = h2.f41204c;
        Collector collector = uc.b0.f41129b;
        c2Var.b((Iterable) map.collect(collector));
        c2Var.b((Iterable) d0VarU.s().stream().map(new ap.e(14)).collect(collector));
        this.f1831g = c2Var.f();
    }
}
