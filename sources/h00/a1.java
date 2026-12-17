package h00;

import com.onesignal.common.IVU.hoJsJDhUUYm;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a1 f20922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a1[] f20923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a1[] f20924f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f00.k1 f20926c;

    /* JADX INFO: Fake field, exist only in values array */
    a1 EF0;

    public a1(String str, int i11, int i12, f00.k1 k1Var) {
        super(str, i11);
        this.f20925b = i12;
        String str2 = "HTTP/2 error code: " + name();
        this.f20926c = k1Var.g(k1Var.f18826b != null ? a2.b.k(z.d.d(str2, " ("), k1Var.f18826b, ")") : str2);
    }

    public static a1 valueOf(String str) {
        return (a1) Enum.valueOf(a1.class, str);
    }

    public static a1[] values() {
        return (a1[]) f20924f.clone();
    }

    static {
        f00.k1 k1Var = f00.k1.f18822n;
        a1 a1Var = new a1("NO_ERROR", 0, 0, k1Var);
        f00.k1 k1Var2 = f00.k1.f18821m;
        a1 a1Var2 = new a1("PROTOCOL_ERROR", 1, 1, k1Var2);
        a1 a1Var3 = new a1("INTERNAL_ERROR", 2, 2, k1Var2);
        f20922d = a1Var3;
        f20924f = new a1[]{a1Var, a1Var2, a1Var3, new a1("FLOW_CONTROL_ERROR", 3, 3, k1Var2), new a1("SETTINGS_TIMEOUT", 4, 4, k1Var2), new a1(hoJsJDhUUYm.QRjGzfTjLrnkpS, 5, 5, k1Var2), new a1("FRAME_SIZE_ERROR", 6, 6, k1Var2), new a1("REFUSED_STREAM", 7, 7, k1Var), new a1("CANCEL", 8, 8, f00.k1.f18815f), new a1("COMPRESSION_ERROR", 9, 9, k1Var2), new a1("CONNECT_ERROR", 10, 10, k1Var2), new a1("ENHANCE_YOUR_CALM", 11, 11, f00.k1.k.g("Bandwidth exhausted")), new a1("INADEQUATE_SECURITY", 12, 12, f00.k1.f18818i.g("Permission denied as protocol is not secure enough to call")), new a1("HTTP_1_1_REQUIRED", 13, 13, f00.k1.f18816g)};
        a1[] a1VarArrValues = values();
        a1[] a1VarArr = new a1[a1VarArrValues[a1VarArrValues.length - 1].f20925b + 1];
        for (a1 a1Var4 : a1VarArrValues) {
            a1VarArr[a1Var4.f20925b] = a1Var4;
        }
        f20923e = a1VarArr;
    }
}
