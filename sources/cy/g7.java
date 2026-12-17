package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g7 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    public static final int BUILT_IN_TYPE_FIELD_NUMBER = 2;
    private static final g7 DEFAULT_INSTANCE;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int SETTINGS_FIELD_NUMBER = 1;
    private int bitField0_;
    private f7 settings_;
    private int typeCase_ = 0;
    private Object type_;

    static {
        g7 g7Var = new g7();
        DEFAULT_INSTANCE = g7Var;
        com.google.protobuf.l0.registerDefaultInstance(g7.class, g7Var);
    }

    public static void l(g7 g7Var, u6 u6Var) {
        g7Var.getClass();
        g7Var.type_ = Integer.valueOf(u6Var.getNumber());
        g7Var.typeCase_ = 2;
    }

    public static void m(g7 g7Var, f7 f7Var) {
        g7Var.getClass();
        f7Var.getClass();
        g7Var.settings_ = f7Var;
        g7Var.bitField0_ |= 1;
    }

    public static g7 o() {
        return DEFAULT_INSTANCE;
    }

    public static d7 r() {
        return (d7) DEFAULT_INSTANCE.createBuilder();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002?\u0000", new Object[]{"type_", "typeCase_", "bitField0_", "settings_"});
            case 3:
                return new g7();
            case 4:
                return new d7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (g7.class) {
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

    public final u6 n() {
        if (this.typeCase_ != 2) {
            return u6.CREATIVE_BRUSH_TYPE_UNKNOWN;
        }
        u6 u6VarA = u6.a(((Integer) this.type_).intValue());
        if (u6VarA == null) {
            u6VarA = u6.UNRECOGNIZED;
        }
        return u6VarA;
    }

    public final f7 p() {
        f7 f7VarS = this.settings_;
        if (f7VarS == null) {
            f7VarS = f7.s();
        }
        return f7VarS;
    }

    public final boolean q() {
        return this.typeCase_ == 2;
    }
}
