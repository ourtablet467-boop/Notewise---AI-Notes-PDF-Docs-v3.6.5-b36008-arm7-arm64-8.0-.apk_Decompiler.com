package rm;

import java.io.Closeable;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f38335b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Closeable f38336c;

    public p(FileOutputStream fileOutputStream) throws IOException {
        this.f38336c = fileOutputStream;
        fileOutputStream.getChannel().position(0L);
    }

    private final void s() {
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f38335b) {
            case 0:
                ((FileOutputStream) this.f38336c).close();
                break;
            default:
                ((RandomAccessFile) this.f38336c).close();
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void t(long j11) throws IOException {
        switch (this.f38335b) {
            case 0:
                ((FileOutputStream) this.f38336c).getChannel().position(j11);
                break;
            default:
                ((RandomAccessFile) this.f38336c).seek(j11);
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void u(int i11, byte[] byteArray) throws IOException {
        switch (this.f38335b) {
            case 0:
                Intrinsics.checkNotNullParameter(byteArray, "byteArray");
                ((FileOutputStream) this.f38336c).write(byteArray, 0, i11);
                break;
            default:
                Intrinsics.checkNotNullParameter(byteArray, "byteArray");
                ((RandomAccessFile) this.f38336c).write(byteArray, 0, i11);
                break;
        }
    }

    public p(RandomAccessFile randomAccessFile) throws IOException {
        this.f38336c = randomAccessFile;
        randomAccessFile.seek(0L);
    }
}
