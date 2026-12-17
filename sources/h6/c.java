package h6;

import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import la.s9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f22059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w50.e f22060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExecutorService f22061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f22062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n0 f22063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z f22064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i0.j f22065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f22066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f22067i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f22068j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final z f22069l;

    public c(c7.d builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f22059a = s9.a(false);
        this.f22060b = n50.n0.f29858a;
        this.f22061c = s9.a(true);
        this.f22062d = new z();
        n0 n0Var = (n0) builder.f4152c;
        this.f22063e = n0Var == null ? l.f22106a : n0Var;
        this.f22064f = z.f22135c;
        this.f22065g = new i0.j(1);
        this.f22066h = Integer.MAX_VALUE;
        this.f22068j = 20;
        this.f22067i = 8;
        this.k = true;
        this.f22069l = new z();
    }
}
