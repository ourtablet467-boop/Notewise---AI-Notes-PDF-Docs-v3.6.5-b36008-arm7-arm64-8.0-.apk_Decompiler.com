package r5;

import android.database.sqlite.SQLiteProgram;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class i implements q5.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SQLiteProgram f37713b;

    public i(SQLiteProgram delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f37713b = delegate;
    }

    @Override // q5.d
    public final void H(double d11, int i11) {
        this.f37713b.bindDouble(i11, d11);
    }

    @Override // q5.d
    public final void N() {
        this.f37713b.clearBindings();
    }

    @Override // q5.d
    public final void c(int i11, long j11) {
        this.f37713b.bindLong(i11, j11);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f37713b.close();
    }

    @Override // q5.d
    public final void d(int i11, byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f37713b.bindBlob(i11, value);
    }

    @Override // q5.d
    public final void f(int i11, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f37713b.bindString(i11, value);
    }

    @Override // q5.d
    public final void g(int i11) {
        this.f37713b.bindNull(i11);
    }
}
