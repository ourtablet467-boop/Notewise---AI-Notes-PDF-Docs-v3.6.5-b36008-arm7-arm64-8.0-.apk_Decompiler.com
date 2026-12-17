package ia;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class v implements Iterable, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v f23272d = new v(w.f23275a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23273b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f23274c;

    static {
        int i11 = t.f23269a;
    }

    public v(byte[] bArr) {
        bArr.getClass();
        this.f23274c = bArr;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public static int f(int i11, int i12, int i13) {
        int i14 = i12 - i11;
        if ((i11 | i12 | i14 | (i13 - i12)) >= 0) {
            return i14;
        }
        if (i11 < 0) {
            throw new IndexOutOfBoundsException(a2.b.f(i11, "Beginning index: ", " < 0"));
        }
        if (i12 < i11) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, "Beginning index larger than ending index: ", i12, ", "));
        }
        throw new IndexOutOfBoundsException(a2.b.e(i12, "End index: ", i13, " >= "));
    }

    public static v g(int i11, byte[] bArr) {
        f(0, i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        return new v(bArr2);
    }

    public byte a(int i11) {
        return this.f23274c[i11];
    }

    public byte b(int i11) {
        return this.f23274c[i11];
    }

    public int c() {
        return 0;
    }

    public int d() {
        return this.f23274c.length;
    }

    public void e(int i11, byte[] bArr) {
        System.arraycopy(this.f23274c, 0, bArr, 0, i11);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof v) && d() == ((v) obj).d()) {
                if (d() != 0) {
                    if (!(obj instanceof v)) {
                        return obj.equals(this);
                    }
                    v vVar = (v) obj;
                    int i11 = this.f23273b;
                    int i12 = vVar.f23273b;
                    if (i11 == 0 || i12 == 0 || i11 == i12) {
                        int iD = d();
                        if (iD > vVar.d()) {
                            throw new IllegalArgumentException("Length too large: " + iD + d());
                        }
                        if (iD > vVar.d()) {
                            throw new IllegalArgumentException(a2.b.e(iD, "Ran off end of other: 0, ", vVar.d(), ", "));
                        }
                        byte[] bArr = vVar.f23274c;
                        int iC = c() + iD;
                        int iC2 = c();
                        int iC3 = vVar.c();
                        while (true) {
                            if (iC2 < iC) {
                                if (this.f23274c[iC2] != bArr[iC3]) {
                                    break;
                                }
                                iC2++;
                                iC3++;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final byte[] h() {
        int iD = d();
        if (iD == 0) {
            return w.f23275a;
        }
        byte[] bArr = new byte[iD];
        e(iD, bArr);
        return bArr;
    }

    public final int hashCode() {
        int i11 = this.f23273b;
        if (i11 != 0) {
            return i11;
        }
        int iD = d();
        int iC = c();
        byte[] bArr = w.f23275a;
        int i12 = iD;
        for (int i13 = iC; i13 < iC + iD; i13++) {
            i12 = (i12 * 31) + this.f23274c[i13];
        }
        if (i12 == 0) {
            i12 = 1;
        }
        this.f23273b = i12;
        return i12;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new androidx.datastore.preferences.protobuf.e(this);
    }

    public final String toString() {
        v uVar;
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iD = d();
        if (d() <= 50) {
            strConcat = a.b(this);
        } else {
            int iF = f(0, 47, d());
            if (iF == 0) {
                uVar = f23272d;
            } else {
                uVar = new u(this.f23274c, c(), iF);
            }
            strConcat = a.b(uVar).concat("...");
        }
        return a2.b.k(a2.b.n(iD, "<ByteString@", hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
