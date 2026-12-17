package k2;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Objects;
import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {
    public static final f0 B;
    public final uc.f1 A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f25495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f25496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f25497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence f25498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f25499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f25500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f25501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f25502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f25503i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f25504j;
    public final Boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f25505l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f25506m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Integer f25507n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Integer f25508o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Integer f25509p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Integer f25510q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Integer f25511r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final CharSequence f25512s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final CharSequence f25513t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CharSequence f25514u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Integer f25515v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Integer f25516w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final CharSequence f25517x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final CharSequence f25518y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Integer f25519z;

    static {
        e0 e0Var = new e0();
        int i11 = uc.f1.f41183c;
        e0Var.f25490z = w3.f41348e;
        B = new f0(e0Var);
        a.b0(0, 1, 2, 3, 4);
        a.b0(5, 6, 8, 9, 10);
        a.b0(11, 12, 13, 14, 15);
        a.b0(16, 17, 18, 19, 20);
        a.b0(21, 22, 23, 24, 25);
        a.b0(26, 27, 28, 29, 30);
        a.b0(31, 32, 33, 34, 1000);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v8, types: [int] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public f0(e0 e0Var) {
        Boolean boolValueOf = e0Var.k;
        Integer numValueOf = e0Var.f25475j;
        Integer numValueOf2 = e0Var.f25489y;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                ?? r11 = 0;
                if (numValueOf2 != null) {
                    ?? r12 = true;
                    switch (numValueOf2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                            break;
                        case 20:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                            r12 = 0;
                            break;
                        case 21:
                            r12 = 2;
                            break;
                        case 22:
                            r12 = 3;
                            break;
                        case 23:
                            r12 = 4;
                            break;
                        case 24:
                            r12 = 5;
                            break;
                        case 25:
                            r12 = 6;
                            break;
                        default:
                            r12 = 0;
                            break;
                    }
                    r11 = r12;
                }
                numValueOf = Integer.valueOf((int) r11);
            }
            this.f25495a = e0Var.f25466a;
            this.f25496b = e0Var.f25467b;
            this.f25497c = e0Var.f25468c;
            this.f25498d = e0Var.f25469d;
            this.f25499e = e0Var.f25470e;
            this.f25500f = e0Var.f25471f;
            this.f25501g = e0Var.f25472g;
            this.f25502h = e0Var.f25473h;
            this.f25503i = e0Var.f25474i;
            this.f25504j = numValueOf;
            this.k = boolValueOf;
            Integer num = e0Var.f25476l;
            this.f25505l = num;
            this.f25506m = num;
            this.f25507n = e0Var.f25477m;
            this.f25508o = e0Var.f25478n;
            this.f25509p = e0Var.f25479o;
            this.f25510q = e0Var.f25480p;
            this.f25511r = e0Var.f25481q;
            this.f25512s = e0Var.f25482r;
            this.f25513t = e0Var.f25483s;
            this.f25514u = e0Var.f25484t;
            this.f25515v = e0Var.f25485u;
            this.f25516w = e0Var.f25486v;
            this.f25517x = e0Var.f25487w;
            this.f25518y = e0Var.f25488x;
            this.f25519z = numValueOf2;
            this.A = e0Var.f25490z;
        }
        if (numValueOf != null) {
            boolean z5 = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z5);
            if (z5 && numValueOf2 == null) {
                int i11 = 0;
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i11 = 21;
                        break;
                    case 3:
                        i11 = 22;
                        break;
                    case 4:
                        i11 = 23;
                        break;
                    case 5:
                        i11 = 24;
                        break;
                    case 6:
                        i11 = 25;
                        break;
                    default:
                        i11 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i11);
            }
        }
        this.f25495a = e0Var.f25466a;
        this.f25496b = e0Var.f25467b;
        this.f25497c = e0Var.f25468c;
        this.f25498d = e0Var.f25469d;
        this.f25499e = e0Var.f25470e;
        this.f25500f = e0Var.f25471f;
        this.f25501g = e0Var.f25472g;
        this.f25502h = e0Var.f25473h;
        this.f25503i = e0Var.f25474i;
        this.f25504j = numValueOf;
        this.k = boolValueOf;
        Integer num2 = e0Var.f25476l;
        this.f25505l = num2;
        this.f25506m = num2;
        this.f25507n = e0Var.f25477m;
        this.f25508o = e0Var.f25478n;
        this.f25509p = e0Var.f25479o;
        this.f25510q = e0Var.f25480p;
        this.f25511r = e0Var.f25481q;
        this.f25512s = e0Var.f25482r;
        this.f25513t = e0Var.f25483s;
        this.f25514u = e0Var.f25484t;
        this.f25515v = e0Var.f25485u;
        this.f25516w = e0Var.f25486v;
        this.f25517x = e0Var.f25487w;
        this.f25518y = e0Var.f25488x;
        this.f25519z = numValueOf2;
        this.A = e0Var.f25490z;
    }

    public final e0 a() {
        e0 e0Var = new e0();
        e0Var.f25466a = this.f25495a;
        e0Var.f25467b = this.f25496b;
        e0Var.f25468c = this.f25497c;
        e0Var.f25469d = this.f25498d;
        e0Var.f25470e = this.f25499e;
        e0Var.f25471f = this.f25500f;
        e0Var.f25472g = this.f25501g;
        e0Var.f25473h = this.f25502h;
        e0Var.f25474i = this.f25503i;
        e0Var.f25475j = this.f25504j;
        e0Var.k = this.k;
        e0Var.f25476l = this.f25506m;
        e0Var.f25477m = this.f25507n;
        e0Var.f25478n = this.f25508o;
        e0Var.f25479o = this.f25509p;
        e0Var.f25480p = this.f25510q;
        e0Var.f25481q = this.f25511r;
        e0Var.f25482r = this.f25512s;
        e0Var.f25483s = this.f25513t;
        e0Var.f25484t = this.f25514u;
        e0Var.f25485u = this.f25515v;
        e0Var.f25486v = this.f25516w;
        e0Var.f25487w = this.f25517x;
        e0Var.f25488x = this.f25518y;
        e0Var.f25489y = this.f25519z;
        e0Var.f25490z = this.A;
        return e0Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && f0.class == obj.getClass()) {
                f0 f0Var = (f0) obj;
                if (TextUtils.equals(this.f25495a, f0Var.f25495a) && TextUtils.equals(this.f25496b, f0Var.f25496b) && TextUtils.equals(this.f25497c, f0Var.f25497c) && TextUtils.equals(this.f25498d, f0Var.f25498d) && TextUtils.equals(null, null) && TextUtils.equals(null, null) && TextUtils.equals(this.f25499e, f0Var.f25499e) && Arrays.equals(this.f25500f, f0Var.f25500f) && Objects.equals(this.f25501g, f0Var.f25501g) && Objects.equals(this.f25502h, f0Var.f25502h) && Objects.equals(this.f25503i, f0Var.f25503i) && Objects.equals(this.f25504j, f0Var.f25504j) && Objects.equals(this.k, f0Var.k) && Objects.equals(this.f25506m, f0Var.f25506m) && Objects.equals(this.f25507n, f0Var.f25507n) && Objects.equals(this.f25508o, f0Var.f25508o) && Objects.equals(this.f25509p, f0Var.f25509p) && Objects.equals(this.f25510q, f0Var.f25510q) && Objects.equals(this.f25511r, f0Var.f25511r) && TextUtils.equals(this.f25512s, f0Var.f25512s) && TextUtils.equals(this.f25513t, f0Var.f25513t) && TextUtils.equals(this.f25514u, f0Var.f25514u) && Objects.equals(this.f25515v, f0Var.f25515v) && Objects.equals(this.f25516w, f0Var.f25516w) && TextUtils.equals(this.f25517x, f0Var.f25517x) && TextUtils.equals(null, null) && TextUtils.equals(this.f25518y, f0Var.f25518y) && Objects.equals(this.f25519z, f0Var.f25519z) && Objects.equals(this.A, f0Var.A)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.f25495a, this.f25496b, this.f25497c, this.f25498d, null, null, this.f25499e, null, null, null, Integer.valueOf(Arrays.hashCode(this.f25500f)), this.f25501g, null, this.f25502h, this.f25503i, this.f25504j, this.k, null, this.f25506m, this.f25507n, this.f25508o, this.f25509p, this.f25510q, this.f25511r, this.f25512s, this.f25513t, this.f25514u, this.f25515v, this.f25516w, this.f25517x, null, this.f25518y, this.f25519z, true, this.A);
    }
}
