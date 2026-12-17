package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h1 extends com.google.protobuf.l0 implements i1 {
    private static final h1 DEFAULT_INSTANCE;
    public static final int EMAIL_FIELD_NUMBER = 2;
    public static final int LAST_PROFILE_IMAGE_UPDATED_TIMESTAMP_FIELD_NUMBER = 5;
    public static final int LAST_UPDATED_TIMESTAMP_FIELD_NUMBER = 4;
    public static final int NAME_FIELD_NUMBER = 3;
    private static volatile e2 PARSER = null;
    public static final int USER_ID_FIELD_NUMBER = 1;
    private long lastProfileImageUpdatedTimestamp_;
    private long lastUpdatedTimestamp_;
    private String userId_ = "";
    private String email_ = "";
    private String name_ = "";

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements i1 {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a clearEmail() {
            copyOnWrite();
            ((h1) this.instance).clearEmail();
            return this;
        }

        public a clearLastProfileImageUpdatedTimestamp() {
            copyOnWrite();
            ((h1) this.instance).clearLastProfileImageUpdatedTimestamp();
            return this;
        }

        public a clearLastUpdatedTimestamp() {
            copyOnWrite();
            ((h1) this.instance).clearLastUpdatedTimestamp();
            return this;
        }

        public a clearName() {
            copyOnWrite();
            ((h1) this.instance).clearName();
            return this;
        }

        public a clearUserId() {
            copyOnWrite();
            ((h1) this.instance).clearUserId();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.i1
        public String getEmail() {
            return ((h1) this.instance).getEmail();
        }

        @Override // com.yygg.note.app.api.dto.proto.i1
        public com.google.protobuf.m getEmailBytes() {
            return ((h1) this.instance).getEmailBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.i1
        public long getLastProfileImageUpdatedTimestamp() {
            return ((h1) this.instance).getLastProfileImageUpdatedTimestamp();
        }

        @Override // com.yygg.note.app.api.dto.proto.i1
        public long getLastUpdatedTimestamp() {
            return ((h1) this.instance).getLastUpdatedTimestamp();
        }

        @Override // com.yygg.note.app.api.dto.proto.i1
        public String getName() {
            return ((h1) this.instance).getName();
        }

        @Override // com.yygg.note.app.api.dto.proto.i1
        public com.google.protobuf.m getNameBytes() {
            return ((h1) this.instance).getNameBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.i1
        public String getUserId() {
            return ((h1) this.instance).getUserId();
        }

        @Override // com.yygg.note.app.api.dto.proto.i1
        public com.google.protobuf.m getUserIdBytes() {
            return ((h1) this.instance).getUserIdBytes();
        }

        public a setEmail(String str) {
            copyOnWrite();
            ((h1) this.instance).setEmail(str);
            return this;
        }

        public a setEmailBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((h1) this.instance).setEmailBytes(mVar);
            return this;
        }

        public a setLastProfileImageUpdatedTimestamp(long j11) {
            copyOnWrite();
            ((h1) this.instance).setLastProfileImageUpdatedTimestamp(j11);
            return this;
        }

        public a setLastUpdatedTimestamp(long j11) {
            copyOnWrite();
            ((h1) this.instance).setLastUpdatedTimestamp(j11);
            return this;
        }

        public a setName(String str) {
            copyOnWrite();
            ((h1) this.instance).setName(str);
            return this;
        }

        public a setNameBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((h1) this.instance).setNameBytes(mVar);
            return this;
        }

        public a setUserId(String str) {
            copyOnWrite();
            ((h1) this.instance).setUserId(str);
            return this;
        }

        public a setUserIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((h1) this.instance).setUserIdBytes(mVar);
            return this;
        }

        private a() {
            super(h1.DEFAULT_INSTANCE);
        }
    }

    static {
        h1 h1Var = new h1();
        DEFAULT_INSTANCE = h1Var;
        com.google.protobuf.l0.registerDefaultInstance(h1.class, h1Var);
    }

    private h1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEmail() {
        this.email_ = getDefaultInstance().getEmail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLastProfileImageUpdatedTimestamp() {
        this.lastProfileImageUpdatedTimestamp_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLastUpdatedTimestamp() {
        this.lastUpdatedTimestamp_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUserId() {
        this.userId_ = getDefaultInstance().getUserId();
    }

    public static h1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static h1 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (h1) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static h1 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (h1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEmail(String str) {
        str.getClass();
        this.email_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEmailBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.email_ = mVar.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLastProfileImageUpdatedTimestamp(long j11) {
        this.lastProfileImageUpdatedTimestamp_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLastUpdatedTimestamp(long j11) {
        this.lastUpdatedTimestamp_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.name_ = mVar.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUserId(String str) {
        str.getClass();
        this.userId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUserIdBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.userId_ = mVar.x();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\u0002\u0005\u0002", new Object[]{"userId_", "email_", "name_", "lastUpdatedTimestamp_", "lastProfileImageUpdatedTimestamp_"});
            case 3:
                return new h1();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (h1.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.i1
    public String getEmail() {
        return this.email_;
    }

    @Override // com.yygg.note.app.api.dto.proto.i1
    public com.google.protobuf.m getEmailBytes() {
        return com.google.protobuf.m.g(this.email_);
    }

    @Override // com.yygg.note.app.api.dto.proto.i1
    public long getLastProfileImageUpdatedTimestamp() {
        return this.lastProfileImageUpdatedTimestamp_;
    }

    @Override // com.yygg.note.app.api.dto.proto.i1
    public long getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp_;
    }

    @Override // com.yygg.note.app.api.dto.proto.i1
    public String getName() {
        return this.name_;
    }

    @Override // com.yygg.note.app.api.dto.proto.i1
    public com.google.protobuf.m getNameBytes() {
        return com.google.protobuf.m.g(this.name_);
    }

    @Override // com.yygg.note.app.api.dto.proto.i1
    public String getUserId() {
        return this.userId_;
    }

    @Override // com.yygg.note.app.api.dto.proto.i1
    public com.google.protobuf.m getUserIdBytes() {
        return com.google.protobuf.m.g(this.userId_);
    }

    public static a newBuilder(h1 h1Var) {
        return (a) DEFAULT_INSTANCE.createBuilder(h1Var);
    }

    public static h1 parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (h1) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static h1 parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (h1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static h1 parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (h1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    public static h1 parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (h1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static h1 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (h1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static h1 parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (h1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static h1 parseFrom(InputStream inputStream) throws IOException {
        return (h1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static h1 parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (h1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static h1 parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (h1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static h1 parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (h1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}
