package bo;

import com.google.protobuf.e2;
import com.google.protobuf.x1;
import cy.c4;
import cy.d4;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 extends com.google.protobuf.l0 implements x1 {
    private static final n0 DEFAULT_INSTANCE;
    public static final int LAST_OPEN_PAGE_NUMBER_FIELD_NUMBER = 1;
    public static final int LAST_VIEW_LOCATION_FIELD_NUMBER = 2;
    public static final int LAYOUT_MODE_FIELD_NUMBER = 4;
    public static final int PAGE_SCROLL_DIRECTION_FIELD_NUMBER = 3;
    private static volatile e2 PARSER;
    private int bitField0_;
    private int lastOpenPageNumber_;
    private m0 lastViewLocation_;
    private int layoutMode_;
    private int pageScrollDirection_;

    static {
        n0 n0Var = new n0();
        DEFAULT_INSTANCE = n0Var;
        com.google.protobuf.l0.registerDefaultInstance(n0.class, n0Var);
    }

    public static void l(n0 n0Var, int i11) {
        n0Var.bitField0_ |= 1;
        n0Var.lastOpenPageNumber_ = i11;
    }

    public static void m(n0 n0Var, m0 m0Var) {
        n0Var.getClass();
        m0Var.getClass();
        n0Var.lastViewLocation_ = m0Var;
        n0Var.bitField0_ |= 2;
    }

    public static void n(n0 n0Var, c4 c4Var) {
        n0Var.getClass();
        n0Var.layoutMode_ = c4Var.getNumber();
        n0Var.bitField0_ |= 8;
    }

    public static void o(n0 n0Var, d4 d4Var) {
        n0Var.getClass();
        n0Var.pageScrollDirection_ = d4Var.getNumber();
        n0Var.bitField0_ |= 4;
    }

    public static n0 p() {
        return DEFAULT_INSTANCE;
    }

    public static k0 v() {
        return (k0) DEFAULT_INSTANCE.createBuilder();
    }

    public static n0 w(byte[] bArr) {
        return (n0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဌ\u0002\u0004ဌ\u0003", new Object[]{"bitField0_", "lastOpenPageNumber_", "lastViewLocation_", "pageScrollDirection_", "layoutMode_"});
            case 3:
                return new n0();
            case 4:
                return new k0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (n0.class) {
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

    public final m0 q() {
        m0 m0VarP = this.lastViewLocation_;
        if (m0VarP == null) {
            m0VarP = m0.p();
        }
        return m0VarP;
    }

    public final c4 r() {
        c4 c4VarA = c4.a(this.layoutMode_);
        if (c4VarA == null) {
            c4VarA = c4.UNRECOGNIZED;
        }
        return c4VarA;
    }

    public final d4 s() {
        d4 d4VarA = d4.a(this.pageScrollDirection_);
        if (d4VarA == null) {
            d4VarA = d4.UNRECOGNIZED;
        }
        return d4VarA;
    }

    public final boolean t() {
        return (this.bitField0_ & 8) != 0;
    }

    public final boolean u() {
        return (this.bitField0_ & 4) != 0;
    }
}
