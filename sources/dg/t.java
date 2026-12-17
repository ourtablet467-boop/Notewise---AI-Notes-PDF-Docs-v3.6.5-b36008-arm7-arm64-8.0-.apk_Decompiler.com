package dg;

import com.google.protobuf.e1;
import com.google.protobuf.e2;
import com.google.protobuf.h0;
import com.google.protobuf.k0;
import com.google.protobuf.l0;
import com.google.protobuf.r1;
import com.google.protobuf.x1;
import oq.TPLH.OKzW;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends l0 implements x1 {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 7;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 12;
    private static final t DEFAULT_INSTANCE;
    public static final int HTTP_METHOD_FIELD_NUMBER = 2;
    public static final int HTTP_RESPONSE_CODE_FIELD_NUMBER = 5;
    public static final int NETWORK_CLIENT_ERROR_REASON_FIELD_NUMBER = 11;
    private static volatile e2 PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 13;
    public static final int REQUEST_PAYLOAD_BYTES_FIELD_NUMBER = 3;
    public static final int RESPONSE_CONTENT_TYPE_FIELD_NUMBER = 6;
    public static final int RESPONSE_PAYLOAD_BYTES_FIELD_NUMBER = 4;
    public static final int TIME_TO_REQUEST_COMPLETED_US_FIELD_NUMBER = 8;
    public static final int TIME_TO_RESPONSE_COMPLETED_US_FIELD_NUMBER = 10;
    public static final int TIME_TO_RESPONSE_INITIATED_US_FIELD_NUMBER = 9;
    public static final int URL_FIELD_NUMBER = 1;
    private int bitField0_;
    private long clientStartTimeUs_;
    private int httpMethod_;
    private int httpResponseCode_;
    private int networkClientErrorReason_;
    private long requestPayloadBytes_;
    private long responsePayloadBytes_;
    private long timeToRequestCompletedUs_;
    private long timeToResponseCompletedUs_;
    private long timeToResponseInitiatedUs_;
    private r1 customAttributes_ = r1.f9995c;
    private String url_ = "";
    private String responseContentType_ = "";
    private e1 perfSessions_ = l0.emptyProtobufList();

    static {
        t tVar = new t();
        DEFAULT_INSTANCE = tVar;
        l0.registerDefaultInstance(t.class, tVar);
    }

    public static p R() {
        return (p) DEFAULT_INSTANCE.createBuilder();
    }

    public static void l(t tVar, String str) {
        tVar.getClass();
        str.getClass();
        tVar.bitField0_ |= 1;
        tVar.url_ = str;
    }

    public static void m(t tVar) {
        tVar.getClass();
        tVar.networkClientErrorReason_ = 1;
        tVar.bitField0_ |= 16;
    }

    public static void n(t tVar, int i11) {
        tVar.bitField0_ |= 32;
        tVar.httpResponseCode_ = i11;
    }

    public static void o(t tVar, String str) {
        tVar.getClass();
        str.getClass();
        tVar.bitField0_ |= 64;
        tVar.responseContentType_ = str;
    }

    public static void p(t tVar) {
        tVar.bitField0_ &= -65;
        tVar.responseContentType_ = DEFAULT_INSTANCE.responseContentType_;
    }

    public static void q(t tVar, long j11) {
        tVar.bitField0_ |= 128;
        tVar.clientStartTimeUs_ = j11;
    }

    public static void r(t tVar, long j11) {
        tVar.bitField0_ |= 256;
        tVar.timeToRequestCompletedUs_ = j11;
    }

    public static void s(t tVar, long j11) {
        tVar.bitField0_ |= 512;
        tVar.timeToResponseInitiatedUs_ = j11;
    }

    public static void t(t tVar, long j11) {
        tVar.bitField0_ |= 1024;
        tVar.timeToResponseCompletedUs_ = j11;
    }

    public static void u(t tVar, Iterable iterable) {
        e1 e1Var = tVar.perfSessions_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            tVar.perfSessions_ = l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(iterable, tVar.perfSessions_);
    }

    public static void v(t tVar, r rVar) {
        tVar.getClass();
        tVar.httpMethod_ = rVar.f16976b;
        tVar.bitField0_ |= 2;
    }

    public static void w(t tVar, long j11) {
        tVar.bitField0_ |= 4;
        tVar.requestPayloadBytes_ = j11;
    }

    public static void x(t tVar, long j11) {
        tVar.bitField0_ |= 8;
        tVar.responsePayloadBytes_ = j11;
    }

    public static t z() {
        return DEFAULT_INSTANCE;
    }

    public final r A() {
        r rVarA = r.a(this.httpMethod_);
        return rVarA == null ? r.HTTP_METHOD_UNKNOWN : rVarA;
    }

    public final int B() {
        return this.httpResponseCode_;
    }

    public final e1 C() {
        return this.perfSessions_;
    }

    public final long D() {
        return this.requestPayloadBytes_;
    }

    public final long E() {
        return this.responsePayloadBytes_;
    }

    public final long F() {
        return this.timeToRequestCompletedUs_;
    }

    public final long G() {
        return this.timeToResponseCompletedUs_;
    }

    public final long H() {
        return this.timeToResponseInitiatedUs_;
    }

    public final String I() {
        return this.url_;
    }

    public final boolean J() {
        return (this.bitField0_ & 128) != 0;
    }

    public final boolean K() {
        return (this.bitField0_ & 2) != 0;
    }

    public final boolean L() {
        return (this.bitField0_ & 32) != 0;
    }

    public final boolean M() {
        return (this.bitField0_ & 4) != 0;
    }

    public final boolean N() {
        return (this.bitField0_ & 8) != 0;
    }

    public final boolean O() {
        return (this.bitField0_ & 256) != 0;
    }

    public final boolean P() {
        return (this.bitField0_ & 1024) != 0;
    }

    public final boolean Q() {
        return (this.bitField0_ & 512) != 0;
    }

    public final long y() {
        return this.clientStartTimeUs_;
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
                return l0.newMessageInfo(DEFAULT_INSTANCE, "\u0001\r\u0000\u0001\u0001\r\r\u0001\u0001\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005င\u0005\u0006ဈ\u0006\u0007ဂ\u0007\bဂ\b\tဂ\t\nဂ\n\u000b᠌\u0004\f2\r\u001b", new Object[]{"bitField0_", "url_", "httpMethod_", h.f16954c, "requestPayloadBytes_", "responsePayloadBytes_", "httpResponseCode_", "responseContentType_", OKzW.VHpAO, "timeToRequestCompletedUs_", "timeToResponseInitiatedUs_", "timeToResponseCompletedUs_", "networkClientErrorReason_", h.f16955d, "customAttributes_", q.f16965a, "perfSessions_", z.class});
            case 3:
                return new t();
            case 4:
                return new p(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var == null) {
                    synchronized (t.class) {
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
                }
                return e2Var;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
