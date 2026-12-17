package j5;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h implements p5.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p5.c f24757b;

    public h(p5.c delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f24757b = delegate;
    }

    @Override // p5.c
    public final boolean H0() {
        return this.f24757b.H0();
    }

    @Override // p5.c
    public final void N() {
        this.f24757b.N();
    }

    @Override // p5.c
    public final void a0(int i11, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f24757b.a0(i11, value);
    }

    @Override // p5.c
    public final void c(int i11, long j11) {
        this.f24757b.c(i11, j11);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        p5.c cVar = this.f24757b;
        cVar.reset();
        cVar.N();
    }

    @Override // p5.c
    public final void d(int i11, byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f24757b.d(i11, value);
    }

    @Override // p5.c
    public final boolean d0() {
        return this.f24757b.d0();
    }

    @Override // p5.c
    public final void g(int i11) {
        this.f24757b.g(i11);
    }

    @Override // p5.c
    public final byte[] getBlob(int i11) {
        return this.f24757b.getBlob(i11);
    }

    @Override // p5.c
    public final int getColumnCount() {
        return this.f24757b.getColumnCount();
    }

    @Override // p5.c
    public final String getColumnName(int i11) {
        return this.f24757b.getColumnName(i11);
    }

    @Override // p5.c
    public final long getLong(int i11) {
        return this.f24757b.getLong(i11);
    }

    @Override // p5.c
    public final boolean isNull(int i11) {
        return this.f24757b.isNull(i11);
    }

    @Override // p5.c
    public final String p0(int i11) {
        return this.f24757b.p0(i11);
    }

    @Override // p5.c
    public final void reset() {
        this.f24757b.reset();
    }
}
