package oa;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {
    public static final u4.h0 a(d50.a optionsBuilder) {
        Intrinsics.checkNotNullParameter(optionsBuilder, "optionsBuilder");
        u4.i0 i0Var = new u4.i0();
        optionsBuilder.invoke(i0Var);
        boolean z5 = i0Var.f40872b;
        u4.g0 g0Var = i0Var.f40871a;
        g0Var.f40846a = z5;
        g0Var.f40847b = i0Var.f40873c;
        int i11 = i0Var.f40874d;
        boolean z11 = i0Var.f40875e;
        g0Var.f40848c = i11;
        g0Var.f40849d = false;
        g0Var.f40850e = z11;
        return new u4.h0(g0Var.f40846a, g0Var.f40847b, g0Var.f40848c, g0Var.f40849d, g0Var.f40850e, g0Var.f40851f, g0Var.f40852g, g0Var.f40853h, g0Var.f40854i);
    }
}
