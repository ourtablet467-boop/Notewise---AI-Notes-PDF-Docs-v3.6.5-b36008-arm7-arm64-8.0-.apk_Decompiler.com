package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class s1 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    public static final int ARRAY_VALUE_FIELD_NUMBER = 7;
    public static final int BOOLEAN_VALUE_FIELD_NUMBER = 2;
    public static final int BYTES_VALUE_FIELD_NUMBER = 5;
    private static final s1 DEFAULT_INSTANCE;
    public static final int DOUBLE_VALUE_FIELD_NUMBER = 6;
    public static final int INT_VALUE_FIELD_NUMBER = 3;
    public static final int NULL_VALUE_FIELD_NUMBER = 8;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int STRING_VALUE_FIELD_NUMBER = 4;
    public static final int TIMESTAMP_VALUE_FIELD_NUMBER = 1;
    private int valueCase_ = 0;
    private Object value_;

    static {
        s1 s1Var = new s1();
        DEFAULT_INSTANCE = s1Var;
        com.google.protobuf.l0.registerDefaultInstance(s1.class, s1Var);
    }

    public static void l(q1 q1Var, s1 s1Var) {
        s1Var.getClass();
        q1Var.getClass();
        s1Var.value_ = q1Var;
        s1Var.valueCase_ = 7;
    }

    public static void m(s1 s1Var, boolean z5) {
        s1Var.valueCase_ = 2;
        s1Var.value_ = Boolean.valueOf(z5);
    }

    public static void n(s1 s1Var, com.google.protobuf.l lVar) {
        s1Var.getClass();
        s1Var.valueCase_ = 5;
        s1Var.value_ = lVar;
    }

    public static void o(s1 s1Var, double d11) {
        s1Var.valueCase_ = 6;
        s1Var.value_ = Double.valueOf(d11);
    }

    public static void p(s1 s1Var, long j11) {
        s1Var.valueCase_ = 3;
        s1Var.value_ = Long.valueOf(j11);
    }

    public static void q(s1 s1Var) {
        s1Var.getClass();
        s1Var.value_ = Integer.valueOf(com.google.protobuf.d2.NULL_VALUE.getNumber());
        s1Var.valueCase_ = 8;
    }

    public static void r(s1 s1Var, String str) {
        s1Var.getClass();
        str.getClass();
        s1Var.valueCase_ = 4;
        s1Var.value_ = str;
    }

    public static void s(s1 s1Var, u1 u1Var) {
        s1Var.getClass();
        u1Var.getClass();
        s1Var.value_ = u1Var;
        s1Var.valueCase_ = 1;
    }

    public static s1 t() {
        return DEFAULT_INSTANCE;
    }

    public static r1 u() {
        return (r1) DEFAULT_INSTANCE.createBuilder();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001<\u0000\u0002:\u0000\u00035\u0000\u0004Ȼ\u0000\u0005=\u0000\u00063\u0000\u0007<\u0000\b?\u0000", new Object[]{"value_", "valueCase_", u1.class, q1.class});
            case 3:
                return new s1();
            case 4:
                return new r1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (s1.class) {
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
}
