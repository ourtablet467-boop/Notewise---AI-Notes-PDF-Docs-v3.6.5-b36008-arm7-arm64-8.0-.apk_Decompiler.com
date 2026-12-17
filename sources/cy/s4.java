package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class s4 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    private static final s4 DEFAULT_INSTANCE;
    public static final int HEIGHT_FIELD_NUMBER = 4;
    public static final int IS_ASPECT_RATIO_LOCKED_FIELD_NUMBER = 5;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int PRESET_FIELD_NUMBER = 1;
    public static final int WIDTH_FIELD_NUMBER = 3;
    private int bitField0_;
    private int height_;
    private boolean isAspectRatioLocked_;
    private int preset_;
    private int width_;

    static {
        s4 s4Var = new s4();
        DEFAULT_INSTANCE = s4Var;
        com.google.protobuf.l0.registerDefaultInstance(s4.class, s4Var);
    }

    public static void l(s4 s4Var) {
        s4Var.bitField0_ &= -2;
        s4Var.preset_ = 0;
    }

    public static void m(s4 s4Var, int i11) {
        s4Var.height_ = i11;
    }

    public static void n(s4 s4Var, boolean z5) {
        s4Var.isAspectRatioLocked_ = z5;
    }

    public static void o(s4 s4Var, t4 t4Var) {
        s4Var.getClass();
        s4Var.preset_ = t4Var.getNumber();
        s4Var.bitField0_ |= 1;
    }

    public static void p(s4 s4Var, int i11) {
        s4Var.width_ = i11;
    }

    public static s4 q() {
        return DEFAULT_INSTANCE;
    }

    public static r4 t() {
        return (r4) DEFAULT_INSTANCE.createBuilder();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001ဌ\u0000\u0003\u0004\u0004\u0004\u0005\u0007", new Object[]{"bitField0_", "preset_", "width_", "height_", "isAspectRatioLocked_"});
            case 3:
                return new s4();
            case 4:
                return new r4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (s4.class) {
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

    public final int getHeight() {
        return this.height_;
    }

    public final int getWidth() {
        return this.width_;
    }

    public final boolean r() {
        return this.isAspectRatioLocked_;
    }

    public final t4 s() {
        t4 t4Var;
        int i11 = this.preset_;
        if (i11 == 0) {
            t4Var = t4.PAGE_SIZE_TYPE_UNKNOWN;
        } else if (i11 == 1) {
            t4Var = t4.PAGE_SIZE_TYPE_A4;
        } else if (i11 == 2) {
            t4Var = t4.PAGE_SIZE_TYPE_A5;
        } else if (i11 == 3) {
            t4Var = t4.PAGE_SIZE_TYPE_A6;
        } else if (i11 != 4) {
            t4Var = i11 != 7 ? null : t4.PAGE_SIZE_TYPE_A3;
        } else {
            t4Var = t4.PAGE_SIZE_TYPE_A7;
        }
        if (t4Var == null) {
            t4Var = t4.UNRECOGNIZED;
        }
        return t4Var;
    }
}
