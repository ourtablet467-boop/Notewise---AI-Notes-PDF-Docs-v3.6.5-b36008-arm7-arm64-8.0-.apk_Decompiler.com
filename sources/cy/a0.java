package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    public static final int APP_VERSION_FIELD_NUMBER = 5;
    private static final a0 DEFAULT_INSTANCE;
    public static final int DEVICE_ID_FIELD_NUMBER = 2;
    public static final int DEVICE_NAME_FIELD_NUMBER = 1;
    public static final int OS_VERSION_FIELD_NUMBER = 4;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int PLATFORM_FIELD_NUMBER = 3;
    private String deviceName_ = "";
    private String deviceId_ = "";
    private String platform_ = "";
    private String osVersion_ = "";
    private String appVersion_ = "";

    static {
        a0 a0Var = new a0();
        DEFAULT_INSTANCE = a0Var;
        com.google.protobuf.l0.registerDefaultInstance(a0.class, a0Var);
    }

    public static void l(a0 a0Var, String str) {
        a0Var.getClass();
        str.getClass();
        a0Var.appVersion_ = str;
    }

    public static void m(a0 a0Var, String str) {
        a0Var.getClass();
        str.getClass();
        a0Var.deviceId_ = str;
    }

    public static void n(a0 a0Var, String str) {
        a0Var.getClass();
        str.getClass();
        a0Var.deviceName_ = str;
    }

    public static void o(a0 a0Var, String str) {
        a0Var.getClass();
        str.getClass();
        a0Var.osVersion_ = str;
    }

    public static void p(a0 a0Var, String str) {
        a0Var.getClass();
        str.getClass();
        a0Var.platform_ = str;
    }

    public static a0 r() {
        return DEFAULT_INSTANCE;
    }

    public static z w() {
        return (z) DEFAULT_INSTANCE.createBuilder();
    }

    public static z x(a0 a0Var) {
        return (z) DEFAULT_INSTANCE.createBuilder(a0Var);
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ", new Object[]{"deviceName_", "deviceId_", "platform_", "osVersion_", "appVersion_"});
            case 3:
                return new a0();
            case 4:
                return new z(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (a0.class) {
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

    public final String q() {
        return this.appVersion_;
    }

    public final String s() {
        return this.deviceId_;
    }

    public final String t() {
        return this.deviceName_;
    }

    public final String u() {
        return this.osVersion_;
    }

    public final String v() {
        return this.platform_;
    }
}
