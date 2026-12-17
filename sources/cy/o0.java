package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    private static final o0 DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int NAME_FIELD_NUMBER = 2;
    public static final int ORDER_FIELD_NUMBER = 3;
    private static volatile com.google.protobuf.e2 PARSER;
    private String id_ = "";
    private String name_ = "";
    private double order_;

    static {
        o0 o0Var = new o0();
        DEFAULT_INSTANCE = o0Var;
        com.google.protobuf.l0.registerDefaultInstance(o0.class, o0Var);
    }

    public static void l(o0 o0Var, String str) {
        o0Var.getClass();
        str.getClass();
        o0Var.id_ = str;
    }

    public static void m(o0 o0Var, String str) {
        o0Var.getClass();
        str.getClass();
        o0Var.name_ = str;
    }

    public static void n(o0 o0Var, double d11) {
        o0Var.order_ = d11;
    }

    public static o0 o() {
        return DEFAULT_INSTANCE;
    }

    public static n0 q() {
        return (n0) DEFAULT_INSTANCE.createBuilder();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0000", new Object[]{"id_", "name_", "order_"});
            case 3:
                return new o0();
            case 4:
                return new n0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (o0.class) {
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

    public final String getId() {
        return this.id_;
    }

    public final String getName() {
        return this.name_;
    }

    public final double p() {
        return this.order_;
    }
}
