package uc;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k4 extends t0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f41235c;

    public k4(Map.Entry entry) {
        this.f41235c = entry;
    }

    @Override // uc.t0
    public final Map.Entry L() {
        return this.f41235c;
    }

    @Override // uc.t0, java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (tc.b.r(getKey(), entry.getKey()) && tc.b.r(getValue(), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // uc.c0
    public final Object k() {
        return this.f41235c;
    }

    @Override // uc.t0, java.util.Map.Entry
    public final Object setValue(Object obj) {
        obj.getClass();
        return super.setValue(obj);
    }
}
