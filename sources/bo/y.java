package bo;

import com.google.protobuf.e2;
import com.google.protobuf.x1;
import cy.l3;
import xy.c2;
import xy.i2;
import xy.i3;
import xy.k2;
import xy.k3;
import xy.m2;
import xy.m3;
import xy.q3;
import xy.w2;
import xy.y2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends com.google.protobuf.l0 implements x1 {
    public static final int CREATIVE_BRUSH_BLOCK_INFO_FIELD_NUMBER = 12;
    private static final y DEFAULT_INSTANCE;
    public static final int DISPLAY_MATRIX_FIELD_NUMBER = 1;
    public static final int HIGHLIGHTER_BLOCK_INFO_FIELD_NUMBER = 3;
    public static final int IMAGE_BLOCK_INFO_FIELD_NUMBER = 5;
    public static final int IS_LOCKED_FIELD_NUMBER = 7;
    public static final int LINK_FIELD_NUMBER = 9;
    private static volatile e2 PARSER = null;
    public static final int PEN_BLOCK_INFO_FIELD_NUMBER = 2;
    public static final int SHAPE_BLOCK_INFO_FIELD_NUMBER = 4;
    public static final int STICKY_NOTE_BLOCK_INFO_FIELD_NUMBER = 11;
    public static final int TABLE_BLOCK_INFO_FIELD_NUMBER = 8;
    public static final int TAPE_BLOCK_INFO_FIELD_NUMBER = 10;
    public static final int TEXT_BLOCK_INFO_FIELD_NUMBER = 6;
    public static final int WIDGET_BLOCK_INFO_FIELD_NUMBER = 13;
    private int bitField0_;
    private int blockInfoCase_ = 0;
    private Object blockInfo_;
    private l3 displayMatrix_;
    private boolean isLocked_;
    private w2 link_;

    static {
        y yVar = new y();
        DEFAULT_INSTANCE = yVar;
        com.google.protobuf.l0.registerDefaultInstance(y.class, yVar);
    }

    public static y A() {
        return DEFAULT_INSTANCE;
    }

    public static x Y() {
        return (x) DEFAULT_INSTANCE.createBuilder();
    }

    public static y Z(byte[] bArr) {
        return (y) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static void l(y yVar, c2 c2Var) {
        yVar.getClass();
        c2Var.getClass();
        yVar.blockInfo_ = c2Var;
        yVar.blockInfoCase_ = 12;
    }

    public static void m(y yVar, l3 l3Var) {
        yVar.getClass();
        l3Var.getClass();
        yVar.displayMatrix_ = l3Var;
        yVar.bitField0_ |= 1;
    }

    public static void n(y yVar, xy.e2 e2Var) {
        yVar.getClass();
        e2Var.getClass();
        yVar.blockInfo_ = e2Var;
        yVar.blockInfoCase_ = 3;
    }

    public static void o(y yVar, i2 i2Var) {
        yVar.getClass();
        i2Var.getClass();
        yVar.blockInfo_ = i2Var;
        yVar.blockInfoCase_ = 5;
    }

    public static void p(y yVar, boolean z5) {
        yVar.isLocked_ = z5;
    }

    public static void q(y yVar, w2 w2Var) {
        yVar.getClass();
        w2Var.getClass();
        yVar.link_ = w2Var;
        yVar.bitField0_ |= 2;
    }

    public static void r(y yVar, k2 k2Var) {
        yVar.getClass();
        k2Var.getClass();
        yVar.blockInfo_ = k2Var;
        yVar.blockInfoCase_ = 2;
    }

    public static void s(y yVar, m2 m2Var) {
        yVar.getClass();
        m2Var.getClass();
        yVar.blockInfo_ = m2Var;
        yVar.blockInfoCase_ = 4;
    }

    public static void t(y yVar, y2 y2Var) {
        yVar.getClass();
        y2Var.getClass();
        yVar.blockInfo_ = y2Var;
        yVar.blockInfoCase_ = 11;
    }

    public static void u(y yVar, i3 i3Var) {
        yVar.getClass();
        i3Var.getClass();
        yVar.blockInfo_ = i3Var;
        yVar.blockInfoCase_ = 8;
    }

    public static void v(y yVar, k3 k3Var) {
        yVar.getClass();
        k3Var.getClass();
        yVar.blockInfo_ = k3Var;
        yVar.blockInfoCase_ = 10;
    }

    public static void w(y yVar, m3 m3Var) {
        yVar.getClass();
        m3Var.getClass();
        yVar.blockInfo_ = m3Var;
        yVar.blockInfoCase_ = 6;
    }

    public static void x(y yVar, q3 q3Var) {
        yVar.getClass();
        q3Var.getClass();
        yVar.blockInfo_ = q3Var;
        yVar.blockInfoCase_ = 13;
    }

    public final l3 B() {
        l3 l3VarU = this.displayMatrix_;
        if (l3VarU == null) {
            l3VarU = l3.u();
        }
        return l3VarU;
    }

    public final xy.e2 C() {
        return this.blockInfoCase_ == 3 ? (xy.e2) this.blockInfo_ : xy.e2.s();
    }

    public final i2 D() {
        return this.blockInfoCase_ == 5 ? (i2) this.blockInfo_ : i2.D();
    }

    public final boolean E() {
        return this.isLocked_;
    }

    public final w2 F() {
        w2 w2VarO = this.link_;
        if (w2VarO == null) {
            w2VarO = w2.o();
        }
        return w2VarO;
    }

    public final k2 G() {
        return this.blockInfoCase_ == 2 ? (k2) this.blockInfo_ : k2.w();
    }

    public final m2 H() {
        return this.blockInfoCase_ == 4 ? (m2) this.blockInfo_ : m2.u();
    }

    public final y2 I() {
        return this.blockInfoCase_ == 11 ? (y2) this.blockInfo_ : y2.s();
    }

    public final i3 J() {
        return this.blockInfoCase_ == 8 ? (i3) this.blockInfo_ : i3.J();
    }

    public final k3 K() {
        return this.blockInfoCase_ == 10 ? (k3) this.blockInfo_ : k3.t();
    }

    public final m3 L() {
        return this.blockInfoCase_ == 6 ? (m3) this.blockInfo_ : m3.B();
    }

    public final q3 M() {
        return this.blockInfoCase_ == 13 ? (q3) this.blockInfo_ : q3.p();
    }

    public final boolean N() {
        return this.blockInfoCase_ == 12;
    }

    public final boolean O() {
        return this.blockInfoCase_ == 3;
    }

    public final boolean P() {
        return this.blockInfoCase_ == 5;
    }

    public final boolean Q() {
        return (this.bitField0_ & 2) != 0;
    }

    public final boolean R() {
        return this.blockInfoCase_ == 2;
    }

    public final boolean S() {
        return this.blockInfoCase_ == 4;
    }

    public final boolean T() {
        return this.blockInfoCase_ == 11;
    }

    public final boolean U() {
        return this.blockInfoCase_ == 8;
    }

    public final boolean V() {
        return this.blockInfoCase_ == 10;
    }

    public final boolean W() {
        return this.blockInfoCase_ == 6;
    }

    public final boolean X() {
        return this.blockInfoCase_ == 13;
    }

    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(com.google.protobuf.k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\r\u0001\u0001\u0001\r\r\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007\u0007\b<\u0000\tဉ\u0001\n<\u0000\u000b<\u0000\f<\u0000\r<\u0000", new Object[]{"blockInfo_", "blockInfoCase_", "bitField0_", "displayMatrix_", k2.class, xy.e2.class, m2.class, i2.class, m3.class, "isLocked_", i3.class, "link_", k3.class, y2.class, c2.class, q3.class});
            case 3:
                return new y();
            case 4:
                return new x(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (y.class) {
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

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int y() {
        switch (this.blockInfoCase_) {
            case 0:
                return 11;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 8:
                return 6;
            case 10:
                return 7;
            case 11:
                return 8;
            case 12:
                return 9;
            case 13:
                return 10;
        }
        return 0;
    }

    public final c2 z() {
        return this.blockInfoCase_ == 12 ? (c2) this.blockInfo_ : c2.y();
    }
}
