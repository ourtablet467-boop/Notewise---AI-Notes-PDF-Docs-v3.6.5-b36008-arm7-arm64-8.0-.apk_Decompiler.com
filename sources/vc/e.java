package vc;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.util.Arrays;
import oa.z9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends z9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MessageDigest f43093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f43094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f43095c;

    public e(MessageDigest messageDigest, int i11) {
        ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
        this.f43093a = messageDigest;
        this.f43094b = i11;
    }

    @Override // oa.z9
    public final a a() {
        tc.b.p("Cannot re-use a Hasher after calling hash() on it", !this.f43095c);
        this.f43095c = true;
        MessageDigest messageDigest = this.f43093a;
        int digestLength = messageDigest.getDigestLength();
        int i11 = this.f43094b;
        if (i11 == digestLength) {
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr = b.f43090b;
            return new a(bArrDigest);
        }
        byte[] bArrCopyOf = Arrays.copyOf(messageDigest.digest(), i11);
        char[] cArr2 = b.f43090b;
        return new a(bArrCopyOf);
    }

    @Override // oa.z9
    public final z9 b(int i11, byte[] bArr) {
        tc.b.m(0, i11, bArr.length);
        tc.b.p("Cannot re-use a Hasher after calling hash() on it", !this.f43095c);
        this.f43093a.update(bArr, 0, i11);
        return this;
    }
}
