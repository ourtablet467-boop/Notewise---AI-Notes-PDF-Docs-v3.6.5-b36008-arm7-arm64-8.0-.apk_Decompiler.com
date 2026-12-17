package v7;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements m7.g, com.bumptech.glide.load.data.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteBuffer f42322b;

    public e0(ByteBuffer byteBuffer) {
        this.f42322b = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.f
    public Object a() {
        ByteBuffer byteBuffer = this.f42322b;
        byteBuffer.position(0);
        return byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.f
    public void b() {
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // m7.g
    public void d(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Integer num = (Integer) obj;
        if (num == null) {
            return;
        }
        messageDigest.update(bArr);
        synchronized (this.f42322b) {
            this.f42322b.position(0);
            messageDigest.update(this.f42322b.putInt(num.intValue()).array());
        }
    }

    public e0() {
        this.f42322b = ByteBuffer.allocate(4);
    }
}
