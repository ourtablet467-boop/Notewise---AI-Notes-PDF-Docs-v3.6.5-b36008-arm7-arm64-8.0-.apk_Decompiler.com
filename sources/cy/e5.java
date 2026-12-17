package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e5 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    public static final int BUILT_IN_TEMPLATE_FIELD_NUMBER = 2;
    public static final int CUSTOM_TEMPLATE_FIELD_NUMBER = 3;
    private static final e5 DEFAULT_INSTANCE;
    public static final int PAGE_SIZE_INFO_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.e2 PARSER;
    private int bitField0_;
    private int dataCase_ = 0;
    private Object data_;
    private s4 pageSizeInfo_;

    static {
        e5 e5Var = new e5();
        DEFAULT_INSTANCE = e5Var;
        com.google.protobuf.l0.registerDefaultInstance(e5.class, e5Var);
    }

    public static void l(e5 e5Var, b5 b5Var) {
        e5Var.getClass();
        b5Var.getClass();
        e5Var.data_ = b5Var;
        e5Var.dataCase_ = 2;
    }

    public static void m(e5 e5Var, d5 d5Var) {
        e5Var.getClass();
        d5Var.getClass();
        e5Var.data_ = d5Var;
        e5Var.dataCase_ = 3;
    }

    public static void n(e5 e5Var, s4 s4Var) {
        e5Var.getClass();
        s4Var.getClass();
        e5Var.pageSizeInfo_ = s4Var;
        e5Var.bitField0_ |= 1;
    }

    public static e5 q() {
        return DEFAULT_INSTANCE;
    }

    public static y4 u() {
        return (y4) DEFAULT_INSTANCE.createBuilder();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"data_", "dataCase_", "bitField0_", "pageSizeInfo_", b5.class, d5.class});
            case 3:
                return new e5();
            case 4:
                return new y4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (e5.class) {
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

    public final b5 o() {
        return this.dataCase_ == 2 ? (b5) this.data_ : b5.F();
    }

    public final d5 p() {
        return this.dataCase_ == 3 ? (d5) this.data_ : d5.r();
    }

    public final s4 r() {
        s4 s4VarQ = this.pageSizeInfo_;
        if (s4VarQ == null) {
            s4VarQ = s4.q();
        }
        return s4VarQ;
    }

    public final boolean s() {
        return this.dataCase_ == 2;
    }

    public final boolean t() {
        return this.dataCase_ == 3;
    }
}
