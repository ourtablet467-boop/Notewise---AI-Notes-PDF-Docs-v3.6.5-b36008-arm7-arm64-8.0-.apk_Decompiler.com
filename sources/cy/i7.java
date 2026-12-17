package cy;

import com.huawei.hms.support.sms.common.IRf.AWAT;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i7 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    private static final i7 DEFAULT_INSTANCE;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int SELECTED_BLOCK_TYPES_FIELD_NUMBER = 3;
    public static final int SHOULD_AUTO_DESELECT_FIELD_NUMBER = 5;
    public static final int SHOULD_ERASE_LOCKED_BLOCKS_FIELD_NUMBER = 4;
    public static final int SIZE_FIELD_NUMBER = 1;
    public static final int STROKEMODE_FIELD_NUMBER = 2;
    private static final com.google.protobuf.x0 selectedBlockTypes_converter_ = new ka.u(7, false);
    private int selectedBlockTypesMemoizedSerializedSize;
    private com.google.protobuf.w0 selectedBlockTypes_ = com.google.protobuf.l0.emptyIntList();
    private boolean shouldAutoDeselect_;
    private boolean shouldEraseLockedBlocks_;
    private int size_;
    private int strokeMode_;

    static {
        i7 i7Var = new i7();
        DEFAULT_INSTANCE = i7Var;
        com.google.protobuf.l0.registerDefaultInstance(i7.class, i7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void l(i7 i7Var, Iterable iterable) {
        com.google.protobuf.w0 w0Var = i7Var.selectedBlockTypes_;
        if (!((com.google.protobuf.d) w0Var).f9816b) {
            i7Var.selectedBlockTypes_ = com.google.protobuf.l0.mutableCopy(w0Var);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            s sVar = (s) it.next();
            ((com.google.protobuf.p0) i7Var.selectedBlockTypes_).b(sVar.getNumber());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(i7 i7Var, s sVar) {
        i7Var.getClass();
        com.google.protobuf.w0 w0Var = i7Var.selectedBlockTypes_;
        if (!((com.google.protobuf.d) w0Var).f9816b) {
            i7Var.selectedBlockTypes_ = com.google.protobuf.l0.mutableCopy(w0Var);
        }
        ((com.google.protobuf.p0) i7Var.selectedBlockTypes_).b(sVar.getNumber());
    }

    public static void n(i7 i7Var) {
        i7Var.getClass();
        i7Var.selectedBlockTypes_ = com.google.protobuf.l0.emptyIntList();
    }

    public static void o(i7 i7Var, boolean z5) {
        i7Var.shouldAutoDeselect_ = z5;
    }

    public static void p(i7 i7Var, boolean z5) {
        i7Var.shouldEraseLockedBlocks_ = z5;
    }

    public static void q(i7 i7Var, int i11) {
        i7Var.size_ = i11;
    }

    public static void r(i7 i7Var, v6 v6Var) {
        i7Var.getClass();
        i7Var.strokeMode_ = v6Var.getNumber();
    }

    public static i7 s() {
        return DEFAULT_INSTANCE;
    }

    public static h7 y() {
        return (h7) DEFAULT_INSTANCE.createBuilder();
    }

    public final com.google.android.gms.internal.measurement.r1 t() {
        return new com.google.android.gms.internal.measurement.r1(1, selectedBlockTypes_converter_, this.selectedBlockTypes_);
    }

    public final boolean u() {
        return this.shouldAutoDeselect_;
    }

    public final boolean v() {
        return this.shouldEraseLockedBlocks_;
    }

    public final int w() {
        return this.size_;
    }

    public final v6 x() {
        v6 v6Var;
        int i11 = this.strokeMode_;
        if (i11 == 0) {
            v6Var = v6.ERASER_MODE_UNKNOWN;
        } else if (i11 != 1) {
            v6Var = i11 != 2 ? null : v6.ERASER_MODE_OBJECT;
        } else {
            v6Var = v6.ERASER_MODE_PIXEL;
        }
        if (v6Var == null) {
            v6Var = v6.UNRECOGNIZED;
        }
        return v6Var;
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u0004\u0002\f\u0003,\u0004\u0007\u0005\u0007", new Object[]{"size_", "strokeMode_", AWAT.yUYsOhbKzdkEUU, "shouldEraseLockedBlocks_", "shouldAutoDeselect_"});
            case 3:
                return new i7();
            case 4:
                return new h7(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (i7.class) {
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
}
