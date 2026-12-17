package uc;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class r3 extends q3 implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f41302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f41303c;

    public r3(Object obj, int i11) {
        this.f41302b = obj;
        this.f41303c = i11;
        c0.h(i11, "count");
    }

    @Override // uc.q3
    public final int a() {
        return this.f41303c;
    }

    @Override // uc.q3
    public final Object b() {
        return this.f41302b;
    }
}
