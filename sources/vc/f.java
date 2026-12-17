package vc;

import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import oa.y9;
import oa.z9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends y9 implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MessageDigest f43096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f43097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f43098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f43099e;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public f() {
        boolean z5;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            this.f43096b = messageDigest;
            this.f43097c = messageDigest.getDigestLength();
            this.f43099e = "Hashing.sha256()";
            try {
                messageDigest.clone();
                z5 = true;
            } catch (CloneNotSupportedException unused) {
                z5 = false;
            }
            this.f43098d = z5;
        } catch (NoSuchAlgorithmException e10) {
            throw new AssertionError(e10);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final z9 a() {
        boolean z5 = this.f43098d;
        int i11 = this.f43097c;
        MessageDigest messageDigest = this.f43096b;
        if (z5) {
            try {
                return new e((MessageDigest) messageDigest.clone(), i11);
            } catch (CloneNotSupportedException unused) {
            }
        }
        try {
            return new e(MessageDigest.getInstance(messageDigest.getAlgorithm()), i11);
        } catch (NoSuchAlgorithmException e10) {
            throw new AssertionError(e10);
        }
    }

    public final String toString() {
        return this.f43099e;
    }
}
