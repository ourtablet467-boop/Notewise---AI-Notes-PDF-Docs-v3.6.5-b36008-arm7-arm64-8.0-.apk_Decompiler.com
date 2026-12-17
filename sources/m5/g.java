package m5;

import java.util.Locale;
import k50.r;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f28477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f28478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28479g;

    public g(int i11, int i12, String name, String type, String str, boolean z5) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f28473a = name;
        this.f28474b = type;
        this.f28475c = z5;
        this.f28476d = i11;
        this.f28477e = str;
        this.f28478f = i12;
        int i13 = 5;
        if (type != null) {
            String upperCase = type.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (r.f(upperCase, "INT", false)) {
                i13 = 3;
            } else if (r.f(upperCase, "CHAR", false) || r.f(upperCase, "CLOB", false) || r.f(upperCase, "TEXT", false)) {
                i13 = 2;
            } else if (!r.f(upperCase, "BLOB", false)) {
                i13 = (r.f(upperCase, "REAL", false) || r.f(upperCase, "FLOA", false) || r.f(upperCase, "DOUB", false)) ? 4 : 1;
            }
        }
        this.f28479g = i13;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8  */
    public final boolean equals(Object obj) {
        Intrinsics.checkNotNullParameter(this, "<this>");
        if (this != obj) {
            if (obj instanceof g) {
                boolean z5 = this.f28476d > 0;
                g gVar = (g) obj;
                int i11 = gVar.f28478f;
                if (z5 == (gVar.f28476d > 0) && Intrinsics.areEqual(this.f28473a, gVar.f28473a) && this.f28475c == gVar.f28475c) {
                    String str = gVar.f28477e;
                    int i12 = this.f28478f;
                    String str2 = this.f28477e;
                    if ((i12 != 1 || i11 != 2 || str2 == null || k.a(str2, str)) && (i12 != 2 || i11 != 1 || str == null || k.a(str, str2))) {
                        if (i12 == 0 || i12 != i11) {
                            if (this.f28479g == gVar.f28479g) {
                            }
                        } else if (str2 != null) {
                            if (k.a(str2, str)) {
                                if (this.f28479g == gVar.f28479g) {
                                }
                            }
                        } else if (str == null) {
                            if (this.f28479g == gVar.f28479g) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        return (((((this.f28473a.hashCode() * 31) + this.f28479g) * 31) + (this.f28475c ? 1231 : 1237)) * 31) + this.f28476d;
    }

    public final String toString() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        StringBuilder sb2 = new StringBuilder("\n            |Column {\n            |   name = '");
        sb2.append(this.f28473a);
        sb2.append("',\n            |   type = '");
        sb2.append(this.f28474b);
        sb2.append("',\n            |   affinity = '");
        sb2.append(this.f28479g);
        sb2.append("',\n            |   notNull = '");
        sb2.append(this.f28475c);
        sb2.append("',\n            |   primaryKeyPosition = '");
        sb2.append(this.f28476d);
        sb2.append("',\n            |   defaultValue = '");
        String str = this.f28477e;
        if (str == null) {
            str = "undefined";
        }
        sb2.append(str);
        sb2.append("'\n            |}\n        ");
        return k50.k.b(k50.k.d(sb2.toString()));
    }
}
