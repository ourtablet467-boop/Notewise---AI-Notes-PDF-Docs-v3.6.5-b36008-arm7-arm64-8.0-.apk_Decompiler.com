package uc;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j3 implements tc.b0, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f41226b;

    public j3() {
        c0.h(2, "expectedValuesPerKey");
        this.f41226b = 2;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return new ArrayList(this.f41226b);
    }
}
