package n9;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;
import org.msgpack.core.MessagePack;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Callable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f29966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f29968d;

    public /* synthetic */ n(boolean z5, String str, m mVar) {
        this.f29966b = z5;
        this.f29967c = str;
        this.f29968d = mVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        MessageDigest messageDigest;
        boolean z5 = this.f29966b;
        String str = this.f29967c;
        m mVar = this.f29968d;
        String str2 = (z5 || !p.b(str, mVar, true, false).f29985a) ? "not allowed" : "debug cert rejected";
        int i11 = 0;
        while (true) {
            if (i11 >= 2) {
                messageDigest = null;
                break;
            }
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
                if (messageDigest != null) {
                    break;
                }
                i11++;
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        e0.g(messageDigest);
        byte[] bArrDigest = messageDigest.digest(mVar.f29965c);
        int length = bArrDigest.length;
        char[] cArr = new char[length + length];
        int i12 = 0;
        for (byte b11 : bArrDigest) {
            int i13 = (b11 & MessagePack.Code.EXT_TIMESTAMP) >>> 4;
            char[] cArr2 = w9.b.f44131b;
            cArr[i12] = cArr2[i13];
            cArr[i12 + 1] = cArr2[b11 & 15];
            i12 += 2;
        }
        return str2 + ": pkg=" + str + ", sha256=" + new String(cArr) + ", atk=" + z5 + ", ver=12451000.false";
    }
}
