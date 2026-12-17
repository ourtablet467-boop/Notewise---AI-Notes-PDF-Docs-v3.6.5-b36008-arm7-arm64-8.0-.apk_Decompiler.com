package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class w5 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    private static final w5 DEFAULT_INSTANCE;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int PROTRACTOR_TYPE_FIELD_NUMBER = 1;
    private int protractorType_;

    static {
        w5 w5Var = new w5();
        DEFAULT_INSTANCE = w5Var;
        com.google.protobuf.l0.registerDefaultInstance(w5.class, w5Var);
    }

    public static void l(w5 w5Var, x7 x7Var) {
        w5Var.getClass();
        w5Var.protractorType_ = x7Var.getNumber();
    }

    public static w5 m() {
        return DEFAULT_INSTANCE;
    }

    public static v5 o() {
        return (v5) DEFAULT_INSTANCE.createBuilder();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"protractorType_"});
            case 3:
                return new w5();
            case 4:
                return new v5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (w5.class) {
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

    public final x7 n() {
        x7 x7VarA = x7.a(this.protractorType_);
        if (x7VarA == null) {
            x7VarA = x7.UNRECOGNIZED;
        }
        return x7VarA;
    }
}
