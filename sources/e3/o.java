package e3;

import k2.u0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0 f17691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f17692b;

    public o(int i11, u0 u0Var, int[] iArr) {
        if (iArr.length == 0) {
            n2.a.h("Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.f17691a = u0Var;
        this.f17692b = iArr;
    }
}
