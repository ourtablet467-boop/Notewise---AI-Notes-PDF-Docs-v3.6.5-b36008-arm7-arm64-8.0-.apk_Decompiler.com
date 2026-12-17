package dg;

import com.google.protobuf.e1;
import com.google.protobuf.e2;
import com.google.protobuf.h0;
import com.google.protobuf.k0;
import com.google.protobuf.l0;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o extends l0 implements x1 {
    public static final int ANDROID_MEMORY_READINGS_FIELD_NUMBER = 4;
    public static final int CPU_METRIC_READINGS_FIELD_NUMBER = 2;
    private static final o DEFAULT_INSTANCE;
    public static final int GAUGE_METADATA_FIELD_NUMBER = 3;
    private static volatile e2 PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    private int bitField0_;
    private m gaugeMetadata_;
    private String sessionId_ = "";
    private e1 cpuMetricReadings_ = l0.emptyProtobufList();
    private e1 androidMemoryReadings_ = l0.emptyProtobufList();

    static {
        o oVar = new o();
        DEFAULT_INSTANCE = oVar;
        l0.registerDefaultInstance(o.class, oVar);
    }

    public static void l(o oVar, String str) {
        oVar.getClass();
        str.getClass();
        oVar.bitField0_ |= 1;
        oVar.sessionId_ = str;
    }

    public static void m(o oVar, d dVar) {
        oVar.getClass();
        dVar.getClass();
        e1 e1Var = oVar.androidMemoryReadings_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            oVar.androidMemoryReadings_ = l0.mutableCopy(e1Var);
        }
        oVar.androidMemoryReadings_.add(dVar);
    }

    public static void n(o oVar, m mVar) {
        oVar.getClass();
        mVar.getClass();
        oVar.gaugeMetadata_ = mVar;
        oVar.bitField0_ |= 2;
    }

    public static void o(o oVar, k kVar) {
        oVar.getClass();
        kVar.getClass();
        e1 e1Var = oVar.cpuMetricReadings_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            oVar.cpuMetricReadings_ = l0.mutableCopy(e1Var);
        }
        oVar.cpuMetricReadings_.add(kVar);
    }

    public static o r() {
        return DEFAULT_INSTANCE;
    }

    public static n v() {
        return (n) DEFAULT_INSTANCE.createBuilder();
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
                return l0.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဉ\u0001\u0004\u001b", new Object[]{"bitField0_", "sessionId_", "cpuMetricReadings_", k.class, "gaugeMetadata_", "androidMemoryReadings_", d.class});
            case 3:
                return new o();
            case 4:
                return new n(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (o.class) {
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

    public final int p() {
        return this.androidMemoryReadings_.size();
    }

    public final int q() {
        return this.cpuMetricReadings_.size();
    }

    public final m s() {
        m mVarO = this.gaugeMetadata_;
        if (mVarO == null) {
            mVarO = m.o();
        }
        return mVarO;
    }

    public final boolean t() {
        return (this.bitField0_ & 2) != 0;
    }

    public final boolean u() {
        return (this.bitField0_ & 1) != 0;
    }
}
