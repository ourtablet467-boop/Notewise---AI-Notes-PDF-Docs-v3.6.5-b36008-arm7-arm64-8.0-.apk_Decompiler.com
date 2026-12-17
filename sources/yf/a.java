package yf;

import cg.j;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends InputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InputStream f46330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wf.e f46331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f46332d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f46334f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f46333e = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f46335g = -1;

    public a(InputStream inputStream, wf.e eVar, j jVar) {
        this.f46332d = jVar;
        this.f46330b = inputStream;
        this.f46331c = eVar;
        this.f46334f = eVar.f44264e.m();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.InputStream
    public final int available() throws IOException {
        try {
            return this.f46330b.available();
        } catch (IOException e10) {
            j jVar = this.f46332d;
            wf.e eVar = this.f46331c;
            xt.c.i(jVar, eVar, eVar);
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        wf.e eVar = this.f46331c;
        j jVar = this.f46332d;
        long jB = jVar.b();
        if (this.f46335g == -1) {
            this.f46335g = jB;
        }
        try {
            this.f46330b.close();
            long j11 = this.f46333e;
            if (j11 != -1) {
                eVar.h(j11);
            }
            long j12 = this.f46334f;
            if (j12 != -1) {
                eVar.f44264e.z(j12);
            }
            eVar.i(this.f46335g);
            eVar.b();
        } catch (IOException e10) {
            xt.c.i(jVar, eVar, eVar);
            throw e10;
        }
    }

    public final void j(long j11) {
        long j12 = this.f46333e;
        if (j12 == -1) {
            this.f46333e = j11;
        } else {
            this.f46333e = j12 + j11;
        }
    }

    @Override // java.io.InputStream
    public final void mark(int i11) {
        this.f46330b.mark(i11);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.f46330b.markSupported();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.InputStream
    public final int read() throws IOException {
        j jVar = this.f46332d;
        wf.e eVar = this.f46331c;
        try {
            int i11 = this.f46330b.read();
            long jB = jVar.b();
            if (this.f46334f == -1) {
                this.f46334f = jB;
            }
            if (i11 != -1 || this.f46335g != -1) {
                j(1L);
                eVar.h(this.f46333e);
                return i11;
            }
            this.f46335g = jB;
            eVar.i(jB);
            eVar.b();
            return i11;
        } catch (IOException e10) {
            xt.c.i(jVar, eVar, eVar);
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.InputStream
    public final void reset() throws IOException {
        try {
            this.f46330b.reset();
        } catch (IOException e10) {
            j jVar = this.f46332d;
            wf.e eVar = this.f46331c;
            xt.c.i(jVar, eVar, eVar);
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.InputStream
    public final long skip(long j11) throws IOException {
        j jVar = this.f46332d;
        wf.e eVar = this.f46331c;
        try {
            long jSkip = this.f46330b.skip(j11);
            long jB = jVar.b();
            if (this.f46334f == -1) {
                this.f46334f = jB;
            }
            if (jSkip == 0 && j11 != 0 && this.f46335g == -1) {
                this.f46335g = jB;
                eVar.i(jB);
                return jSkip;
            }
            j(jSkip);
            eVar.h(this.f46333e);
            return jSkip;
        } catch (IOException e10) {
            xt.c.i(jVar, eVar, eVar);
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        j jVar = this.f46332d;
        wf.e eVar = this.f46331c;
        try {
            int i13 = this.f46330b.read(bArr, i11, i12);
            long jB = jVar.b();
            if (this.f46334f == -1) {
                this.f46334f = jB;
            }
            if (i13 == -1 && this.f46335g == -1) {
                this.f46335g = jB;
                eVar.i(jB);
                eVar.b();
                return i13;
            }
            j(i13);
            eVar.h(this.f46333e);
            return i13;
        } catch (IOException e10) {
            xt.c.i(jVar, eVar, eVar);
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        j jVar = this.f46332d;
        wf.e eVar = this.f46331c;
        try {
            int i11 = this.f46330b.read(bArr);
            long jB = jVar.b();
            if (this.f46334f == -1) {
                this.f46334f = jB;
            }
            if (i11 == -1 && this.f46335g == -1) {
                this.f46335g = jB;
                eVar.i(jB);
                eVar.b();
                return i11;
            }
            j(i11);
            eVar.h(this.f46333e);
            return i11;
        } catch (IOException e10) {
            xt.c.i(jVar, eVar, eVar);
            throw e10;
        }
    }
}
