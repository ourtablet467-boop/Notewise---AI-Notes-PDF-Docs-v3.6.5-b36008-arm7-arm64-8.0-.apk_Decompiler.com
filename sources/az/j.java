package az;

import com.google.protobuf.e2;
import com.google.protobuf.h0;
import com.google.protobuf.k0;
import com.google.protobuf.l0;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends l0 implements x1 {
    private static final j DEFAULT_INSTANCE;
    private static volatile e2 PARSER = null;
    public static final int PERCENTAGE_FIELD_NUMBER = 2;
    public static final int STATE_FIELD_NUMBER = 1;
    private int bitField0_;
    private float percentage_;
    private int state_;

    static {
        j jVar = new j();
        DEFAULT_INSTANCE = jVar;
        l0.registerDefaultInstance(j.class, jVar);
    }

    public static void l(j jVar) {
        jVar.bitField0_ &= -2;
        jVar.percentage_ = 0.0f;
    }

    public static void m(j jVar, float f10) {
        jVar.bitField0_ |= 1;
        jVar.percentage_ = f10;
    }

    public static void n(j jVar, i iVar) {
        jVar.getClass();
        jVar.state_ = iVar.getNumber();
    }

    public static h q() {
        return (h) DEFAULT_INSTANCE.createBuilder();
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
                return l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002ခ\u0000", new Object[]{"bitField0_", "state_", "percentage_"});
            case 3:
                return new j();
            case 4:
                return new h(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (j.class) {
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

    public final float o() {
        return this.percentage_;
    }

    public final i p() {
        i iVar;
        int i11 = this.state_;
        if (i11 == 0) {
            iVar = i.STATE_UNKNOWN;
        } else if (i11 == 1) {
            iVar = i.STATE_NOT_STARTED;
        } else if (i11 == 2) {
            iVar = i.STATE_IN_PROGRESS;
        } else if (i11 != 3) {
            iVar = i11 != 4 ? null : i.STATE_FAILED;
        } else {
            iVar = i.STATE_COMPLETED;
        }
        if (iVar == null) {
            iVar = i.UNRECOGNIZED;
        }
        return iVar;
    }
}
