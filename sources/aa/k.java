package aa;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Log;
import b3.i1;
import com.google.android.gms.internal.p000firebaseauthapi.d3;
import com.google.android.gms.internal.p000firebaseauthapi.f4;
import com.google.android.gms.internal.p000firebaseauthapi.f5;
import com.google.android.gms.internal.p000firebaseauthapi.i7;
import com.google.android.gms.internal.p000firebaseauthapi.m7;
import com.google.android.gms.internal.p000firebaseauthapi.q7;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import d7.d0;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import la.b8;
import la.y;
import n2.q;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k implements b, m7, i7, d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f266c;

    public static k b() {
        String strA = p9.m.f34526c.a("firebase-auth");
        if (TextUtils.isEmpty(strA) || strA.equals(GrsBaseInfo.CountryCodeSource.UNKNOWN)) {
            strA = "-1";
        }
        return new k(strA);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00dc  */
    @Override // d7.d0
    public Object a(e7.c cVar, float f10) {
        int i11;
        int iArgb;
        float f11;
        int iArgb2;
        float f12;
        float f13;
        ArrayList arrayList = new ArrayList();
        int i12 = 1;
        int i13 = 0;
        boolean z5 = cVar.w0() == 1;
        if (z5) {
            cVar.s();
        }
        while (cVar.A()) {
            arrayList.add(Float.valueOf((float) cVar.D()));
        }
        int i14 = 2;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.f266c = 2;
        }
        if (z5) {
            cVar.u();
        }
        if (this.f266c == -1) {
            this.f266c = arrayList.size() / 4;
        }
        int i15 = this.f266c;
        float[] fArr = new float[i15];
        int[] iArr = new int[i15];
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            i11 = this.f266c * 4;
            if (i16 >= i11) {
                break;
            }
            int i19 = i16 / 4;
            double dFloatValue = ((Float) arrayList.get(i16)).floatValue();
            int i21 = i13;
            int i22 = i16 % 4;
            if (i22 != 0) {
                if (i22 == i12) {
                    i17 = (int) (dFloatValue * 255.0d);
                } else if (i22 == 2) {
                    i18 = (int) (dFloatValue * 255.0d);
                } else if (i22 == 3) {
                    iArr[i19] = Color.argb(255, i17, i18, (int) (dFloatValue * 255.0d));
                }
            } else if (i19 > 0) {
                float f14 = (float) dFloatValue;
                if (fArr[i19 - 1] >= f14) {
                    fArr[i19] = f14 + 0.01f;
                } else {
                    fArr[i19] = (float) dFloatValue;
                }
            } else {
                fArr[i19] = (float) dFloatValue;
            }
            i16++;
            i13 = i21;
            i12 = 1;
        }
        int i23 = i13;
        a7.c cVar2 = new a7.c(fArr, iArr);
        if (arrayList.size() <= i11) {
            return cVar2;
        }
        int size = (arrayList.size() - i11) / 2;
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        int i24 = i23;
        while (i11 < arrayList.size()) {
            if (i11 % 2 == 0) {
                fArr2[i24] = ((Float) arrayList.get(i11)).floatValue();
            } else {
                fArr3[i24] = ((Float) arrayList.get(i11)).floatValue();
                i24++;
            }
            i11++;
        }
        float[] fArrCopyOf = cVar2.f117a;
        if (fArrCopyOf.length == 0) {
            fArrCopyOf = fArr2;
        } else if (size != 0) {
            int length = fArrCopyOf.length + size;
            float[] fArr4 = new float[length];
            int i25 = i23;
            int i26 = i25;
            int i27 = i26;
            int i28 = i27;
            while (i25 < length) {
                float f15 = i27 < fArrCopyOf.length ? fArrCopyOf[i27] : Float.NaN;
                float f16 = i28 < size ? fArr2[i28] : Float.NaN;
                if (Float.isNaN(f16) || f15 < f16) {
                    fArr4[i25] = f15;
                    i27++;
                } else if (Float.isNaN(f15) || f16 < f15) {
                    fArr4[i25] = f16;
                    i28++;
                } else {
                    fArr4[i25] = f15;
                    i27++;
                    i28++;
                    i26++;
                }
                i25++;
            }
            fArrCopyOf = i26 == 0 ? fArr4 : Arrays.copyOf(fArr4, length - i26);
        }
        int length2 = fArrCopyOf.length;
        int[] iArr2 = new int[length2];
        int i29 = i23;
        while (i29 < length2) {
            float f17 = fArrCopyOf[i29];
            int iBinarySearch = Arrays.binarySearch(fArr, f17);
            int iBinarySearch2 = Arrays.binarySearch(fArr2, f17);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                float f18 = fArr3[iBinarySearch2];
                if (i15 < 2 || f17 == fArr[i23]) {
                    iArgb = iArr[i23];
                } else {
                    int i31 = 1;
                    while (true) {
                        if (i31 >= i15) {
                            throw new IllegalArgumentException("Unreachable code.");
                        }
                        f11 = fArr[i31];
                        if (f11 >= f17 || i31 == i15 - 1) {
                            break;
                        }
                        i31++;
                    }
                    if (i31 != i15 - 1 || f17 < f11) {
                        int i32 = i31 - 1;
                        float f19 = fArr[i32];
                        int iC = b8.c(iArr[i32], (f17 - f19) / (f11 - f19), iArr[i31]);
                        iArgb = Color.argb((int) (f18 * 255.0f), Color.red(iC), Color.green(iC), Color.blue(iC));
                    } else {
                        iArgb = Color.argb((int) (f18 * 255.0f), Color.red(iArr[i31]), Color.green(iArr[i31]), Color.blue(iArr[i31]));
                    }
                }
                iArr2[i29] = iArgb;
            } else {
                int i33 = iArr[iBinarySearch];
                if (size < i14 || f17 <= fArr2[i23]) {
                    iArgb2 = Color.argb((int) (fArr3[i23] * 255.0f), Color.red(i33), Color.green(i33), Color.blue(i33));
                } else {
                    int i34 = 1;
                    while (true) {
                        if (i34 >= size) {
                            throw new IllegalArgumentException("Unreachable code.");
                        }
                        f12 = fArr2[i34];
                        if (f12 >= f17 || i34 == size - 1) {
                            break;
                        }
                        i34++;
                    }
                    if (f12 <= f17) {
                        f13 = fArr3[i34];
                    } else {
                        int i35 = i34 - 1;
                        float f21 = fArr2[i35];
                        f13 = f7.g.f(fArr3[i35], fArr3[i34], (f17 - f21) / (f12 - f21));
                    }
                    iArgb2 = Color.argb((int) (f13 * 255.0f), Color.red(i33), Color.green(i33), Color.blue(i33));
                }
                iArr2[i29] = iArgb2;
            }
            i29++;
            i14 = 2;
        }
        return new a7.c(fArrCopyOf, iArr2);
    }

    @Override // aa.b
    public int c(Context context, String str, boolean z5) {
        return 0;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.i7
    public byte[] d(int i11, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr2.length < i11) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (bArr.length != this.f266c) {
            throw new GeneralSecurityException("invalid key size");
        }
        SecretKeySpec secretKeySpecC = f5.c(bArr);
        int i12 = i11 + 12;
        if (bArr2.length < i11 + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecA = f5.a(bArr2, i11, 12);
        Cipher cipherB = f5.b();
        cipherB.init(2, secretKeySpecC, algorithmParameterSpecA);
        return cipherB.doFinal(bArr2, i12, (bArr2.length - i11) - 12);
    }

    @Override // aa.b
    public int e(Context context, String str) {
        return this.f266c;
    }

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.m7
    public byte[] f(byte[] bArr, byte[] bArr2, byte[] bArr3, int i11, byte[] bArr4) throws GeneralSecurityException {
        if (bArr.length != this.f266c) {
            throw new InvalidAlgorithmParameterException(q.g(bArr.length, "Unexpected key length: "));
        }
        if (!cg.i.c(2)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        SecretKeySpec secretKeySpecC = f5.c(bArr);
        if (bArr2.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        if (bArr3.length < i11 + 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecA = f5.a(bArr2, 0, bArr2.length);
        Cipher cipherB = f5.b();
        cipherB.init(2, secretKeySpecC, algorithmParameterSpecA);
        if (bArr4.length != 0) {
            cipherB.updateAAD(bArr4);
        }
        return cipherB.doFinal(bArr3, i11, bArr3.length - i11);
    }

    public String g() {
        return df.f.k("X", Integer.toString(this.f266c));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.m7, com.google.android.gms.internal.p000firebaseauthapi.i7
    public int zza() {
        switch (this.f265b) {
            case 2:
                break;
        }
        return this.f266c;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.m7
    public byte[] zzc() throws GeneralSecurityException {
        int i11 = this.f266c;
        if (i11 == 16) {
            return q7.f5564i;
        }
        if (i11 == 32) {
            return q7.f5565j;
        }
        throw new GeneralSecurityException("Could not determine HPKE AEAD ID");
    }

    public /* synthetic */ k(int i11, int i12, byte b11) {
        this.f265b = i12;
        this.f266c = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public k(f4 f4Var) throws GeneralSecurityException {
        this.f265b = 3;
        if (f4Var.f5149b != 12) {
            throw new GeneralSecurityException("invalid IV size");
        }
        if (f4Var.f5150c != 16) {
            throw new GeneralSecurityException("invalid tag size");
        }
        if (f4Var.f5151d != d3.f5054t) {
            throw new GeneralSecurityException("invalid variant");
        }
        this.f266c = f4Var.f5148a;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public k(int i11) throws InvalidAlgorithmParameterException {
        this.f265b = 2;
        if (i11 != 16 && i11 != 32) {
            throw new InvalidAlgorithmParameterException(q.g(i11, "Unsupported key length: "));
        }
        this.f266c = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [int] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0081 -> B:16:0x0084). Please report as a decompilation issue!!! */
    public k(String str) {
        ?? r11;
        this.f265b = 1;
        ?? r12 = 3;
        try {
            List listO = i1.n().o(str);
            if (listO.size() == 1) {
                str = Integer.parseInt(str);
                r12 = r12;
            } else if (listO.size() >= 3) {
                r11 = r12;
                r12 = r12;
                str = Integer.parseInt((String) listO.get(2)) + (Integer.parseInt((String) listO.get(1)) * 1000) + (Integer.parseInt((String) listO.get(0)) * 1000000);
            } else {
                r11 = r12;
                str = -1;
                r12 = r11;
            }
        } catch (IllegalArgumentException e10) {
            boolean zIsLoggable = Log.isLoggable("LibraryVersionContainer", r12);
            r11 = zIsLoggable;
            if (zIsLoggable) {
                String str2 = "Version code parsing failed for: %s with exception %s.";
                String.format(str2, str, e10);
                r11 = str2;
            }
        }
        this.f266c = str;
    }

    public k(int i11, int i12) {
        this.f265b = 10;
        boolean z5 = true;
        y.b((i11 & 1) == i11, "Generator ID %d contains more than %d reserved bits", Integer.valueOf(i11), 1);
        if ((i12 & 1) != i11) {
            z5 = false;
        }
        y.b(z5, "Cannot supply target ID from different generator ID", new Object[0]);
        this.f266c = i12;
    }

    public k() {
        this.f265b = 8;
        this.f266c = j20.f.f24486n.getAndIncrement();
    }
}
