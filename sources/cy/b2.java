package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b2 extends com.google.protobuf.l0 implements c2 {
    public static final int CREATE_DOCUMENT_FIELD_NUMBER = 1;
    private static final b2 DEFAULT_INSTANCE;
    public static final int DELETE_DOCUMENT_FIELD_NUMBER = 3;
    public static final int DOCUMENT_PATH_FIELD_NUMBER = 4;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int UPDATE_DOCUMENT_FIELD_NUMBER = 2;
    private Object data_;
    private int dataCase_ = 0;
    private String documentPath_ = "";

    static {
        b2 b2Var = new b2();
        DEFAULT_INSTANCE = b2Var;
        com.google.protobuf.l0.registerDefaultInstance(b2.class, b2Var);
    }

    public static void l(b2 b2Var, String str) {
        b2Var.getClass();
        str.getClass();
        b2Var.documentPath_ = str;
    }

    public static void m(b2 b2Var, a2 a2Var) {
        b2Var.getClass();
        a2Var.getClass();
        b2Var.data_ = a2Var;
        b2Var.dataCase_ = 2;
    }

    public static v1 q() {
        return (v1) DEFAULT_INSTANCE.createBuilder();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004Ȉ", new Object[]{"data_", "dataCase_", w1.class, a2.class, x1.class, "documentPath_"});
            case 3:
                return new b2();
            case 4:
                return new v1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (b2.class) {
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

    public final boolean n() {
        return this.dataCase_ == 1;
    }

    public final boolean o() {
        return this.dataCase_ == 3;
    }

    public final boolean p() {
        return this.dataCase_ == 2;
    }
}
