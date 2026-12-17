package d10;

import g10.d;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f16359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f16360e;

    public a(int i11, String str) {
        if (i11 == 0) {
            throw new NullPointerException("Null type");
        }
        this.f16356a = i11;
        this.f16357b = str;
        this.f16358c = ((z.d.e(i11) ^ 1000003) * 1000003) ^ str.hashCode();
    }

    public static a b(int i11, String str) {
        if (str == null) {
            str = "";
        }
        return new a(i11, str);
    }

    public static a c(d dVar) {
        b10.d dVar2 = dVar.f19837a;
        String str = dVar.f19838b;
        switch (dVar2.ordinal()) {
            case 0:
                return b(1, str);
            case 1:
                return b(2, str);
            case 2:
                return b(3, str);
            case 3:
                return b(4, str);
            case 4:
                return b(5, str);
            case 5:
                return b(6, str);
            case 6:
                return b(7, str);
            case 7:
                return b(8, str);
            default:
                throw new IllegalArgumentException("Unrecognized attributeKey type: " + dVar.f19837a);
        }
    }

    public final d a() {
        d dVarA;
        String str;
        if (this.f16360e == null) {
            int i11 = this.f16356a;
            int iE = z.d.e(i11);
            String str2 = this.f16357b;
            switch (iE) {
                case 0:
                    dVarA = d.a(b10.d.f2069b, str2);
                    break;
                case 1:
                    dVarA = d.a(b10.d.f2070c, str2);
                    break;
                case 2:
                    dVarA = d.a(b10.d.f2071d, str2);
                    break;
                case 3:
                    dVarA = d.a(b10.d.f2072e, str2);
                    break;
                case 4:
                    dVarA = d.a(b10.d.f2073f, str2);
                    break;
                case 5:
                    dVarA = d.a(b10.d.f2074g, str2);
                    break;
                case 6:
                    dVarA = d.a(b10.d.f2075h, str2);
                    break;
                case 7:
                    dVarA = d.a(b10.d.f2076i, str2);
                    break;
                case 8:
                    dVarA = null;
                    break;
                default:
                    switch (i11) {
                        case 1:
                            str = "STRING";
                            break;
                        case 2:
                            str = "BOOLEAN";
                            break;
                        case 3:
                            str = "LONG";
                            break;
                        case 4:
                            str = "DOUBLE";
                            break;
                        case 5:
                            str = "STRING_ARRAY";
                            break;
                        case 6:
                            str = "BOOLEAN_ARRAY";
                            break;
                        case 7:
                            str = "LONG_ARRAY";
                            break;
                        case 8:
                            str = "DOUBLE_ARRAY";
                            break;
                        case 9:
                            str = "EXTENDED_ATTRIBUTES";
                            break;
                        default:
                            str = "null";
                            break;
                    }
                    throw new IllegalArgumentException("Unrecognized extendedAttributeKey type: ".concat(str));
            }
            this.f16360e = dVarA;
        }
        return this.f16360e;
    }

    public final byte[] d() {
        byte[] bArr = this.f16359d;
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = this.f16357b.getBytes(StandardCharsets.UTF_8);
        this.f16359d = bytes;
        return bytes;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return z.d.b(this.f16356a, aVar.f16356a) && this.f16357b.equals(aVar.f16357b);
    }

    public final int hashCode() {
        return this.f16358c;
    }

    public final String toString() {
        return this.f16357b;
    }
}
