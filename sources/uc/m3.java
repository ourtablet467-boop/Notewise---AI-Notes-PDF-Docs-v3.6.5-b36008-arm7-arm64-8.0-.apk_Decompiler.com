package uc;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m3 extends q3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f41258b;

    public m3(Map.Entry entry) {
        this.f41258b = entry;
    }

    @Override // uc.q3
    public final int a() {
        return ((Collection) this.f41258b.getValue()).size();
    }

    @Override // uc.q3
    public final Object b() {
        return this.f41258b.getKey();
    }
}
