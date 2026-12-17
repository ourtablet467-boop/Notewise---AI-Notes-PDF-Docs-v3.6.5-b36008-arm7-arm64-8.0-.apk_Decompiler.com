package f00;

import cy.ppZw.ESQJm;
import io.grpc.StatusException;
import io.grpc.StatusRuntimeException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f18813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k1 f18814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k1 f18815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k1 f18816g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k1 f18817h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k1 f18818i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k1 f18819j;
    public static final k1 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k1 f18820l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final k1 f18821m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final k1 f18822n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final w0 f18823o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final w0 f18824p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f18825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f18827c;

    static {
        TreeMap treeMap = new TreeMap();
        for (j1 j1Var : j1.values()) {
            k1 k1Var = (k1) treeMap.put(Integer.valueOf(j1Var.f18809b), new k1(j1Var, null, null));
            if (k1Var != null) {
                throw new IllegalStateException("Code value duplication between " + k1Var.f18825a.name() + " & " + j1Var.name());
            }
        }
        f18813d = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        f18814e = j1.OK.a();
        f18815f = j1.CANCELLED.a();
        f18816g = j1.UNKNOWN.a();
        j1.INVALID_ARGUMENT.a();
        f18817h = j1.DEADLINE_EXCEEDED.a();
        j1.NOT_FOUND.a();
        j1.ALREADY_EXISTS.a();
        f18818i = j1.PERMISSION_DENIED.a();
        f18819j = j1.UNAUTHENTICATED.a();
        k = j1.RESOURCE_EXHAUSTED.a();
        f18820l = j1.FAILED_PRECONDITION.a();
        j1.ABORTED.a();
        j1.OUT_OF_RANGE.a();
        j1.UNIMPLEMENTED.a();
        f18821m = j1.INTERNAL.a();
        f18822n = j1.UNAVAILABLE.a();
        j1.DATA_LOSS.a();
        f18823o = new w0("grpc-status", false, new i(10));
        f18824p = new w0("grpc-message", false, new i(1));
    }

    public static String b(k1 k1Var) {
        String str = k1Var.f18826b;
        j1 j1Var = k1Var.f18825a;
        if (str == null) {
            return j1Var.toString();
        }
        return j1Var + ": " + k1Var.f18826b;
    }

    public static k1 c(int i11) {
        if (i11 >= 0) {
            List list = f18813d;
            if (i11 < list.size()) {
                return (k1) list.get(i11);
            }
        }
        return f18816g.g("Unknown code " + i11);
    }

    public static k1 d(Throwable th2) {
        tc.b.k(th2, "t");
        for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
            if (cause instanceof StatusException) {
                return ((StatusException) cause).f23516b;
            }
            if (cause instanceof StatusRuntimeException) {
                return ((StatusRuntimeException) cause).f23518b;
            }
        }
        return f18816g.f(th2);
    }

    public final k1 a(String str) {
        if (str == null) {
            return this;
        }
        Throwable th2 = this.f18827c;
        j1 j1Var = this.f18825a;
        String str2 = this.f18826b;
        return str2 == null ? new k1(j1Var, str, th2) : new k1(j1Var, xt.c.d(str2, "\n", str), th2);
    }

    public final boolean e() {
        return j1.OK == this.f18825a;
    }

    public final k1 f(Throwable th2) {
        return tc.b.r(this.f18827c, th2) ? this : new k1(this.f18825a, this.f18826b, th2);
    }

    public final k1 g(String str) {
        return tc.b.r(this.f18826b, str) ? this : new k1(this.f18825a, str, this.f18827c);
    }

    public final String toString() {
        ae.s sVarX = tc.b.x(this);
        sVarX.d(this.f18825a.name(), "code");
        sVarX.d(this.f18826b, "description");
        Throwable th2 = this.f18827c;
        Object string = th2;
        if (th2 != null) {
            Object obj = tc.f0.f40209a;
            StringWriter stringWriter = new StringWriter();
            th2.printStackTrace(new PrintWriter(stringWriter));
            string = stringWriter.toString();
        }
        sVarX.d(string, "cause");
        return sVarX.toString();
    }

    public k1(j1 j1Var, String str, Throwable th2) {
        tc.b.k(j1Var, ESQJm.teqI);
        this.f18825a = j1Var;
        this.f18826b = str;
        this.f18827c = th2;
    }
}
