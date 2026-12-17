package b10;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Base64;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f2084a;

    public k(byte[] bArr) {
        this.f2084a = bArr;
    }

    @Override // b10.i
    public final String a() {
        return Base64.getEncoder().encodeToString(this.f2084a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            return Arrays.equals(this.f2084a, ((k) obj).f2084a);
        }
        return false;
    }

    @Override // b10.i
    public final int getType() {
        return 7;
    }

    @Override // b10.i
    public final Object getValue() {
        return ByteBuffer.wrap(this.f2084a).asReadOnlyBuffer();
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2084a);
    }

    public final String toString() {
        return "ValueBytes{" + a() + "}";
    }
}
