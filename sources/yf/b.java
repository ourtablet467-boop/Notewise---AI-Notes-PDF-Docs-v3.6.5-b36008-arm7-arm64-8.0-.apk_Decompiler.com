package yf;

import cg.j;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends OutputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OutputStream f46336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f46337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wf.e f46338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f46339e = -1;

    public b(OutputStream outputStream, wf.e eVar, j jVar) {
        this.f46336b = outputStream;
        this.f46338d = eVar;
        this.f46337c = jVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        long j11 = this.f46339e;
        wf.e eVar = this.f46338d;
        if (j11 != -1) {
            eVar.e(j11);
        }
        j jVar = this.f46337c;
        eVar.f44264e.x(jVar.b());
        try {
            this.f46336b.close();
        } catch (IOException e10) {
            xt.c.i(jVar, eVar, eVar);
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        try {
            this.f46336b.flush();
        } catch (IOException e10) {
            j jVar = this.f46337c;
            wf.e eVar = this.f46338d;
            xt.c.i(jVar, eVar, eVar);
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.OutputStream
    public final void write(int i11) throws IOException {
        wf.e eVar = this.f46338d;
        try {
            this.f46336b.write(i11);
            long j11 = this.f46339e + 1;
            this.f46339e = j11;
            eVar.e(j11);
        } catch (IOException e10) {
            xt.c.i(this.f46337c, eVar, eVar);
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        wf.e eVar = this.f46338d;
        try {
            this.f46336b.write(bArr);
            long length = this.f46339e + ((long) bArr.length);
            this.f46339e = length;
            eVar.e(length);
        } catch (IOException e10) {
            xt.c.i(this.f46337c, eVar, eVar);
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i11, int i12) throws IOException {
        wf.e eVar = this.f46338d;
        try {
            this.f46336b.write(bArr, i11, i12);
            long j11 = this.f46339e + ((long) i12);
            this.f46339e = j11;
            eVar.e(j11);
        } catch (IOException e10) {
            xt.c.i(this.f46337c, eVar, eVar);
            throw e10;
        }
    }
}
