package g1;

import h00.b3;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o1 extends OutputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f19747c;

    public /* synthetic */ o1(Object obj, int i11) {
        this.f19746b = i11;
        this.f19747c = obj;
    }

    private final void s() {
    }

    private final void t() {
    }

    private final void u() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.f19746b) {
            case 0:
            case 2:
                break;
            case 1:
                super.close();
                return;
            case 3:
                ((l60.d0) this.f19747c).close();
                break;
            default:
                super.close();
                return;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        switch (this.f19746b) {
            case 0:
                ((FileOutputStream) this.f19747c).flush();
                return;
            case 1:
                super.flush();
                return;
            case 2:
                break;
            case 3:
                l60.d0 d0Var = (l60.d0) this.f19747c;
                if (!d0Var.f27164d) {
                    d0Var.flush();
                }
                break;
            default:
                super.flush();
                return;
        }
    }

    public String toString() {
        switch (this.f19746b) {
            case 2:
                return ((l60.h) this.f19747c) + ".outputStream()";
            case 3:
                return ((l60.d0) this.f19747c) + ".outputStream()";
            default:
                return super.toString();
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] b11) throws IOException {
        switch (this.f19746b) {
            case 0:
                Intrinsics.checkNotNullParameter(b11, "b");
                ((FileOutputStream) this.f19747c).write(b11);
                break;
            default:
                super.write(b11);
                break;
        }
    }

    public o1(FileOutputStream fileOutputStream) {
        this.f19746b = 0;
        Intrinsics.checkNotNullParameter(fileOutputStream, "fileOutputStream");
        this.f19747c = fileOutputStream;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.OutputStream
    public final void write(int i11) throws IOException {
        int i12 = this.f19746b;
        Object obj = this.f19747c;
        switch (i12) {
            case 0:
                ((FileOutputStream) obj).write(i11);
                return;
            case 1:
                write(new byte[]{(byte) i11}, 0, 1);
                return;
            case 2:
                ((l60.h) obj).V0(i11);
                return;
            default:
                l60.d0 d0Var = (l60.d0) obj;
                if (d0Var.f27164d) {
                    throw new IOException("closed");
                }
                d0Var.f27163c.V0((byte) i11);
                d0Var.s();
                return;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.io.OutputStream
    public final void write(byte[] bytes, int i11, int i12) throws IOException {
        switch (this.f19746b) {
            case 0:
                Intrinsics.checkNotNullParameter(bytes, "bytes");
                ((FileOutputStream) this.f19747c).write(bytes, i11, i12);
                return;
            case 1:
                ((b3) this.f19747c).g(bytes, i11, i12);
                return;
            case 2:
                Intrinsics.checkNotNullParameter(bytes, "data");
                ((l60.h) this.f19747c).m277write(bytes, i11, i12);
                return;
            default:
                Intrinsics.checkNotNullParameter(bytes, "data");
                l60.d0 d0Var = (l60.d0) this.f19747c;
                if (d0Var.f27164d) {
                    throw new IOException("closed");
                }
                d0Var.f27163c.m277write(bytes, i11, i12);
                d0Var.s();
                return;
        }
    }
}
