package b8;

import androidx.media3.ui.AspectRatioFrameLayout;
import h00.c0;
import h00.q0;
import java.util.Objects;
import tc.a0;
import va.g2;
import va.h1;
import va.o0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2551d;

    public /* synthetic */ p(int i11, Object obj, boolean z5) {
        this.f2549b = i11;
        this.f2551d = obj;
        this.f2550c = z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z5 = true;
        switch (this.f2549b) {
            case 0:
                q qVar = (q) this.f2551d;
                boolean z11 = this.f2550c;
                i8.l.a();
                ae.s sVar = (ae.s) qVar.f2554b;
                boolean z12 = sVar.f353c;
                sVar.f353c = z11;
                if (z12 != z11) {
                    ((o) sVar.f354d).a(z11);
                }
                break;
            case 1:
                q0 q0Var = (q0) ((c0) this.f2551d).f20975c;
                if (this.f2550c) {
                    q0Var.f21312o = true;
                    if (q0Var.f21309l > 0) {
                        a0 a0Var = q0Var.f21311n;
                        a0Var.f40192c = 0L;
                        a0Var.f40191b = false;
                        a0Var.b();
                    }
                }
                q0Var.f21317t = false;
                break;
            case 2:
                this.f2550c = false;
                AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) this.f2551d;
                int i11 = AspectRatioFrameLayout.f1147e;
                aspectRatioFrameLayout.getClass();
                break;
            default:
                g2 g2Var = (g2) this.f2551d;
                h1 h1Var = (h1) g2Var.f21090c;
                boolean zD = h1Var.d();
                boolean z13 = h1Var.f42636z != null && h1Var.f42636z.booleanValue();
                boolean z14 = this.f2550c;
                h1Var.f42636z = Boolean.valueOf(z14);
                if (z13 == z14) {
                    o0 o0Var = h1Var.f42618g;
                    h1.m(o0Var);
                    o0Var.f42765p.b(Boolean.valueOf(z14), "Default data collection state already set to");
                }
                if (h1Var.d() != zD) {
                    boolean zD2 = h1Var.d();
                    if (h1Var.f42636z == null || !h1Var.f42636z.booleanValue()) {
                        z5 = false;
                    }
                    if (zD2 != z5) {
                        o0 o0Var2 = h1Var.f42618g;
                        h1.m(o0Var2);
                        o0Var2.f42762m.c(Boolean.valueOf(z14), Boolean.valueOf(zD), "Default data collection is different than actual status");
                    }
                } else {
                    o0 o0Var3 = h1Var.f42618g;
                    h1.m(o0Var3);
                    o0Var3.f42762m.c(Boolean.valueOf(z14), Boolean.valueOf(zD), "Default data collection is different than actual status");
                }
                g2Var.X();
                break;
        }
    }

    public p(g2 g2Var, boolean z5) {
        this.f2549b = 3;
        this.f2550c = z5;
        Objects.requireNonNull(g2Var);
        this.f2551d = g2Var;
    }

    public p(AspectRatioFrameLayout aspectRatioFrameLayout) {
        this.f2549b = 2;
        this.f2551d = aspectRatioFrameLayout;
    }
}
