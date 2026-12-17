package bo;

import com.google.protobuf.e2;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.protobuf.l0 implements x1 {
    private static final f DEFAULT_INSTANCE;
    public static final int DISPLAY_COLOR_FIELD_NUMBER = 1;
    private static volatile e2 PARSER;
    private int bitField0_;
    private cy.u displayColor_;

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        com.google.protobuf.l0.registerDefaultInstance(f.class, fVar);
    }

    public static void l(f fVar, cy.u uVar) {
        fVar.getClass();
        uVar.getClass();
        fVar.displayColor_ = uVar;
        fVar.bitField0_ |= 1;
    }

    public static f m() {
        return DEFAULT_INSTANCE;
    }

    public static e o() {
        return (e) DEFAULT_INSTANCE.createBuilder();
    }

    public static f p(byte[] bArr) {
        return (f) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "displayColor_"});
            case 3:
                return new f();
            case 4:
                return new e(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (f.class) {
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

    public final cy.u n() {
        cy.u uVarN = this.displayColor_;
        if (uVarN == null) {
            uVarN = cy.u.n();
        }
        return uVarN;
    }
}
