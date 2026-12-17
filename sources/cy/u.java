package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    private static final u DEFAULT_INSTANCE;
    public static final int HEX_FIELD_NUMBER = 1;
    public static final int OPACITY_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.e2 PARSER;
    private String hex_ = "";
    private float opacity_;

    static {
        u uVar = new u();
        DEFAULT_INSTANCE = uVar;
        com.google.protobuf.l0.registerDefaultInstance(u.class, uVar);
    }

    public static void l(u uVar, String str) {
        uVar.getClass();
        str.getClass();
        uVar.hex_ = str;
    }

    public static void m(u uVar, float f10) {
        uVar.opacity_ = f10;
    }

    public static u n() {
        return DEFAULT_INSTANCE;
    }

    public static t q() {
        return (t) DEFAULT_INSTANCE.createBuilder();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0001", new Object[]{"hex_", "opacity_"});
            case 3:
                return new u();
            case 4:
                return new t(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (u.class) {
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
        return this.hex_;
    }

    public final float p() {
        return this.opacity_;
    }
}
