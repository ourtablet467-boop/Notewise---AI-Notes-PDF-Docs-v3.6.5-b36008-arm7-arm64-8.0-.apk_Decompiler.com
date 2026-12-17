package bo;

import com.google.protobuf.e2;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h0 extends com.google.protobuf.l0 implements x1 {
    public static final int COLOR_FIELD_NUMBER = 1;
    private static final h0 DEFAULT_INSTANCE;
    private static volatile e2 PARSER;
    private int bitField0_;
    private cy.u color_;

    static {
        h0 h0Var = new h0();
        DEFAULT_INSTANCE = h0Var;
        com.google.protobuf.l0.registerDefaultInstance(h0.class, h0Var);
    }

    public static void l(h0 h0Var, cy.u uVar) {
        h0Var.getClass();
        uVar.getClass();
        h0Var.color_ = uVar;
        h0Var.bitField0_ |= 1;
    }

    public static g0 n() {
        return (g0) DEFAULT_INSTANCE.createBuilder();
    }

    public static h0 o(byte[] bArr) {
        return (h0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(com.google.protobuf.k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "color_"});
            case 3:
                return new h0();
            case 4:
                return new g0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (h0.class) {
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

    public final cy.u m() {
        cy.u uVarN = this.color_;
        if (uVarN == null) {
            uVarN = cy.u.n();
        }
        return uVarN;
    }
}
