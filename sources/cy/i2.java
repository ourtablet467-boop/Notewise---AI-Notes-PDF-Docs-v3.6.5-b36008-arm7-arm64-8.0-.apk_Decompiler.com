package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i2 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    private static final i2 DEFAULT_INSTANCE;
    public static final int ENCODED_DATA_FIELD_NUMBER = 1;
    public static final int MIME_TYPE_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.e2 PARSER;
    private String encodedData_ = "";
    private String mimeType_ = "";

    static {
        i2 i2Var = new i2();
        DEFAULT_INSTANCE = i2Var;
        com.google.protobuf.l0.registerDefaultInstance(i2.class, i2Var);
    }

    public static void l(i2 i2Var, String str) {
        i2Var.getClass();
        str.getClass();
        i2Var.encodedData_ = str;
    }

    public static void m(i2 i2Var, String str) {
        i2Var.getClass();
        str.getClass();
        i2Var.mimeType_ = str;
    }

    public static i2 n() {
        return DEFAULT_INSTANCE;
    }

    public static h2 p() {
        return (h2) DEFAULT_INSTANCE.createBuilder();
    }

    public static h2 q(i2 i2Var) {
        return (h2) DEFAULT_INSTANCE.createBuilder(i2Var);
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"encodedData_", "mimeType_"});
            case 3:
                return new i2();
            case 4:
                return new h2(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (i2.class) {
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

    public final String getMimeType() {
        return this.mimeType_;
    }

    public final String o() {
        return this.encodedData_;
    }
}
