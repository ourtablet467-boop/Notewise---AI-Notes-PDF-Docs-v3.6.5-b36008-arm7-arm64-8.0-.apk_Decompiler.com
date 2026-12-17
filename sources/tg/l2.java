package tg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l2 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    public static final int ARRAY_VALUE_FIELD_NUMBER = 9;
    public static final int BOOLEAN_VALUE_FIELD_NUMBER = 1;
    public static final int BYTES_VALUE_FIELD_NUMBER = 18;
    private static final l2 DEFAULT_INSTANCE;
    public static final int DOUBLE_VALUE_FIELD_NUMBER = 3;
    public static final int FIELD_REFERENCE_VALUE_FIELD_NUMBER = 19;
    public static final int FUNCTION_VALUE_FIELD_NUMBER = 20;
    public static final int GEO_POINT_VALUE_FIELD_NUMBER = 8;
    public static final int INTEGER_VALUE_FIELD_NUMBER = 2;
    public static final int MAP_VALUE_FIELD_NUMBER = 6;
    public static final int NULL_VALUE_FIELD_NUMBER = 11;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int PIPELINE_VALUE_FIELD_NUMBER = 21;
    public static final int REFERENCE_VALUE_FIELD_NUMBER = 5;
    public static final int STRING_VALUE_FIELD_NUMBER = 17;
    public static final int TIMESTAMP_VALUE_FIELD_NUMBER = 10;
    public static final int VARIABLE_REFERENCE_VALUE_FIELD_NUMBER = 22;
    private int valueTypeCase_ = 0;
    private Object valueType_;

    static {
        l2 l2Var = new l2();
        DEFAULT_INSTANCE = l2Var;
        com.google.protobuf.l0.registerDefaultInstance(l2.class, l2Var);
    }

    public static l2 B() {
        return DEFAULT_INSTANCE;
    }

    public static k2 T() {
        return (k2) DEFAULT_INSTANCE.createBuilder();
    }

    public static void l(l2 l2Var, com.google.protobuf.t2 t2Var) {
        l2Var.getClass();
        t2Var.getClass();
        l2Var.valueType_ = t2Var;
        l2Var.valueTypeCase_ = 10;
    }

    public static void m(String str, l2 l2Var) {
        l2Var.getClass();
        str.getClass();
        l2Var.valueTypeCase_ = 17;
        l2Var.valueType_ = str;
    }

    public static void n(l2 l2Var, com.google.protobuf.m mVar) {
        l2Var.getClass();
        mVar.getClass();
        l2Var.valueTypeCase_ = 18;
        l2Var.valueType_ = mVar;
    }

    public static void o(String str, l2 l2Var) {
        l2Var.getClass();
        str.getClass();
        l2Var.valueTypeCase_ = 5;
        l2Var.valueType_ = str;
    }

    public static void p(l2 l2Var, th.b bVar) {
        l2Var.getClass();
        bVar.getClass();
        l2Var.valueType_ = bVar;
        l2Var.valueTypeCase_ = 8;
    }

    public static void q(d dVar, l2 l2Var) {
        l2Var.getClass();
        dVar.getClass();
        l2Var.valueType_ = dVar;
        l2Var.valueTypeCase_ = 9;
    }

    public static void r(l2 l2Var, g0 g0Var) {
        l2Var.getClass();
        g0Var.getClass();
        l2Var.valueType_ = g0Var;
        l2Var.valueTypeCase_ = 6;
    }

    public static void s(l2 l2Var) {
        l2Var.getClass();
        l2Var.valueType_ = Integer.valueOf(com.google.protobuf.d2.NULL_VALUE.getNumber());
        l2Var.valueTypeCase_ = 11;
    }

    public static void t(String str, l2 l2Var) {
        l2Var.getClass();
        str.getClass();
        l2Var.valueTypeCase_ = 19;
        l2Var.valueType_ = str;
    }

    public static void u(z zVar, l2 l2Var) {
        l2Var.getClass();
        zVar.getClass();
        l2Var.valueType_ = zVar;
        l2Var.valueTypeCase_ = 20;
    }

    public static void v(l2 l2Var, boolean z5) {
        l2Var.valueTypeCase_ = 1;
        l2Var.valueType_ = Boolean.valueOf(z5);
    }

    public static void w(l2 l2Var, long j11) {
        l2Var.valueTypeCase_ = 2;
        l2Var.valueType_ = Long.valueOf(j11);
    }

    public static void x(l2 l2Var, double d11) {
        l2Var.valueTypeCase_ = 3;
        l2Var.valueType_ = Double.valueOf(d11);
    }

    public final com.google.protobuf.m A() {
        return this.valueTypeCase_ == 18 ? (com.google.protobuf.m) this.valueType_ : com.google.protobuf.m.f9914c;
    }

    public final double C() {
        if (this.valueTypeCase_ == 3) {
            return ((Double) this.valueType_).doubleValue();
        }
        return 0.0d;
    }

    public final String D() {
        return this.valueTypeCase_ == 19 ? (String) this.valueType_ : "";
    }

    public final z E() {
        return this.valueTypeCase_ == 20 ? (z) this.valueType_ : z.p();
    }

    public final th.b F() {
        return this.valueTypeCase_ == 8 ? (th.b) this.valueType_ : th.b.n();
    }

    public final long G() {
        if (this.valueTypeCase_ == 2) {
            return ((Long) this.valueType_).longValue();
        }
        return 0L;
    }

    public final g0 H() {
        return this.valueTypeCase_ == 6 ? (g0) this.valueType_ : g0.m();
    }

    public final String I() {
        return this.valueTypeCase_ == 5 ? (String) this.valueType_ : "";
    }

    public final String J() {
        return this.valueTypeCase_ == 17 ? (String) this.valueType_ : "";
    }

    public final com.google.protobuf.t2 K() {
        return this.valueTypeCase_ == 10 ? (com.google.protobuf.t2) this.valueType_ : com.google.protobuf.t2.n();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int L() {
        int i11 = this.valueTypeCase_;
        if (i11 == 0) {
            return 16;
        }
        if (i11 == 1) {
            return 2;
        }
        if (i11 == 2) {
            return 3;
        }
        if (i11 == 3) {
            return 4;
        }
        if (i11 == 5) {
            return 8;
        }
        if (i11 == 6) {
            return 11;
        }
        switch (i11) {
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 5;
            case 11:
                return 1;
            default:
                switch (i11) {
                    case 17:
                        return 6;
                    case 18:
                        return 7;
                    case 19:
                        return 12;
                    case 20:
                        return 14;
                    case 21:
                        return 15;
                    case 22:
                        return 13;
                    default:
                        return 0;
                }
        }
    }

    public final boolean M() {
        return this.valueTypeCase_ == 9;
    }

    public final boolean N() {
        return this.valueTypeCase_ == 3;
    }

    public final boolean O() {
        return this.valueTypeCase_ == 2;
    }

    public final boolean P() {
        return this.valueTypeCase_ == 6;
    }

    public final boolean Q() {
        return this.valueTypeCase_ == 11;
    }

    public final boolean R() {
        return this.valueTypeCase_ == 5;
    }

    public final boolean S() {
        return this.valueTypeCase_ == 17;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(com.google.protobuf.k0 k0Var, Object obj, Object obj2) {
        com.google.protobuf.e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000f\u0001\u0000\u0001\u0016\u000f\u0000\u0000\u0000\u0001:\u0000\u00025\u0000\u00033\u0000\u0005Ȼ\u0000\u0006<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b?\u0000\u0011Ȼ\u0000\u0012=\u0000\u0013Ȼ\u0000\u0014<\u0000\u0015<\u0000\u0016Ȼ\u0000", new Object[]{"valueType_", "valueTypeCase_", g0.class, th.b.class, d.class, com.google.protobuf.t2.class, z.class, l0.class});
            case 3:
                return new l2();
            case 4:
                return new k2(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (l2.class) {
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

    public final d y() {
        return this.valueTypeCase_ == 9 ? (d) this.valueType_ : d.o();
    }

    public final boolean z() {
        if (this.valueTypeCase_ == 1) {
            return ((Boolean) this.valueType_).booleanValue();
        }
        return false;
    }
}
