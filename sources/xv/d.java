package xv;

import com.google.protobuf.e2;
import com.google.protobuf.h0;
import com.google.protobuf.k0;
import com.google.protobuf.l0;
import com.google.protobuf.x1;
import cy.j9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends l0 implements x1 {
    public static final int AUDIO_RECORDING_STATUS_FIELD_NUMBER = 3;
    private static final d DEFAULT_INSTANCE;
    public static final int IS_SELECTED_FIELD_NUMBER = 2;
    private static volatile e2 PARSER = null;
    public static final int TOOL_TYPE_FIELD_NUMBER = 1;
    private b audioRecordingStatus_;
    private int bitField0_;
    private boolean isSelected_;
    private int toolType_;

    static {
        d dVar = new d();
        DEFAULT_INSTANCE = dVar;
        l0.registerDefaultInstance(d.class, dVar);
    }

    public static void l(d dVar, b bVar) {
        dVar.getClass();
        bVar.getClass();
        dVar.audioRecordingStatus_ = bVar;
        dVar.bitField0_ |= 1;
    }

    public static void m(d dVar, boolean z5) {
        dVar.isSelected_ = z5;
    }

    public static void n(d dVar, j9 j9Var) {
        dVar.getClass();
        dVar.toolType_ = j9Var.getNumber();
    }

    public static c r() {
        return (c) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\u0007\u0003ဉ\u0000", new Object[]{"bitField0_", "toolType_", "isSelected_", "audioRecordingStatus_"});
            case 3:
                return new d();
            case 4:
                return new c(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (d.class) {
                    try {
                        h0Var = PARSER;
                        if (h0Var == null) {
                            h0Var = new h0(DEFAULT_INSTANCE);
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

    public final b o() {
        b bVarO = this.audioRecordingStatus_;
        if (bVarO == null) {
            bVarO = b.o();
        }
        return bVarO;
    }

    public final boolean p() {
        return this.isSelected_;
    }

    public final j9 q() {
        j9 j9VarA = j9.a(this.toolType_);
        if (j9VarA == null) {
            j9VarA = j9.UNRECOGNIZED;
        }
        return j9VarA;
    }
}
