package uc;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class t0 extends c0 implements Map.Entry {
    public abstract Map.Entry L();

    public boolean equals(Object obj) {
        return L().equals(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return L().getKey();
    }

    public Object getValue() {
        return L().getValue();
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return L().hashCode();
    }

    public Object setValue(Object obj) {
        return L().setValue(obj);
    }
}
