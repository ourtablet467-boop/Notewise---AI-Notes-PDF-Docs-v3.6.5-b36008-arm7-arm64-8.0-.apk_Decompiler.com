package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f1 extends com.google.protobuf.l0 implements g1 {
    private static final f1 DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int LAST_UPDATED_TIMESTAMP_FIELD_NUMBER = 5;
    public static final int NAME_FIELD_NUMBER = 2;
    public static final int ORDER_FIELD_NUMBER = 4;
    private static volatile e2 PARSER = null;
    public static final int PREVIEW_URL_FIELD_NUMBER = 3;
    private int bitField0_;
    private long lastUpdatedTimestamp_;
    private int order_;
    private String id_ = "";
    private String name_ = "";
    private String previewUrl_ = "";

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements g1 {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a clearId() {
            copyOnWrite();
            ((f1) this.instance).clearId();
            return this;
        }

        public a clearLastUpdatedTimestamp() {
            copyOnWrite();
            ((f1) this.instance).clearLastUpdatedTimestamp();
            return this;
        }

        public a clearName() {
            copyOnWrite();
            ((f1) this.instance).clearName();
            return this;
        }

        public a clearOrder() {
            copyOnWrite();
            ((f1) this.instance).clearOrder();
            return this;
        }

        public a clearPreviewUrl() {
            copyOnWrite();
            ((f1) this.instance).clearPreviewUrl();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.g1
        public String getId() {
            return ((f1) this.instance).getId();
        }

        @Override // com.yygg.note.app.api.dto.proto.g1
        public com.google.protobuf.m getIdBytes() {
            return ((f1) this.instance).getIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.g1
        public long getLastUpdatedTimestamp() {
            return ((f1) this.instance).getLastUpdatedTimestamp();
        }

        @Override // com.yygg.note.app.api.dto.proto.g1
        public String getName() {
            return ((f1) this.instance).getName();
        }

        @Override // com.yygg.note.app.api.dto.proto.g1
        public com.google.protobuf.m getNameBytes() {
            return ((f1) this.instance).getNameBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.g1
        public int getOrder() {
            return ((f1) this.instance).getOrder();
        }

        @Override // com.yygg.note.app.api.dto.proto.g1
        public String getPreviewUrl() {
            return ((f1) this.instance).getPreviewUrl();
        }

        @Override // com.yygg.note.app.api.dto.proto.g1
        public com.google.protobuf.m getPreviewUrlBytes() {
            return ((f1) this.instance).getPreviewUrlBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.g1
        public boolean hasPreviewUrl() {
            return ((f1) this.instance).hasPreviewUrl();
        }

        public a setId(String str) {
            copyOnWrite();
            ((f1) this.instance).setId(str);
            return this;
        }

        public a setIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((f1) this.instance).setIdBytes(mVar);
            return this;
        }

        public a setLastUpdatedTimestamp(long j11) {
            copyOnWrite();
            ((f1) this.instance).setLastUpdatedTimestamp(j11);
            return this;
        }

        public a setName(String str) {
            copyOnWrite();
            ((f1) this.instance).setName(str);
            return this;
        }

        public a setNameBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((f1) this.instance).setNameBytes(mVar);
            return this;
        }

        public a setOrder(int i11) {
            copyOnWrite();
            ((f1) this.instance).setOrder(i11);
            return this;
        }

        public a setPreviewUrl(String str) {
            copyOnWrite();
            ((f1) this.instance).setPreviewUrl(str);
            return this;
        }

        public a setPreviewUrlBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((f1) this.instance).setPreviewUrlBytes(mVar);
            return this;
        }

        private a() {
            super(f1.DEFAULT_INSTANCE);
        }
    }

    static {
        f1 f1Var = new f1();
        DEFAULT_INSTANCE = f1Var;
        com.google.protobuf.l0.registerDefaultInstance(f1.class, f1Var);
    }

    private f1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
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
    public void clearOrder() {
        this.order_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPreviewUrl() {
        this.bitField0_ &= -2;
        this.previewUrl_ = getDefaultInstance().getPreviewUrl();
    }

    public static f1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static f1 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (f1) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static f1 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (f1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setId(String str) {
        str.getClass();
        this.id_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIdBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.id_ = mVar.x();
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
    public void setOrder(int i11) {
        this.order_ = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPreviewUrl(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.previewUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPreviewUrlBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.previewUrl_ = mVar.x();
        this.bitField0_ |= 1;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(com.google.protobuf.k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003ለ\u0000\u0004\u0004\u0005\u0002", new Object[]{"bitField0_", "id_", "name_", "previewUrl_", "order_", "lastUpdatedTimestamp_"});
            case 3:
                return new f1();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (f1.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.g1
    public String getId() {
        return this.id_;
    }

    @Override // com.yygg.note.app.api.dto.proto.g1
    public com.google.protobuf.m getIdBytes() {
        return com.google.protobuf.m.g(this.id_);
    }

    @Override // com.yygg.note.app.api.dto.proto.g1
    public long getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp_;
    }

    @Override // com.yygg.note.app.api.dto.proto.g1
    public String getName() {
        return this.name_;
    }

    @Override // com.yygg.note.app.api.dto.proto.g1
    public com.google.protobuf.m getNameBytes() {
        return com.google.protobuf.m.g(this.name_);
    }

    @Override // com.yygg.note.app.api.dto.proto.g1
    public int getOrder() {
        return this.order_;
    }

    @Override // com.yygg.note.app.api.dto.proto.g1
    public String getPreviewUrl() {
        return this.previewUrl_;
    }

    @Override // com.yygg.note.app.api.dto.proto.g1
    public com.google.protobuf.m getPreviewUrlBytes() {
        return com.google.protobuf.m.g(this.previewUrl_);
    }

    @Override // com.yygg.note.app.api.dto.proto.g1
    public boolean hasPreviewUrl() {
        return (this.bitField0_ & 1) != 0;
    }

    public static a newBuilder(f1 f1Var) {
        return (a) DEFAULT_INSTANCE.createBuilder(f1Var);
    }

    public static f1 parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (f1) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static f1 parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (f1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static f1 parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (f1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    public static f1 parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (f1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static f1 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (f1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static f1 parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (f1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static f1 parseFrom(InputStream inputStream) throws IOException {
        return (f1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static f1 parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (f1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static f1 parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (f1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static f1 parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (f1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}
