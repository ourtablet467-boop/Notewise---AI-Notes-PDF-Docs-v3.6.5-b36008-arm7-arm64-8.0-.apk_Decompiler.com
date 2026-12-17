package t3;

import h4.f;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import k2.h0;
import n2.r;
import na.dh;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends dh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39749a;

    @Override // na.dh
    public final h0 b(s3.a aVar, ByteBuffer byteBuffer) {
        switch (this.f39749a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                f fVar = new f(byteBuffer.limit(), byteBuffer.array());
                int i11 = 12;
                fVar.p(12);
                int iD = (fVar.d() + fVar.g(12)) - 4;
                fVar.p(44);
                fVar.q(fVar.g(12));
                fVar.p(16);
                ArrayList arrayList = new ArrayList();
                while (fVar.d() < iD) {
                    fVar.p(48);
                    int iG = fVar.g(8);
                    fVar.p(4);
                    int iD2 = fVar.d() + fVar.g(i11);
                    String str = null;
                    String str2 = null;
                    while (fVar.d() < iD2) {
                        int iG2 = fVar.g(8);
                        int iG3 = fVar.g(8);
                        int iD3 = fVar.d() + iG3;
                        if (iG2 == 2) {
                            int iG4 = fVar.g(16);
                            fVar.p(8);
                            if (iG4 == 3) {
                                while (fVar.d() < iD3) {
                                    int iG5 = fVar.g(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[iG5];
                                    fVar.j(iG5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int iG6 = fVar.g(8);
                                    for (int i12 = 0; i12 < iG6; i12++) {
                                        fVar.q(fVar.g(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (iG2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[iG3];
                            fVar.j(iG3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        fVar.n(iD3 * 8);
                    }
                    fVar.n(iD2 * 8);
                    if (str != null && str2 != null) {
                        arrayList.add(new a(iG, str.concat(str2)));
                    }
                    i11 = 12;
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new h0(arrayList);
            default:
                r rVar = new r(byteBuffer.limit(), byteBuffer.array());
                String strU = rVar.u();
                strU.getClass();
                String strU2 = rVar.u();
                strU2.getClass();
                return new h0(new u3.a(strU, strU2, rVar.t(), rVar.t(), Arrays.copyOfRange(rVar.f29710a, rVar.f29711b, rVar.f29712c)));
        }
    }
}
