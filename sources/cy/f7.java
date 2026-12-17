package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f7 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    public static final int COLOR_FIELD_NUMBER = 2;
    private static final f7 DEFAULT_INSTANCE;
    public static final int IS_HOLD_TO_DRAW_ENABLED_FIELD_NUMBER = 3;
    public static final int IS_SCRIBBLE_TO_ERASE_ENABLED_FIELD_NUMBER = 4;
    public static final int LINE_TYPE_FIELD_NUMBER = 5;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int STABILIZATION_FIELD_NUMBER = 6;
    public static final int STROKE_WIDTH_FIELD_NUMBER = 1;
    private int bitField0_;
    private u color_;
    private boolean isHoldToDrawEnabled_;
    private boolean isScribbleToEraseEnabled_;
    private int lineType_;
    private int stabilization_;
    private int strokeWidth_;

    static {
        f7 f7Var = new f7();
        DEFAULT_INSTANCE = f7Var;
        com.google.protobuf.l0.registerDefaultInstance(f7.class, f7Var);
    }

    public static void l(f7 f7Var, u uVar) {
        f7Var.getClass();
        uVar.getClass();
        f7Var.color_ = uVar;
        f7Var.bitField0_ |= 1;
    }

    public static void m(f7 f7Var, boolean z5) {
        f7Var.isHoldToDrawEnabled_ = z5;
    }

    public static void n(f7 f7Var, boolean z5) {
        f7Var.isScribbleToEraseEnabled_ = z5;
    }

    public static void o(f7 f7Var, y6 y6Var) {
        f7Var.getClass();
        f7Var.lineType_ = y6Var.getNumber();
    }

    public static void p(int i11, f7 f7Var) {
        f7Var.stabilization_ = i11;
    }

    public static void q(int i11, f7 f7Var) {
        f7Var.strokeWidth_ = i11;
    }

    public static f7 s() {
        return DEFAULT_INSTANCE;
    }

    public static e7 y() {
        return (e7) DEFAULT_INSTANCE.createBuilder();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0004\u0002ဉ\u0000\u0003\u0007\u0004\u0007\u0005\f\u0006\u0004", new Object[]{"bitField0_", "strokeWidth_", "color_", "isHoldToDrawEnabled_", "isScribbleToEraseEnabled_", "lineType_", "stabilization_"});
            case 3:
                return new f7();
            case 4:
                return new e7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (f7.class) {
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

    public final u r() {
        u uVarN = this.color_;
        if (uVarN == null) {
            uVarN = u.n();
        }
        return uVarN;
    }

    public final boolean t() {
        return this.isHoldToDrawEnabled_;
    }

    public final boolean u() {
        return this.isScribbleToEraseEnabled_;
    }

    public final y6 v() {
        y6 y6VarA = y6.a(this.lineType_);
        if (y6VarA == null) {
            y6VarA = y6.UNRECOGNIZED;
        }
        return y6VarA;
    }

    public final int w() {
        return this.stabilization_;
    }

    public final int x() {
        return this.strokeWidth_;
    }
}
