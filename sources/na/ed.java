package na;

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ed {
    public static uc.f1 a(byte[] bArr) {
        ArrayList arrayList = new ArrayList(bArr.length);
        for (int i11 = 0; i11 < bArr.length; i11 += 4) {
            try {
                arrayList.add(Float.valueOf(ByteBuffer.wrap(bArr, i11, 4).getFloat()));
            } catch (Throwable unused) {
            }
        }
        return uc.f1.n(arrayList);
    }
}
