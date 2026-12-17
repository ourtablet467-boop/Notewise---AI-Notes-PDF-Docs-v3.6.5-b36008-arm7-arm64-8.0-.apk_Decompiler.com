package uc;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class y0 extends r implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f41356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f41357c;

    public y0(Object obj, Object obj2) {
        this.f41356b = obj;
        this.f41357c = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f41356b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f41357c;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.r, java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
