package vc;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import oa.z9;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends z9 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f43103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f43104e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f43100a = ByteBuffer.allocate(23).order(ByteOrder.LITTLE_ENDIAN);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f43101b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f43102c = 16;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f43105f = 0;

    public g() {
        long j11 = 0;
        this.f43103d = j11;
        this.f43104e = j11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // oa.z9
    public final a a() {
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        c();
        ByteBuffer byteBuffer = this.f43100a;
        byteBuffer.flip();
        if (byteBuffer.remaining() > 0) {
            this.f43105f = byteBuffer.remaining() + this.f43105f;
            long j18 = 0;
            switch (byteBuffer.remaining()) {
                case 1:
                    j11 = 0;
                    j17 = j11 ^ ((long) (byteBuffer.get(0) & MessagePack.Code.EXT_TIMESTAMP));
                    this.f43103d = (Long.rotateLeft(j17 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f43103d;
                    this.f43104e ^= Long.rotateLeft(j18 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 2:
                    j12 = 0;
                    j11 = j12 ^ (((long) (byteBuffer.get(1) & MessagePack.Code.EXT_TIMESTAMP)) << 8);
                    j17 = j11 ^ ((long) (byteBuffer.get(0) & MessagePack.Code.EXT_TIMESTAMP));
                    this.f43103d = (Long.rotateLeft(j17 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f43103d;
                    this.f43104e ^= Long.rotateLeft(j18 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 3:
                    j13 = 0;
                    j12 = j13 ^ (((long) (byteBuffer.get(2) & MessagePack.Code.EXT_TIMESTAMP)) << 16);
                    j11 = j12 ^ (((long) (byteBuffer.get(1) & MessagePack.Code.EXT_TIMESTAMP)) << 8);
                    j17 = j11 ^ ((long) (byteBuffer.get(0) & MessagePack.Code.EXT_TIMESTAMP));
                    this.f43103d = (Long.rotateLeft(j17 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f43103d;
                    this.f43104e ^= Long.rotateLeft(j18 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 4:
                    j14 = 0;
                    j13 = j14 ^ (((long) (byteBuffer.get(3) & MessagePack.Code.EXT_TIMESTAMP)) << 24);
                    j12 = j13 ^ (((long) (byteBuffer.get(2) & MessagePack.Code.EXT_TIMESTAMP)) << 16);
                    j11 = j12 ^ (((long) (byteBuffer.get(1) & MessagePack.Code.EXT_TIMESTAMP)) << 8);
                    j17 = j11 ^ ((long) (byteBuffer.get(0) & MessagePack.Code.EXT_TIMESTAMP));
                    this.f43103d = (Long.rotateLeft(j17 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f43103d;
                    this.f43104e ^= Long.rotateLeft(j18 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 5:
                    j15 = 0;
                    j14 = j15 ^ (((long) (byteBuffer.get(4) & MessagePack.Code.EXT_TIMESTAMP)) << 32);
                    j13 = j14 ^ (((long) (byteBuffer.get(3) & MessagePack.Code.EXT_TIMESTAMP)) << 24);
                    j12 = j13 ^ (((long) (byteBuffer.get(2) & MessagePack.Code.EXT_TIMESTAMP)) << 16);
                    j11 = j12 ^ (((long) (byteBuffer.get(1) & MessagePack.Code.EXT_TIMESTAMP)) << 8);
                    j17 = j11 ^ ((long) (byteBuffer.get(0) & MessagePack.Code.EXT_TIMESTAMP));
                    this.f43103d = (Long.rotateLeft(j17 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f43103d;
                    this.f43104e ^= Long.rotateLeft(j18 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 6:
                    j16 = 0;
                    j15 = (((long) (byteBuffer.get(5) & MessagePack.Code.EXT_TIMESTAMP)) << 40) ^ j16;
                    j14 = j15 ^ (((long) (byteBuffer.get(4) & MessagePack.Code.EXT_TIMESTAMP)) << 32);
                    j13 = j14 ^ (((long) (byteBuffer.get(3) & MessagePack.Code.EXT_TIMESTAMP)) << 24);
                    j12 = j13 ^ (((long) (byteBuffer.get(2) & MessagePack.Code.EXT_TIMESTAMP)) << 16);
                    j11 = j12 ^ (((long) (byteBuffer.get(1) & MessagePack.Code.EXT_TIMESTAMP)) << 8);
                    j17 = j11 ^ ((long) (byteBuffer.get(0) & MessagePack.Code.EXT_TIMESTAMP));
                    this.f43103d = (Long.rotateLeft(j17 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f43103d;
                    this.f43104e ^= Long.rotateLeft(j18 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 7:
                    j16 = ((long) (byteBuffer.get(6) & MessagePack.Code.EXT_TIMESTAMP)) << 48;
                    j15 = (((long) (byteBuffer.get(5) & MessagePack.Code.EXT_TIMESTAMP)) << 40) ^ j16;
                    j14 = j15 ^ (((long) (byteBuffer.get(4) & MessagePack.Code.EXT_TIMESTAMP)) << 32);
                    j13 = j14 ^ (((long) (byteBuffer.get(3) & MessagePack.Code.EXT_TIMESTAMP)) << 24);
                    j12 = j13 ^ (((long) (byteBuffer.get(2) & MessagePack.Code.EXT_TIMESTAMP)) << 16);
                    j11 = j12 ^ (((long) (byteBuffer.get(1) & MessagePack.Code.EXT_TIMESTAMP)) << 8);
                    j17 = j11 ^ ((long) (byteBuffer.get(0) & MessagePack.Code.EXT_TIMESTAMP));
                    this.f43103d = (Long.rotateLeft(j17 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f43103d;
                    this.f43104e ^= Long.rotateLeft(j18 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 8:
                    j17 = byteBuffer.getLong();
                    this.f43103d = (Long.rotateLeft(j17 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f43103d;
                    this.f43104e ^= Long.rotateLeft(j18 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 9:
                    j18 ^= (long) (byteBuffer.get(8) & MessagePack.Code.EXT_TIMESTAMP);
                    j17 = byteBuffer.getLong();
                    this.f43103d = (Long.rotateLeft(j17 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f43103d;
                    this.f43104e ^= Long.rotateLeft(j18 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 10:
                    j18 ^= ((long) (byteBuffer.get(9) & MessagePack.Code.EXT_TIMESTAMP)) << 8;
                    j18 ^= (long) (byteBuffer.get(8) & MessagePack.Code.EXT_TIMESTAMP);
                    j17 = byteBuffer.getLong();
                    this.f43103d = (Long.rotateLeft(j17 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f43103d;
                    this.f43104e ^= Long.rotateLeft(j18 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 11:
                    j18 ^= ((long) (byteBuffer.get(10) & MessagePack.Code.EXT_TIMESTAMP)) << 16;
                    j18 ^= ((long) (byteBuffer.get(9) & MessagePack.Code.EXT_TIMESTAMP)) << 8;
                    j18 ^= (long) (byteBuffer.get(8) & MessagePack.Code.EXT_TIMESTAMP);
                    j17 = byteBuffer.getLong();
                    this.f43103d = (Long.rotateLeft(j17 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f43103d;
                    this.f43104e ^= Long.rotateLeft(j18 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 12:
                    j18 ^= ((long) (byteBuffer.get(11) & MessagePack.Code.EXT_TIMESTAMP)) << 24;
                    j18 ^= ((long) (byteBuffer.get(10) & MessagePack.Code.EXT_TIMESTAMP)) << 16;
                    j18 ^= ((long) (byteBuffer.get(9) & MessagePack.Code.EXT_TIMESTAMP)) << 8;
                    j18 ^= (long) (byteBuffer.get(8) & MessagePack.Code.EXT_TIMESTAMP);
                    j17 = byteBuffer.getLong();
                    this.f43103d = (Long.rotateLeft(j17 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f43103d;
                    this.f43104e ^= Long.rotateLeft(j18 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 13:
                    j18 ^= ((long) (byteBuffer.get(12) & MessagePack.Code.EXT_TIMESTAMP)) << 32;
                    j18 ^= ((long) (byteBuffer.get(11) & MessagePack.Code.EXT_TIMESTAMP)) << 24;
                    j18 ^= ((long) (byteBuffer.get(10) & MessagePack.Code.EXT_TIMESTAMP)) << 16;
                    j18 ^= ((long) (byteBuffer.get(9) & MessagePack.Code.EXT_TIMESTAMP)) << 8;
                    j18 ^= (long) (byteBuffer.get(8) & MessagePack.Code.EXT_TIMESTAMP);
                    j17 = byteBuffer.getLong();
                    this.f43103d = (Long.rotateLeft(j17 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f43103d;
                    this.f43104e ^= Long.rotateLeft(j18 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 14:
                    j18 ^= ((long) (byteBuffer.get(13) & MessagePack.Code.EXT_TIMESTAMP)) << 40;
                    j18 ^= ((long) (byteBuffer.get(12) & MessagePack.Code.EXT_TIMESTAMP)) << 32;
                    j18 ^= ((long) (byteBuffer.get(11) & MessagePack.Code.EXT_TIMESTAMP)) << 24;
                    j18 ^= ((long) (byteBuffer.get(10) & MessagePack.Code.EXT_TIMESTAMP)) << 16;
                    j18 ^= ((long) (byteBuffer.get(9) & MessagePack.Code.EXT_TIMESTAMP)) << 8;
                    j18 ^= (long) (byteBuffer.get(8) & MessagePack.Code.EXT_TIMESTAMP);
                    j17 = byteBuffer.getLong();
                    this.f43103d = (Long.rotateLeft(j17 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f43103d;
                    this.f43104e ^= Long.rotateLeft(j18 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                case 15:
                    j18 = ((long) (byteBuffer.get(14) & MessagePack.Code.EXT_TIMESTAMP)) << 48;
                    j18 ^= ((long) (byteBuffer.get(13) & MessagePack.Code.EXT_TIMESTAMP)) << 40;
                    j18 ^= ((long) (byteBuffer.get(12) & MessagePack.Code.EXT_TIMESTAMP)) << 32;
                    j18 ^= ((long) (byteBuffer.get(11) & MessagePack.Code.EXT_TIMESTAMP)) << 24;
                    j18 ^= ((long) (byteBuffer.get(10) & MessagePack.Code.EXT_TIMESTAMP)) << 16;
                    j18 ^= ((long) (byteBuffer.get(9) & MessagePack.Code.EXT_TIMESTAMP)) << 8;
                    j18 ^= (long) (byteBuffer.get(8) & MessagePack.Code.EXT_TIMESTAMP);
                    j17 = byteBuffer.getLong();
                    this.f43103d = (Long.rotateLeft(j17 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f43103d;
                    this.f43104e ^= Long.rotateLeft(j18 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer.position(byteBuffer.limit());
                    break;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }
        long j19 = this.f43103d;
        long j21 = this.f43105f;
        long j22 = j19 ^ j21;
        long j23 = j21 ^ this.f43104e;
        long j24 = j22 + j23;
        long j25 = j23 + j24;
        long j26 = (j24 ^ (j24 >>> 33)) * (-49064778989728563L);
        long j27 = (j26 ^ (j26 >>> 33)) * (-4265267296055464877L);
        long j28 = (j25 ^ (j25 >>> 33)) * (-49064778989728563L);
        long j29 = (j28 ^ (j28 >>> 33)) * (-4265267296055464877L);
        long j31 = j29 ^ (j29 >>> 33);
        long j32 = (j27 ^ (j27 >>> 33)) + j31;
        this.f43103d = j32;
        this.f43104e = j31 + j32;
        byte[] bArrArray = ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f43103d).putLong(this.f43104e).array();
        char[] cArr = b.f43090b;
        return new a(bArrArray);
    }

    @Override // oa.z9
    public final z9 b(int i11, byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, 0, i11).order(ByteOrder.LITTLE_ENDIAN);
        int iRemaining = byteBufferOrder.remaining();
        ByteBuffer byteBuffer = this.f43100a;
        if (iRemaining <= byteBuffer.remaining()) {
            byteBuffer.put(byteBufferOrder);
            if (byteBuffer.remaining() < 8) {
                c();
            }
            return this;
        }
        int iPosition = this.f43101b - byteBuffer.position();
        for (int i12 = 0; i12 < iPosition; i12++) {
            byteBuffer.put(byteBufferOrder.get());
        }
        c();
        while (byteBufferOrder.remaining() >= this.f43102c) {
            d(byteBufferOrder);
        }
        byteBuffer.put(byteBufferOrder);
        return this;
    }

    public final void c() {
        ByteBuffer byteBuffer = this.f43100a;
        byteBuffer.flip();
        while (byteBuffer.remaining() >= this.f43102c) {
            d(byteBuffer);
        }
        byteBuffer.compact();
    }

    public final void d(ByteBuffer byteBuffer) {
        long j11 = byteBuffer.getLong();
        long j12 = byteBuffer.getLong();
        long jRotateLeft = (Long.rotateLeft(j11 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f43103d;
        this.f43103d = jRotateLeft;
        long jRotateLeft2 = Long.rotateLeft(jRotateLeft, 27);
        long j13 = this.f43104e;
        this.f43103d = ((jRotateLeft2 + j13) * 5) + 1390208809;
        long jRotateLeft3 = (Long.rotateLeft(j12 * 5545529020109919103L, 33) * (-8663945395140668459L)) ^ j13;
        this.f43104e = jRotateLeft3;
        this.f43104e = ((Long.rotateLeft(jRotateLeft3, 31) + this.f43103d) * 5) + 944331445;
        this.f43105f += 16;
    }
}
