package h3;

import android.util.Base64;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements tc.b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21673b;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f21673b) {
            case 0:
                try {
                    return Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                } catch (Exception e10) {
                    throw new IllegalStateException(e10);
                }
            case 1:
                return new r2.h();
            case 2:
                byte[] bArr = new byte[12];
                s2.h.f38876i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            default:
                throw new IllegalStateException();
        }
    }
}
