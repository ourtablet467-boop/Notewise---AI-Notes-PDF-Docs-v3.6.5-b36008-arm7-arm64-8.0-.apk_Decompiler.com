package yd;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f46216b = h.j(UUID.randomUUID().toString() + System.currentTimeMillis());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicLong f46217c = new AtomicLong(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46218a;

    public f() {
        long time = new Date().getTime();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt((int) (time / 1000));
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        byte[] bArrArray = byteBufferAllocate.array();
        byte b11 = bArrArray[0];
        byte b12 = bArrArray[1];
        byte b13 = bArrArray[2];
        byte b14 = bArrArray[3];
        byte[] bArrA = a(time % 1000);
        byte b15 = bArrA[0];
        byte b16 = bArrA[1];
        byte[] bArrA2 = a(f46217c.incrementAndGet());
        byte b17 = bArrA2[0];
        byte b18 = bArrA2[1];
        byte[] bArrA3 = a(Integer.valueOf(Process.myPid()).shortValue());
        String strG = h.g(new byte[]{b11, b12, b13, b14, b15, b16, b17, b18, bArrA3[0], bArrA3[1]});
        Locale locale = Locale.US;
        this.f46218a = String.format(locale, "%s%s%s%s", strG.substring(0, 12), strG.substring(12, 16), strG.subSequence(16, 20), f46216b.substring(0, 12)).toUpperCase(locale);
    }

    public static byte[] a(long j11) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.putShort((short) j11);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        return byteBufferAllocate.array();
    }

    public final String toString() {
        return this.f46218a;
    }
}
