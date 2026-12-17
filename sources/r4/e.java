package r4;

import androidx.media3.common.ParserException;
import com.huawei.hms.network.okhttp.PublicSuffixDatabase;
import f3.h;
import j3.n;
import n2.r;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f37669a = {0, 0, 0, 0, 16, 0, -128, 0, 0, -86, 0, 56, -101, 113};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f37670b = {0, 0, PublicSuffixDatabase.f14411i, 7, MessagePack.Code.INT64, 17, -122, 68, MessagePack.Code.EXT16, MessagePack.Code.NEVER_USED, MessagePack.Code.FLOAT32, 0, 0, 0};

    public static boolean a(n nVar) {
        r rVar = new r(8);
        int i11 = h.b(nVar, rVar).f18954a;
        if (i11 != 1380533830 && i11 != 1380333108) {
            return false;
        }
        nVar.v(rVar.f29710a, 0, 4);
        rVar.M(0);
        int iM = rVar.m();
        if (iM == 1463899717) {
            return true;
        }
        n2.a.g("Unsupported form type: " + iM);
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static h b(int i11, n nVar, r rVar) throws ParserException {
        h hVarB = h.b(nVar, rVar);
        while (true) {
            h hVar = hVarB;
            int i12 = hVar.f18954a;
            if (i12 == i11) {
                return hVar;
            }
            k2.a.c0(i12, "Ignoring unknown WAV chunk: ");
            long j11 = hVar.f18955b;
            long j12 = 8 + j11;
            if (j11 % 2 != 0) {
                j12 = 9 + j11;
            }
            if (j12 > 2147483647L) {
                throw ParserException.c("Chunk is too large (~2GB+) to skip; id: " + i12);
            }
            nVar.t((int) j12);
            hVarB = h.b(nVar, rVar);
        }
    }
}
