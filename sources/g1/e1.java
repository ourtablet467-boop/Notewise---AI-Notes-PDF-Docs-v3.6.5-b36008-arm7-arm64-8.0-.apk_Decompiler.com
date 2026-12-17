package g1;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ e1 f19638a = new e1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final NativeSharedCounter f19639b;

    static {
        System.loadLibrary("datastore_shared_counter");
        f19639b = new NativeSharedCounter();
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public static f1 a(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
        NativeSharedCounter nativeSharedCounter = f19639b;
        if (nativeSharedCounter == null) {
            throw new IllegalStateException("DataStore failed to load the native library to create SharedCounter.");
        }
        int fd2 = parcelFileDescriptor.getFd();
        if (nativeSharedCounter.nativeTruncateFile(fd2) != 0) {
            throw new IOException("Failed to truncate counter file");
        }
        long jNativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd2);
        if (jNativeCreateSharedCounter >= 0) {
            return new f1(nativeSharedCounter, jNativeCreateSharedCounter);
        }
        throw new IOException("Failed to mmap counter file");
    }
}
