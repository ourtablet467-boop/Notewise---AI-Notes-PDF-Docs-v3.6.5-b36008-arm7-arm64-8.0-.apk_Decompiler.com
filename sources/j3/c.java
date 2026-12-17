package j3;

import androidx.media3.common.ParserException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f24569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f24572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f24573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f24574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f24575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f24576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f24577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f24578j;
    public final float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f24579l;

    public c(ArrayList arrayList, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, float f10, String str) {
        this.f24569a = arrayList;
        this.f24570b = i11;
        this.f24571c = i12;
        this.f24572d = i13;
        this.f24573e = i14;
        this.f24574f = i15;
        this.f24575g = i16;
        this.f24576h = i17;
        this.f24577i = i18;
        this.f24578j = i19;
        this.k = f10;
        this.f24579l = str;
    }

    public static c a(n2.r rVar) throws ParserException {
        String str;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        float f10;
        int i17;
        int i18;
        try {
            rVar.N(4);
            int iZ = (rVar.z() & 3) + 1;
            if (iZ == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iZ2 = rVar.z() & 31;
            for (int i19 = 0; i19 < iZ2; i19++) {
                int iG = rVar.G();
                int i21 = rVar.f29711b;
                rVar.N(iG);
                byte[] bArr = rVar.f29710a;
                byte[] bArr2 = new byte[iG + 4];
                System.arraycopy(n2.c.f29640a, 0, bArr2, 0, 4);
                System.arraycopy(bArr, i21, bArr2, 4, iG);
                arrayList.add(bArr2);
            }
            int iZ3 = rVar.z();
            for (int i22 = 0; i22 < iZ3; i22++) {
                int iG2 = rVar.G();
                int i23 = rVar.f29711b;
                rVar.N(iG2);
                byte[] bArr3 = rVar.f29710a;
                byte[] bArr4 = new byte[iG2 + 4];
                System.arraycopy(n2.c.f29640a, 0, bArr4, 0, 4);
                System.arraycopy(bArr3, i23, bArr4, 4, iG2);
                arrayList.add(bArr4);
            }
            if (iZ2 > 0) {
                o2.m mVarM = o2.n.m((byte[]) arrayList.get(0), 4, ((byte[]) arrayList.get(0)).length);
                int i24 = mVarM.f31386e;
                int i25 = mVarM.f31387f;
                int i26 = mVarM.f31389h + 8;
                int i27 = mVarM.f31390i + 8;
                int i28 = mVarM.f31396p;
                int i29 = mVarM.f31397q;
                int i31 = mVarM.f31398r;
                int i32 = mVarM.f31399s;
                float f11 = mVarM.f31388g;
                int i33 = mVarM.f31382a;
                int i34 = mVarM.f31383b;
                int i35 = mVarM.f31384c;
                byte[] bArr5 = n2.c.f29640a;
                str = String.format("avc1.%02X%02X%02X", Integer.valueOf(i33), Integer.valueOf(i34), Integer.valueOf(i35));
                i14 = i29;
                i15 = i31;
                i16 = i32;
                f10 = f11;
                i12 = i25;
                i13 = i26;
                i17 = i27;
                i18 = i28;
                i11 = i24;
            } else {
                str = null;
                i11 = -1;
                i12 = -1;
                i13 = -1;
                i14 = -1;
                i15 = -1;
                i16 = 16;
                f10 = 1.0f;
                i17 = -1;
                i18 = -1;
            }
            return new c(arrayList, iZ, i11, i12, i13, i17, i18, i14, i15, i16, f10, str);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw ParserException.a("Error parsing AVC config", e10);
        }
    }
}
