package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class p5 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    public static final int BOTTOM_LEFT_FIELD_NUMBER = 4;
    public static final int BOTTOM_RIGHT_FIELD_NUMBER = 3;
    private static final p5 DEFAULT_INSTANCE;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int TOP_LEFT_FIELD_NUMBER = 1;
    public static final int TOP_RIGHT_FIELD_NUMBER = 2;
    private int bitField0_;
    private n5 bottomLeft_;
    private n5 bottomRight_;
    private n5 topLeft_;
    private n5 topRight_;

    static {
        p5 p5Var = new p5();
        DEFAULT_INSTANCE = p5Var;
        com.google.protobuf.l0.registerDefaultInstance(p5.class, p5Var);
    }

    public static void l(p5 p5Var, n5 n5Var) {
        p5Var.getClass();
        n5Var.getClass();
        p5Var.bottomLeft_ = n5Var;
        p5Var.bitField0_ |= 8;
    }

    public static void m(p5 p5Var, n5 n5Var) {
        p5Var.getClass();
        n5Var.getClass();
        p5Var.bottomRight_ = n5Var;
        p5Var.bitField0_ |= 4;
    }

    public static void n(p5 p5Var, n5 n5Var) {
        p5Var.getClass();
        n5Var.getClass();
        p5Var.topLeft_ = n5Var;
        p5Var.bitField0_ |= 1;
    }

    public static void o(p5 p5Var, n5 n5Var) {
        p5Var.getClass();
        n5Var.getClass();
        p5Var.topRight_ = n5Var;
        p5Var.bitField0_ |= 2;
    }

    public static p5 r() {
        return DEFAULT_INSTANCE;
    }

    public static o5 y() {
        return (o5) DEFAULT_INSTANCE.createBuilder();
    }

    public static o5 z(p5 p5Var) {
        return (o5) DEFAULT_INSTANCE.createBuilder(p5Var);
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"bitField0_", "topLeft_", "topRight_", "bottomRight_", "bottomLeft_"});
            case 3:
                return new p5();
            case 4:
                return new o5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (p5.class) {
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

    public final n5 p() {
        n5 n5VarN = this.bottomLeft_;
        if (n5VarN == null) {
            n5VarN = n5.n();
        }
        return n5VarN;
    }

    public final n5 q() {
        n5 n5VarN = this.bottomRight_;
        if (n5VarN == null) {
            n5VarN = n5.n();
        }
        return n5VarN;
    }

    public final n5 s() {
        n5 n5VarN = this.topLeft_;
        if (n5VarN == null) {
            n5VarN = n5.n();
        }
        return n5VarN;
    }

    public final n5 t() {
        n5 n5VarN = this.topRight_;
        if (n5VarN == null) {
            n5VarN = n5.n();
        }
        return n5VarN;
    }

    public final boolean u() {
        return (this.bitField0_ & 8) != 0;
    }

    public final boolean v() {
        return (this.bitField0_ & 4) != 0;
    }

    public final boolean w() {
        return (this.bitField0_ & 1) != 0;
    }

    public final boolean x() {
        return (this.bitField0_ & 2) != 0;
    }
}
