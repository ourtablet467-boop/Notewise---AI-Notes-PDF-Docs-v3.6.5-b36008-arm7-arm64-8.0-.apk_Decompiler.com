package az;

import com.google.protobuf.e2;
import com.google.protobuf.h0;
import com.google.protobuf.k0;
import com.google.protobuf.l0;
import com.google.protobuf.r1;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends l0 implements x1 {
    private static final u DEFAULT_INSTANCE;
    public static final int ERROR_FIELD_NUMBER = 3;
    public static final int IDLE_FIELD_NUMBER = 1;
    public static final int IN_PROGRESS_FIELD_NUMBER = 2;
    public static final int NOTE_DOWNLOAD_STATUS_FIELD_NUMBER = 4;
    public static final int OVERALL_PROGRESS_FIELD_NUMBER = 5;
    private static volatile e2 PARSER = null;
    public static final int STORAGE_USAGE_INFO_FIELD_NUMBER = 6;
    private int bitField0_;
    private Object currentState_;
    private float overallProgress_;
    private t storageUsageInfo_;
    private int currentStateCase_ = 0;
    private r1 noteDownloadStatus_ = r1.f9995c;

    static {
        u uVar = new u();
        DEFAULT_INSTANCE = uVar;
        l0.registerDefaultInstance(u.class, uVar);
    }

    public static k D() {
        return (k) DEFAULT_INSTANCE.createBuilder();
    }

    public static void l(u uVar) {
        uVar.storageUsageInfo_ = null;
        uVar.bitField0_ &= -3;
    }

    public static r1 m(u uVar) {
        r1 r1Var = uVar.noteDownloadStatus_;
        if (!r1Var.f9996b) {
            uVar.noteDownloadStatus_ = r1Var.e();
        }
        return uVar.noteDownloadStatus_;
    }

    public static void n(u uVar, n nVar) {
        uVar.getClass();
        nVar.getClass();
        uVar.currentState_ = nVar;
        uVar.currentStateCase_ = 3;
    }

    public static void o(u uVar, p pVar) {
        uVar.getClass();
        pVar.getClass();
        uVar.currentState_ = pVar;
        uVar.currentStateCase_ = 1;
    }

    public static void p(u uVar, q qVar) {
        uVar.getClass();
        qVar.getClass();
        uVar.currentState_ = qVar;
        uVar.currentStateCase_ = 2;
    }

    public static void q(u uVar, float f10) {
        uVar.bitField0_ |= 1;
        uVar.overallProgress_ = f10;
    }

    public static void r(u uVar, t tVar) {
        uVar.getClass();
        tVar.getClass();
        uVar.storageUsageInfo_ = tVar;
        uVar.bitField0_ |= 2;
    }

    public static u u() {
        return DEFAULT_INSTANCE;
    }

    public final boolean A() {
        return this.currentStateCase_ == 1;
    }

    public final boolean B() {
        return this.currentStateCase_ == 2;
    }

    public final boolean C() {
        return (this.bitField0_ & 2) != 0;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0001\u0001\u0006\u0006\u0001\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u00042\u0005ခ\u0000\u0006ဉ\u0001", new Object[]{"currentState_", "currentStateCase_", "bitField0_", p.class, q.class, n.class, "noteDownloadStatus_", r.f1934a, "overallProgress_", "storageUsageInfo_"});
            case 3:
                return new u();
            case 4:
                return new k(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (u.class) {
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

    public final boolean s(String str) {
        str.getClass();
        return this.noteDownloadStatus_.containsKey(str);
    }

    public final int t() {
        int i11 = this.currentStateCase_;
        if (i11 == 0) {
            return 4;
        }
        int i12 = 1;
        if (i11 != 1) {
            i12 = 2;
            if (i11 != 2) {
                i12 = 3;
                if (i11 != 3) {
                    return 0;
                }
            }
        }
        return i12;
    }

    public final n v() {
        return this.currentStateCase_ == 3 ? (n) this.currentState_ : n.m();
    }

    public final p w() {
        return this.currentStateCase_ == 1 ? (p) this.currentState_ : p.m();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final px.f x(String str) {
        str.getClass();
        r1 r1Var = this.noteDownloadStatus_;
        if (r1Var.containsKey(str)) {
            return (px.f) r1Var.get(str);
        }
        throw new IllegalArgumentException();
    }

    public final float y() {
        return this.overallProgress_;
    }

    public final t z() {
        t tVarR = this.storageUsageInfo_;
        if (tVarR == null) {
            tVarR = t.r();
        }
        return tVarR;
    }
}
