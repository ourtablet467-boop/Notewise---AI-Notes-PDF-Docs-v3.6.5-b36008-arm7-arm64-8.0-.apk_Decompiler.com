package k2;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j f25531h = new j(null, 1, 2, 3, -1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f25535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f25536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25538g;

    static {
        a.b0(0, 1, 2, 3, 4);
        n2.d0.F(5);
    }

    public j(byte[] bArr, int i11, int i12, int i13, int i14, int i15) {
        this.f25532a = i11;
        this.f25533b = i12;
        this.f25534c = i13;
        this.f25535d = bArr;
        this.f25536e = i14;
        this.f25537f = i15;
    }

    public static String a(int i11) {
        if (i11 == -1) {
            return "Unset color range";
        }
        if (i11 != 1) {
            return i11 != 2 ? n2.q.g(i11, "Undefined color range ") : "Limited range";
        }
        return "Full range";
    }

    public static String b(int i11) {
        if (i11 == -1) {
            return "Unset color space";
        }
        if (i11 == 6) {
            return "BT2020";
        }
        if (i11 != 1) {
            return i11 != 2 ? n2.q.g(i11, "Undefined color space ") : "BT601";
        }
        return "BT709";
    }

    public static String c(int i11) {
        if (i11 == -1) {
            return "Unset color transfer";
        }
        if (i11 == 10) {
            return "Gamma 2.2";
        }
        if (i11 == 1) {
            return "Linear";
        }
        if (i11 == 2) {
            return "sRGB";
        }
        if (i11 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i11 != 6) {
            return i11 != 7 ? n2.q.g(i11, "Undefined color transfer ") : "HLG";
        }
        return "ST2084 PQ";
    }

    public static boolean e(j jVar) {
        int i11;
        if (jVar == null) {
            return true;
        }
        int i12 = jVar.f25532a;
        if (i12 == -1 || i12 == 1 || i12 == 2) {
            int i13 = jVar.f25533b;
            if (i13 == -1 || i13 == 2) {
                int i14 = jVar.f25534c;
                if (i14 == -1 || i14 == 3) {
                    if (jVar.f25535d == null && ((i11 = jVar.f25537f) == -1 || i11 == 8)) {
                        int i15 = jVar.f25536e;
                        if (i15 != -1) {
                            if (i15 == 8) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static int f(int i11) {
        if (i11 == 1) {
            return 1;
        }
        if (i11 != 9) {
            return (i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int g(int i11) {
        if (i11 != 1) {
            if (i11 == 4) {
                return 10;
            }
            if (i11 == 13) {
                return 2;
            }
            if (i11 == 16) {
                return 6;
            }
            if (i11 == 18) {
                return 7;
            }
            if (i11 != 6 && i11 != 7) {
                return -1;
            }
        }
        return 3;
    }

    public final boolean d() {
        return (this.f25532a == -1 || this.f25533b == -1 || this.f25534c == -1) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j.class == obj.getClass()) {
            j jVar = (j) obj;
            if (this.f25532a == jVar.f25532a && this.f25533b == jVar.f25533b && this.f25534c == jVar.f25534c && Arrays.equals(this.f25535d, jVar.f25535d) && this.f25536e == jVar.f25536e && this.f25537f == jVar.f25537f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f25538g == 0) {
            this.f25538g = ((((Arrays.hashCode(this.f25535d) + ((((((527 + this.f25532a) * 31) + this.f25533b) * 31) + this.f25534c) * 31)) * 31) + this.f25536e) * 31) + this.f25537f;
        }
        return this.f25538g;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ColorInfo(");
        sb2.append(b(this.f25532a));
        sb2.append(", ");
        sb2.append(a(this.f25533b));
        sb2.append(", ");
        sb2.append(c(this.f25534c));
        sb2.append(", ");
        sb2.append(this.f25535d != null);
        sb2.append(", ");
        String str2 = "NA";
        int i11 = this.f25536e;
        if (i11 != -1) {
            str = i11 + "bit Luma";
        } else {
            str = str2;
        }
        sb2.append(str);
        sb2.append(", ");
        int i12 = this.f25537f;
        if (i12 != -1) {
            str2 = i12 + "bit Chroma";
        }
        return a2.b.k(sb2, str2, ")");
    }
}
