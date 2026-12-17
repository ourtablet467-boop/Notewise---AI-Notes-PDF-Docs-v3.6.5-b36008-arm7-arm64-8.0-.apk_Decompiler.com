package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c6 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    private static final c6 DEFAULT_INSTANCE;
    public static final int ISPXPERMILLIMETERSTABLE_FIELD_NUMBER = 4;
    public static final int MINUNITPERMAXUNIT_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int PXPERMILLIMETER_FIELD_NUMBER = 3;
    public static final int PXPERMINUNITGRADUATION_FIELD_NUMBER = 2;
    public static final int SHOULDDRAWHIGHPRECISIONWHENSTABLE_FIELD_NUMBER = 5;
    private boolean isPxPerMillimeterStable_;
    private int minUnitPerMaxUnit_;
    private float pxPerMillimeter_;
    private float pxPerMinUnitGraduation_;
    private boolean shouldDrawHighPrecisionWhenStable_;

    static {
        c6 c6Var = new c6();
        DEFAULT_INSTANCE = c6Var;
        com.google.protobuf.l0.registerDefaultInstance(c6.class, c6Var);
    }

    public static void l(c6 c6Var, boolean z5) {
        c6Var.isPxPerMillimeterStable_ = z5;
    }

    public static void m(c6 c6Var, int i11) {
        c6Var.minUnitPerMaxUnit_ = i11;
    }

    public static void n(c6 c6Var, float f10) {
        c6Var.pxPerMillimeter_ = f10;
    }

    public static void o(c6 c6Var, float f10) {
        c6Var.pxPerMinUnitGraduation_ = f10;
    }

    public static void p(c6 c6Var, boolean z5) {
        c6Var.shouldDrawHighPrecisionWhenStable_ = z5;
    }

    public static c6 q() {
        return DEFAULT_INSTANCE;
    }

    public static b6 w() {
        return (b6) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(com.google.protobuf.k0 k0Var, Object obj, Object obj2) {
        com.google.protobuf.e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0004\u0002\u0001\u0003\u0001\u0004\u0007\u0005\u0007", new Object[]{"minUnitPerMaxUnit_", "pxPerMinUnitGraduation_", "pxPerMillimeter_", "isPxPerMillimeterStable_", "shouldDrawHighPrecisionWhenStable_"});
            case 3:
                return new c6();
            case 4:
                return new b6(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (c6.class) {
                    try {
                        h0Var = PARSER;
                        if (h0Var == null) {
                            h0Var = new com.google.protobuf.h0(DEFAULT_INSTANCE);
                            PARSER = h0Var;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return h0Var;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final boolean r() {
        return this.isPxPerMillimeterStable_;
    }

    public final int s() {
        return this.minUnitPerMaxUnit_;
    }

    public final float t() {
        return this.pxPerMillimeter_;
    }

    public final float u() {
        return this.pxPerMinUnitGraduation_;
    }

    public final boolean v() {
        return this.shouldDrawHighPrecisionWhenStable_;
    }
}
