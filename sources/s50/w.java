package s50;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class w implements t40.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f38988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ThreadLocal f38989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f38990d;

    public w(Object obj, ThreadLocal threadLocal) {
        this.f38988b = obj;
        this.f38989c = threadLocal;
        this.f38990d = new x(threadLocal);
    }

    public final void a(Object obj) {
        this.f38989c.set(obj);
    }

    public final Object b(t40.i iVar) {
        ThreadLocal threadLocal = this.f38989c;
        Object obj = threadLocal.get();
        threadLocal.set(this.f38988b);
        return obj;
    }

    @Override // t40.i
    public final Object fold(Object obj, d50.b operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // t40.i
    public final t40.g get(t40.h hVar) {
        if (!Intrinsics.areEqual(this.f38990d, hVar)) {
            return null;
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type E of kotlinx.coroutines.internal.ThreadLocalElement.get");
        return this;
    }

    @Override // t40.g
    public final t40.h getKey() {
        return this.f38990d;
    }

    @Override // t40.i
    public final t40.i minusKey(t40.h hVar) {
        return Intrinsics.areEqual(this.f38990d, hVar) ? t40.j.f39952b : this;
    }

    @Override // t40.i
    public final t40.i plus(t40.i iVar) {
        return oa.y.c(this, iVar);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.f38988b + ", threadLocal = " + this.f38989c + c4.f11940l;
    }
}
