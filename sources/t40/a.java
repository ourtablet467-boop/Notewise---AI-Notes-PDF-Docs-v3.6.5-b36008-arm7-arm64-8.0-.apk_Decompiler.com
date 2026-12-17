package t40;

import kotlin.jvm.internal.Intrinsics;
import oa.y;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f39948b;

    public a(h key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f39948b = key;
    }

    @Override // t40.i
    public final Object fold(Object obj, d50.b operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // t40.i
    public /* bridge */ g get(h hVar) {
        return y.a(this, hVar);
    }

    @Override // t40.g
    public final h getKey() {
        return this.f39948b;
    }

    @Override // t40.i
    public /* bridge */ i minusKey(h hVar) {
        return y.b(this, hVar);
    }

    @Override // t40.i
    public final /* bridge */ i plus(i iVar) {
        return y.c(this, iVar);
    }
}
