package dg;

import com.google.protobuf.e1;
import com.google.protobuf.e2;
import com.google.protobuf.h0;
import com.google.protobuf.k0;
import com.google.protobuf.l0;
import com.google.protobuf.r1;
import com.google.protobuf.x1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends l0 implements x1 {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 4;
    public static final int COUNTERS_FIELD_NUMBER = 6;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 8;
    private static final e0 DEFAULT_INSTANCE;
    public static final int DURATION_US_FIELD_NUMBER = 5;
    public static final int IS_AUTO_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile e2 PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 9;
    public static final int SUBTRACES_FIELD_NUMBER = 7;
    private int bitField0_;
    private long clientStartTimeUs_;
    private r1 counters_;
    private r1 customAttributes_;
    private long durationUs_;
    private boolean isAuto_;
    private String name_;
    private e1 perfSessions_;
    private e1 subtraces_;

    static {
        e0 e0Var = new e0();
        DEFAULT_INSTANCE = e0Var;
        l0.registerDefaultInstance(e0.class, e0Var);
    }

    public e0() {
        r1 r1Var = r1.f9995c;
        this.counters_ = r1Var;
        this.customAttributes_ = r1Var;
        this.name_ = "";
        this.subtraces_ = l0.emptyProtobufList();
        this.perfSessions_ = l0.emptyProtobufList();
    }

    public static b0 D() {
        return (b0) DEFAULT_INSTANCE.createBuilder();
    }

    public static void l(e0 e0Var, String str) {
        e0Var.getClass();
        str.getClass();
        e0Var.bitField0_ |= 1;
        e0Var.name_ = str;
    }

    public static r1 m(e0 e0Var) {
        r1 r1Var = e0Var.counters_;
        if (!r1Var.f9996b) {
            e0Var.counters_ = r1Var.e();
        }
        return e0Var.counters_;
    }

    public static void n(e0 e0Var, e0 e0Var2) {
        e0Var.getClass();
        e0Var2.getClass();
        e1 e1Var = e0Var.subtraces_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            e0Var.subtraces_ = l0.mutableCopy(e1Var);
        }
        e0Var.subtraces_.add(e0Var2);
    }

    public static void o(e0 e0Var, ArrayList arrayList) {
        e1 e1Var = e0Var.subtraces_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            e0Var.subtraces_ = l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(arrayList, e0Var.subtraces_);
    }

    public static r1 p(e0 e0Var) {
        r1 r1Var = e0Var.customAttributes_;
        if (!r1Var.f9996b) {
            e0Var.customAttributes_ = r1Var.e();
        }
        return e0Var.customAttributes_;
    }

    public static void q(e0 e0Var, z zVar) {
        e0Var.getClass();
        zVar.getClass();
        e1 e1Var = e0Var.perfSessions_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            e0Var.perfSessions_ = l0.mutableCopy(e1Var);
        }
        e0Var.perfSessions_.add(zVar);
    }

    public static void r(e0 e0Var, Iterable iterable) {
        e1 e1Var = e0Var.perfSessions_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            e0Var.perfSessions_ = l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(iterable, e0Var.perfSessions_);
    }

    public static void s(e0 e0Var, long j11) {
        e0Var.bitField0_ |= 4;
        e0Var.clientStartTimeUs_ = j11;
    }

    public static void t(e0 e0Var, long j11) {
        e0Var.bitField0_ |= 8;
        e0Var.durationUs_ = j11;
    }

    public static e0 y() {
        return DEFAULT_INSTANCE;
    }

    public final e1 A() {
        return this.perfSessions_;
    }

    public final e1 B() {
        return this.subtraces_;
    }

    public final boolean C() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return l0.newMessageInfo(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\t\b\u0002\u0002\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u00062\u0007\u001b\b2\t\u001b", new Object[]{"bitField0_", "name_", "isAuto_", "clientStartTimeUs_", "durationUs_", "counters_", c0.f16946a, "subtraces_", e0.class, "customAttributes_", d0.f16947a, "perfSessions_", z.class});
            case 3:
                return new e0();
            case 4:
                return new b0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (e0.class) {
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

    public final String getName() {
        return this.name_;
    }

    public final boolean u() {
        return this.customAttributes_.containsKey("Hosting_activity");
    }

    public final int v() {
        return this.counters_.size();
    }

    public final Map w() {
        return Collections.unmodifiableMap(this.counters_);
    }

    public final Map x() {
        return Collections.unmodifiableMap(this.customAttributes_);
    }

    public final long z() {
        return this.durationUs_;
    }
}
