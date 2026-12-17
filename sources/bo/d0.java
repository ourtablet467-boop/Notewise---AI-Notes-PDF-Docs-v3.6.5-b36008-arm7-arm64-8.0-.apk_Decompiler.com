package bo;

import com.google.protobuf.e1;
import com.google.protobuf.e2;
import com.google.protobuf.x1;
import cy.k6;
import xy.w2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends com.google.protobuf.l0 implements x1 {
    public static final int CHILD_BLOCK_IDS_FIELD_NUMBER = 1;
    public static final int CHILD_GROUP_IDS_FIELD_NUMBER = 2;
    public static final int CREATION_REASON_FIELD_NUMBER = 4;
    private static final d0 DEFAULT_INSTANCE;
    public static final int LINK_FIELD_NUMBER = 3;
    private static volatile e2 PARSER;
    private int bitField0_;
    private e1 childBlockIds_ = com.google.protobuf.l0.emptyProtobufList();
    private e1 childGroupIds_ = com.google.protobuf.l0.emptyProtobufList();
    private int creationReason_;
    private w2 link_;

    static {
        d0 d0Var = new d0();
        DEFAULT_INSTANCE = d0Var;
        com.google.protobuf.l0.registerDefaultInstance(d0.class, d0Var);
    }

    public static void l(d0 d0Var, Iterable iterable) {
        e1 e1Var = d0Var.childBlockIds_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            d0Var.childBlockIds_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(iterable, d0Var.childBlockIds_);
    }

    public static void m(d0 d0Var, Iterable iterable) {
        e1 e1Var = d0Var.childGroupIds_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            d0Var.childGroupIds_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(iterable, d0Var.childGroupIds_);
    }

    public static void n(d0 d0Var, String str) {
        d0Var.getClass();
        str.getClass();
        e1 e1Var = d0Var.childBlockIds_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            d0Var.childBlockIds_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
        d0Var.childBlockIds_.add(str);
    }

    public static void o(d0 d0Var, String str) {
        d0Var.getClass();
        str.getClass();
        e1 e1Var = d0Var.childGroupIds_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            d0Var.childGroupIds_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
        d0Var.childGroupIds_.add(str);
    }

    public static void p(d0 d0Var, k6 k6Var) {
        d0Var.getClass();
        d0Var.creationReason_ = k6Var.getNumber();
    }

    public static void q(d0 d0Var, w2 w2Var) {
        d0Var.getClass();
        w2Var.getClass();
        d0Var.link_ = w2Var;
        d0Var.bitField0_ |= 1;
    }

    public static d0 u() {
        return DEFAULT_INSTANCE;
    }

    public static c0 x() {
        return (c0) DEFAULT_INSTANCE.createBuilder();
    }

    public static c0 y(d0 d0Var) {
        return (c0) DEFAULT_INSTANCE.createBuilder(d0Var);
    }

    public static d0 z(byte[] bArr) {
        return (d0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001Ț\u0002Ț\u0003ဉ\u0000\u0004\f", new Object[]{"bitField0_", "childBlockIds_", "childGroupIds_", "link_", "creationReason_"});
            case 3:
                return new d0();
            case 4:
                return new c0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (d0.class) {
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

    public final e1 r() {
        return this.childBlockIds_;
    }

    public final e1 s() {
        return this.childGroupIds_;
    }

    public final k6 t() {
        k6 k6VarA = k6.a(this.creationReason_);
        if (k6VarA == null) {
            k6VarA = k6.UNRECOGNIZED;
        }
        return k6VarA;
    }

    public final w2 v() {
        w2 w2VarO = this.link_;
        if (w2VarO == null) {
            w2VarO = w2.o();
        }
        return w2VarO;
    }

    public final boolean w() {
        return (this.bitField0_ & 1) != 0;
    }
}
