package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends com.google.protobuf.l0 implements s {
    public static final int CREATIONTIMESTAMP_FIELD_NUMBER = 1;
    private static final r DEFAULT_INSTANCE;
    private static volatile e2 PARSER = null;
    public static final int PART_FIELD_NUMBER = 3;
    public static final int ROLE_FIELD_NUMBER = 2;
    private long creationTimestamp_;
    private com.google.protobuf.e1 part_ = com.google.protobuf.l0.emptyProtobufList();
    private int role_;

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements s {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a addAllPart(Iterable<? extends t> iterable) {
            copyOnWrite();
            ((r) this.instance).addAllPart(iterable);
            return this;
        }

        public a addPart(t tVar) {
            copyOnWrite();
            ((r) this.instance).addPart(tVar);
            return this;
        }

        public a clearCreationTimestamp() {
            copyOnWrite();
            ((r) this.instance).clearCreationTimestamp();
            return this;
        }

        public a clearPart() {
            copyOnWrite();
            ((r) this.instance).clearPart();
            return this;
        }

        public a clearRole() {
            copyOnWrite();
            ((r) this.instance).clearRole();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.s
        public long getCreationTimestamp() {
            return ((r) this.instance).getCreationTimestamp();
        }

        @Override // com.yygg.note.app.api.dto.proto.s
        public t getPart(int i11) {
            return ((r) this.instance).getPart(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.s
        public int getPartCount() {
            return ((r) this.instance).getPartCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.s
        public List<t> getPartList() {
            return Collections.unmodifiableList(((r) this.instance).getPartList());
        }

        @Override // com.yygg.note.app.api.dto.proto.s
        public b getRole() {
            return ((r) this.instance).getRole();
        }

        @Override // com.yygg.note.app.api.dto.proto.s
        public int getRoleValue() {
            return ((r) this.instance).getRoleValue();
        }

        public a removePart(int i11) {
            copyOnWrite();
            ((r) this.instance).removePart(i11);
            return this;
        }

        public a setCreationTimestamp(long j11) {
            copyOnWrite();
            ((r) this.instance).setCreationTimestamp(j11);
            return this;
        }

        public a setPart(int i11, t tVar) {
            copyOnWrite();
            ((r) this.instance).setPart(i11, tVar);
            return this;
        }

        public a setRole(b bVar) {
            copyOnWrite();
            ((r) this.instance).setRole(bVar);
            return this;
        }

        public a setRoleValue(int i11) {
            copyOnWrite();
            ((r) this.instance).setRoleValue(i11);
            return this;
        }

        private a() {
            super(r.DEFAULT_INSTANCE);
        }

        public a addPart(int i11, t tVar) {
            copyOnWrite();
            ((r) this.instance).addPart(i11, tVar);
            return this;
        }

        public a setPart(int i11, t.a aVar) {
            copyOnWrite();
            ((r) this.instance).setPart(i11, (t) aVar.m19build());
            return this;
        }

        public a addPart(t.a aVar) {
            copyOnWrite();
            ((r) this.instance).addPart((t) aVar.m19build());
            return this;
        }

        public a addPart(int i11, t.a aVar) {
            copyOnWrite();
            ((r) this.instance).addPart(i11, (t) aVar.m19build());
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public enum b implements com.google.protobuf.s0 {
        WIRE_AI_SESSION_ROLE_UNKNOWN(0),
        WIRE_AI_SESSION_ROLE_USER(1),
        WIRE_AI_SESSION_ROLE_MODEL(2),
        UNRECOGNIZED(-1);

        public static final int WIRE_AI_SESSION_ROLE_MODEL_VALUE = 2;
        public static final int WIRE_AI_SESSION_ROLE_UNKNOWN_VALUE = 0;
        public static final int WIRE_AI_SESSION_ROLE_USER_VALUE = 1;
        private static final com.google.protobuf.t0 internalValueMap = new a();
        private final int value;

        /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
        public class a implements com.google.protobuf.t0 {
            public b findValueByNumber(int i11) {
                return b.forNumber(i11);
            }
        }

        /* JADX INFO: renamed from: com.yygg.note.app.api.dto.proto.r$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
        public static final class C0116b implements com.google.protobuf.u0 {
            static final com.google.protobuf.u0 INSTANCE = new C0116b();

            private C0116b() {
            }

            @Override // com.google.protobuf.u0
            public boolean isInRange(int i11) {
                return b.forNumber(i11) != null;
            }
        }

        b(int i11) {
            this.value = i11;
        }

        public static b forNumber(int i11) {
            if (i11 == 0) {
                return WIRE_AI_SESSION_ROLE_UNKNOWN;
            }
            if (i11 == 1) {
                return WIRE_AI_SESSION_ROLE_USER;
            }
            if (i11 != 2) {
                return null;
            }
            return WIRE_AI_SESSION_ROLE_MODEL;
        }

        public static com.google.protobuf.t0 internalGetValueMap() {
            return internalValueMap;
        }

        public static com.google.protobuf.u0 internalGetVerifier() {
            return C0116b.INSTANCE;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.google.protobuf.s0
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static b valueOf(int i11) {
            return forNumber(i11);
        }
    }

    static {
        r rVar = new r();
        DEFAULT_INSTANCE = rVar;
        com.google.protobuf.l0.registerDefaultInstance(r.class, rVar);
    }

    private r() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllPart(Iterable<? extends t> iterable) {
        ensurePartIsMutable();
        com.google.protobuf.c.addAll(iterable, this.part_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPart(t tVar) {
        tVar.getClass();
        ensurePartIsMutable();
        this.part_.add(tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCreationTimestamp() {
        this.creationTimestamp_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPart() {
        this.part_ = com.google.protobuf.l0.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRole() {
        this.role_ = 0;
    }

    private void ensurePartIsMutable() {
        com.google.protobuf.e1 e1Var = this.part_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            this.part_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
    }

    public static r getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static r parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (r) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static r parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (r) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removePart(int i11) {
        ensurePartIsMutable();
        this.part_.remove(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCreationTimestamp(long j11) {
        this.creationTimestamp_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPart(int i11, t tVar) {
        tVar.getClass();
        ensurePartIsMutable();
        this.part_.set(i11, tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRole(b bVar) {
        this.role_ = bVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRoleValue(int i11) {
        this.role_ = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(com.google.protobuf.k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0002\u0002\f\u0003\u001b", new Object[]{"creationTimestamp_", "role_", "part_", t.class});
            case 3:
                return new r();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (r.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.s
    public long getCreationTimestamp() {
        return this.creationTimestamp_;
    }

    @Override // com.yygg.note.app.api.dto.proto.s
    public t getPart(int i11) {
        return (t) this.part_.get(i11);
    }

    @Override // com.yygg.note.app.api.dto.proto.s
    public int getPartCount() {
        return this.part_.size();
    }

    @Override // com.yygg.note.app.api.dto.proto.s
    public List<t> getPartList() {
        return this.part_;
    }

    public w getPartOrBuilder(int i11) {
        return (w) this.part_.get(i11);
    }

    public List<? extends w> getPartOrBuilderList() {
        return this.part_;
    }

    @Override // com.yygg.note.app.api.dto.proto.s
    public b getRole() {
        b bVarForNumber = b.forNumber(this.role_);
        if (bVarForNumber == null) {
            bVarForNumber = b.UNRECOGNIZED;
        }
        return bVarForNumber;
    }

    @Override // com.yygg.note.app.api.dto.proto.s
    public int getRoleValue() {
        return this.role_;
    }

    public static a newBuilder(r rVar) {
        return (a) DEFAULT_INSTANCE.createBuilder(rVar);
    }

    public static r parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (r) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static r parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (r) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static r parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (r) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPart(int i11, t tVar) {
        tVar.getClass();
        ensurePartIsMutable();
        this.part_.add(i11, tVar);
    }

    public static r parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (r) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static r parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (r) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static r parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (r) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static r parseFrom(InputStream inputStream) throws IOException {
        return (r) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static r parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (r) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static r parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (r) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static r parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (r) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}
