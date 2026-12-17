package e7;

import com.google.android.gms.internal.p000firebaseauthapi.e9;
import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f17922f = new String[128];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f17924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String[] f17925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f17926e;

    static {
        for (int i11 = 0; i11 <= 31; i11++) {
            f17922f[i11] = String.format("\\u%04x", Integer.valueOf(i11));
        }
        String[] strArr = f17922f;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public abstract boolean A();

    public abstract boolean B();

    public abstract int C0(e9 e9Var);

    public abstract double D();

    public abstract int I();

    public abstract void K0();

    public abstract void S0();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void T0(String str) throws b {
        StringBuilder sbD = z.d.d(str, " at path ");
        sbD.append(z());
        throw new b(sbD.toString());
    }

    public abstract void s();

    public abstract void t();

    public abstract void u();

    public abstract String v0();

    public abstract void w();

    public abstract int w0();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void x0(int i11) {
        int i12 = this.f17923b;
        int[] iArr = this.f17924c;
        if (i12 == iArr.length) {
            if (i12 == 256) {
                throw new a("Nesting too deep at " + z(), 0);
            }
            this.f17924c = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f17925d;
            this.f17925d = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f17926e;
            this.f17926e = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f17924c;
        int i13 = this.f17923b;
        this.f17923b = i13 + 1;
        iArr3[i13] = i11;
    }

    public final String z() {
        int i11 = this.f17923b;
        int[] iArr = this.f17924c;
        String[] strArr = this.f17925d;
        int[] iArr2 = this.f17926e;
        StringBuilder sb2 = new StringBuilder("$");
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = iArr[i12];
            if (i13 == 1 || i13 == 2) {
                sb2.append('[');
                sb2.append(iArr2[i12]);
                sb2.append(']');
            } else {
                if (i13 == 3 || i13 == 4 || i13 == 5) {
                    sb2.append('.');
                    String str = strArr[i12];
                    if (str != null) {
                        sb2.append(str);
                    }
                }
            }
        }
        return sb2.toString();
    }
}
