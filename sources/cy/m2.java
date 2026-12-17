package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class m2 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    private static final m2 DEFAULT_INSTANCE;
    public static final int LARGE_URL_FIELD_NUMBER = 3;
    public static final int MEDIUM_URL_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int SMALL_URL_FIELD_NUMBER = 1;
    private String smallUrl_ = "";
    private String mediumUrl_ = "";
    private String largeUrl_ = "";

    static {
        m2 m2Var = new m2();
        DEFAULT_INSTANCE = m2Var;
        com.google.protobuf.l0.registerDefaultInstance(m2.class, m2Var);
    }

    public static void l(m2 m2Var, String str) {
        m2Var.getClass();
        str.getClass();
        m2Var.largeUrl_ = str;
    }

    public static void m(m2 m2Var, String str) {
        m2Var.getClass();
        str.getClass();
        m2Var.mediumUrl_ = str;
    }

    public static void n(m2 m2Var, String str) {
        m2Var.getClass();
        str.getClass();
        m2Var.smallUrl_ = str;
    }

    public static l2 q() {
        return (l2) DEFAULT_INSTANCE.createBuilder();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"smallUrl_", "mediumUrl_", "largeUrl_"});
            case 3:
                return new m2();
            case 4:
                return new l2(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (m2.class) {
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

    public final String o() {
        return this.largeUrl_;
    }

    public final String p() {
        return this.mediumUrl_;
    }
}
