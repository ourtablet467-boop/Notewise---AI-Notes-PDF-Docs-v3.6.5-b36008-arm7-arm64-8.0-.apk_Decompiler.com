package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class u7 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    public static final int COLOR_FIELD_NUMBER = 2;
    private static final u7 DEFAULT_INSTANCE;
    public static final int DELAY_POINTER_FADE_OUT_DELAY_MS_FIELD_NUMBER = 4;
    public static final int DOT_POINTER_SIZE_FIELD_NUMBER = 5;
    public static final int LINE_POINTER_FADE_OUT_DELAY_MS_FIELD_NUMBER = 3;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int POINTER_MODE_FIELD_NUMBER = 1;
    private int bitField0_;
    private u color_;
    private int delayPointerFadeOutDelayMs_;
    private int dotPointerSize_;
    private int linePointerFadeOutDelayMs_;
    private int pointerMode_;

    static {
        u7 u7Var = new u7();
        DEFAULT_INSTANCE = u7Var;
        com.google.protobuf.l0.registerDefaultInstance(u7.class, u7Var);
    }

    public static void l(u7 u7Var, u uVar) {
        u7Var.getClass();
        uVar.getClass();
        u7Var.color_ = uVar;
        u7Var.bitField0_ |= 1;
    }

    public static void m(u7 u7Var, int i11) {
        u7Var.delayPointerFadeOutDelayMs_ = i11;
    }

    public static void n(u7 u7Var, int i11) {
        u7Var.dotPointerSize_ = i11;
    }

    public static void o(u7 u7Var, int i11) {
        u7Var.linePointerFadeOutDelayMs_ = i11;
    }

    public static void p(u7 u7Var, a7 a7Var) {
        u7Var.getClass();
        u7Var.pointerMode_ = a7Var.getNumber();
    }

    public static u7 r() {
        return DEFAULT_INSTANCE;
    }

    public static t7 x() {
        return (t7) DEFAULT_INSTANCE.createBuilder();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\f\u0002ဉ\u0000\u0003\u0004\u0004\u0004\u0005\u0004", new Object[]{"bitField0_", "pointerMode_", "color_", "linePointerFadeOutDelayMs_", "delayPointerFadeOutDelayMs_", "dotPointerSize_"});
            case 3:
                return new u7();
            case 4:
                return new t7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (u7.class) {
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

    public final u q() {
        u uVarN = this.color_;
        if (uVarN == null) {
            uVarN = u.n();
        }
        return uVarN;
    }

    public final int s() {
        return this.delayPointerFadeOutDelayMs_;
    }

    public final int t() {
        return this.dotPointerSize_;
    }

    public final int u() {
        return this.linePointerFadeOutDelayMs_;
    }

    public final a7 v() {
        a7 a7Var;
        int i11 = this.pointerMode_;
        if (i11 == 0) {
            a7Var = a7.POINTER_MODE_UNKNOWN;
        } else if (i11 == 1) {
            a7Var = a7.POINTER_MODE_LINE;
        } else if (i11 != 2) {
            a7Var = i11 != 3 ? null : a7.POINTER_MODE_DOT;
        } else {
            a7Var = a7.POINTER_MODE_DELAY;
        }
        if (a7Var == null) {
            a7Var = a7.UNRECOGNIZED;
        }
        return a7Var;
    }

    public final boolean w() {
        return (this.bitField0_ & 1) != 0;
    }
}
