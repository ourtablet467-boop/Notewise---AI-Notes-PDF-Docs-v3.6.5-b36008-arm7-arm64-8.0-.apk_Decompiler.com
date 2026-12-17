package l60;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends m0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m0 f27222e;

    public q(m0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f27222e = delegate;
    }

    @Override // l60.m0
    public final void a(Condition condition) {
        throw null;
    }

    @Override // l60.m0
    public final m0 b() {
        return this.f27222e.b();
    }

    @Override // l60.m0
    public final m0 c() {
        return this.f27222e.c();
    }

    @Override // l60.m0
    public final long d() {
        return this.f27222e.d();
    }

    @Override // l60.m0
    public final m0 e(long j11) {
        return this.f27222e.e(j11);
    }

    @Override // l60.m0
    public final boolean f() {
        return this.f27222e.f();
    }

    @Override // l60.m0
    public final void g() throws InterruptedIOException {
        this.f27222e.g();
    }

    @Override // l60.m0
    public final m0 h(long j11, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return this.f27222e.h(j11, unit);
    }

    @Override // l60.m0
    public final long i() {
        return this.f27222e.i();
    }
}
