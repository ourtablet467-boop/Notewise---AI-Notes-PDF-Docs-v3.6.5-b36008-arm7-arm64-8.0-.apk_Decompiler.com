package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class v0 extends com.google.protobuf.l0 implements w0 {
    public static final int BLOCK_DATA_FIELD_NUMBER = 8;
    public static final int BLOCK_TYPE_FIELD_NUMBER = 9;
    public static final int CONTAINER_ID_FIELD_NUMBER = 10;
    public static final int CREATION_TIMESTAMP_FIELD_NUMBER = 5;
    private static final v0 DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int LAST_UPDATED_TIMESTAMP_FIELD_NUMBER = 6;
    public static final int NOTE_ID_FIELD_NUMBER = 3;
    public static final int PAGE_ID_FIELD_NUMBER = 4;
    private static volatile e2 PARSER = null;
    public static final int SIGNATURE_FIELD_NUMBER = 2;
    public static final int Z_POS_FIELD_NUMBER = 7;
    private int bitField0_;
    private int blockType_;
    private long creationTimestamp_;
    private long lastUpdatedTimestamp_;
    private int zPos_;
    private String id_ = "";
    private String signature_ = "";
    private String noteId_ = "";
    private String pageId_ = "";
    private com.google.protobuf.m blockData_ = com.google.protobuf.m.f9914c;
    private String containerId_ = "";

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements w0 {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a clearBlockData() {
            copyOnWrite();
            ((v0) this.instance).clearBlockData();
            return this;
        }

        public a clearBlockType() {
            copyOnWrite();
            ((v0) this.instance).clearBlockType();
            return this;
        }

        public a clearContainerId() {
            copyOnWrite();
            ((v0) this.instance).clearContainerId();
            return this;
        }

        public a clearCreationTimestamp() {
            copyOnWrite();
            ((v0) this.instance).clearCreationTimestamp();
            return this;
        }

        public a clearId() {
            copyOnWrite();
            ((v0) this.instance).clearId();
            return this;
        }

        public a clearLastUpdatedTimestamp() {
            copyOnWrite();
            ((v0) this.instance).clearLastUpdatedTimestamp();
            return this;
        }

        public a clearNoteId() {
            copyOnWrite();
            ((v0) this.instance).clearNoteId();
            return this;
        }

        public a clearPageId() {
            copyOnWrite();
            ((v0) this.instance).clearPageId();
            return this;
        }

        public a clearSignature() {
            copyOnWrite();
            ((v0) this.instance).clearSignature();
            return this;
        }

        public a clearZPos() {
            copyOnWrite();
            ((v0) this.instance).clearZPos();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public com.google.protobuf.m getBlockData() {
            return ((v0) this.instance).getBlockData();
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public bo.z getBlockType() {
            return ((v0) this.instance).getBlockType();
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public int getBlockTypeValue() {
            return ((v0) this.instance).getBlockTypeValue();
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public String getContainerId() {
            return ((v0) this.instance).getContainerId();
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public com.google.protobuf.m getContainerIdBytes() {
            return ((v0) this.instance).getContainerIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public long getCreationTimestamp() {
            return ((v0) this.instance).getCreationTimestamp();
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public String getId() {
            return ((v0) this.instance).getId();
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public com.google.protobuf.m getIdBytes() {
            return ((v0) this.instance).getIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public long getLastUpdatedTimestamp() {
            return ((v0) this.instance).getLastUpdatedTimestamp();
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public String getNoteId() {
            return ((v0) this.instance).getNoteId();
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public com.google.protobuf.m getNoteIdBytes() {
            return ((v0) this.instance).getNoteIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public String getPageId() {
            return ((v0) this.instance).getPageId();
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public com.google.protobuf.m getPageIdBytes() {
            return ((v0) this.instance).getPageIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public String getSignature() {
            return ((v0) this.instance).getSignature();
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public com.google.protobuf.m getSignatureBytes() {
            return ((v0) this.instance).getSignatureBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public int getZPos() {
            return ((v0) this.instance).getZPos();
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public boolean hasContainerId() {
            return ((v0) this.instance).hasContainerId();
        }

        @Override // com.yygg.note.app.api.dto.proto.w0
        public boolean hasLastUpdatedTimestamp() {
            return ((v0) this.instance).hasLastUpdatedTimestamp();
        }

        public a setBlockData(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((v0) this.instance).setBlockData(mVar);
            return this;
        }

        public a setBlockType(bo.z zVar) {
            copyOnWrite();
            ((v0) this.instance).setBlockType(zVar);
            return this;
        }

        public a setBlockTypeValue(int i11) {
            copyOnWrite();
            ((v0) this.instance).setBlockTypeValue(i11);
            return this;
        }

        public a setContainerId(String str) {
            copyOnWrite();
            ((v0) this.instance).setContainerId(str);
            return this;
        }

        public a setContainerIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((v0) this.instance).setContainerIdBytes(mVar);
            return this;
        }

        public a setCreationTimestamp(long j11) {
            copyOnWrite();
            ((v0) this.instance).setCreationTimestamp(j11);
            return this;
        }

        public a setId(String str) {
            copyOnWrite();
            ((v0) this.instance).setId(str);
            return this;
        }

        public a setIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((v0) this.instance).setIdBytes(mVar);
            return this;
        }

        public a setLastUpdatedTimestamp(long j11) {
            copyOnWrite();
            ((v0) this.instance).setLastUpdatedTimestamp(j11);
            return this;
        }

        public a setNoteId(String str) {
            copyOnWrite();
            ((v0) this.instance).setNoteId(str);
            return this;
        }

        public a setNoteIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((v0) this.instance).setNoteIdBytes(mVar);
            return this;
        }

        public a setPageId(String str) {
            copyOnWrite();
            ((v0) this.instance).setPageId(str);
            return this;
        }

        public a setPageIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((v0) this.instance).setPageIdBytes(mVar);
            return this;
        }

        public a setSignature(String str) {
            copyOnWrite();
            ((v0) this.instance).setSignature(str);
            return this;
        }

        public a setSignatureBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((v0) this.instance).setSignatureBytes(mVar);
            return this;
        }

        public a setZPos(int i11) {
            copyOnWrite();
            ((v0) this.instance).setZPos(i11);
            return this;
        }

        private a() {
            super(v0.DEFAULT_INSTANCE);
        }
    }

    static {
        v0 v0Var = new v0();
        DEFAULT_INSTANCE = v0Var;
        com.google.protobuf.l0.registerDefaultInstance(v0.class, v0Var);
    }

    private v0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBlockData() {
        this.blockData_ = getDefaultInstance().getBlockData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBlockType() {
        this.blockType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearContainerId() {
        this.bitField0_ &= -3;
        this.containerId_ = getDefaultInstance().getContainerId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCreationTimestamp() {
        this.creationTimestamp_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLastUpdatedTimestamp() {
        this.bitField0_ &= -2;
        this.lastUpdatedTimestamp_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNoteId() {
        this.noteId_ = getDefaultInstance().getNoteId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPageId() {
        this.pageId_ = getDefaultInstance().getPageId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSignature() {
        this.signature_ = getDefaultInstance().getSignature();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearZPos() {
        this.zPos_ = 0;
    }

    public static v0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static v0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (v0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static v0 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (v0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBlockData(com.google.protobuf.m mVar) {
        mVar.getClass();
        this.blockData_ = mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBlockType(bo.z zVar) {
        this.blockType_ = zVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBlockTypeValue(int i11) {
        this.blockType_ = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContainerId(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.containerId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContainerIdBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.containerId_ = mVar.x();
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCreationTimestamp(long j11) {
        this.creationTimestamp_ = j11;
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
        this.bitField0_ |= 1;
        this.lastUpdatedTimestamp_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNoteId(String str) {
        str.getClass();
        this.noteId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNoteIdBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.noteId_ = mVar.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageId(String str) {
        str.getClass();
        this.pageId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageIdBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.pageId_ = mVar.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSignature(String str) {
        str.getClass();
        this.signature_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSignatureBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.signature_ = mVar.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setZPos(int i11) {
        this.zPos_ = i11;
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005\u0002\u0006ဂ\u0000\u0007\u0004\b\n\t\f\nለ\u0001", new Object[]{"bitField0_", "id_", "signature_", "noteId_", "pageId_", "creationTimestamp_", "lastUpdatedTimestamp_", "zPos_", "blockData_", "blockType_", "containerId_"});
            case 3:
                return new v0();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (v0.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.w0
    public com.google.protobuf.m getBlockData() {
        return this.blockData_;
    }

    @Override // com.yygg.note.app.api.dto.proto.w0
    public bo.z getBlockType() {
        bo.z zVarA = bo.z.a(this.blockType_);
        if (zVarA == null) {
            zVarA = bo.z.UNRECOGNIZED;
        }
        return zVarA;
    }

    @Override // com.yygg.note.app.api.dto.proto.w0
    public int getBlockTypeValue() {
        return this.blockType_;
    }

    @Override // com.yygg.note.app.api.dto.proto.w0
    public String getContainerId() {
        return this.containerId_;
    }

    @Override // com.yygg.note.app.api.dto.proto.w0
    public com.google.protobuf.m getContainerIdBytes() {
        return com.google.protobuf.m.g(this.containerId_);
    }

    @Override // com.yygg.note.app.api.dto.proto.w0
    public long getCreationTimestamp() {
        return this.creationTimestamp_;
    }

    @Override // com.yygg.note.app.api.dto.proto.w0
    public String getId() {
        return this.id_;
    }

    @Override // com.yygg.note.app.api.dto.proto.w0
    public com.google.protobuf.m getIdBytes() {
        return com.google.protobuf.m.g(this.id_);
    }

    @Override // com.yygg.note.app.api.dto.proto.w0
    public long getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp_;
    }

    @Override // com.yygg.note.app.api.dto.proto.w0
    public String getNoteId() {
        return this.noteId_;
    }

    @Override // com.yygg.note.app.api.dto.proto.w0
    public com.google.protobuf.m getNoteIdBytes() {
        return com.google.protobuf.m.g(this.noteId_);
    }

    @Override // com.yygg.note.app.api.dto.proto.w0
    public String getPageId() {
        return this.pageId_;
    }

    @Override // com.yygg.note.app.api.dto.proto.w0
    public com.google.protobuf.m getPageIdBytes() {
        return com.google.protobuf.m.g(this.pageId_);
    }

    @Override // com.yygg.note.app.api.dto.proto.w0
    public String getSignature() {
        return this.signature_;
    }

    @Override // com.yygg.note.app.api.dto.proto.w0
    public com.google.protobuf.m getSignatureBytes() {
        return com.google.protobuf.m.g(this.signature_);
    }

    @Override // com.yygg.note.app.api.dto.proto.w0
    public int getZPos() {
        return this.zPos_;
    }

    @Override // com.yygg.note.app.api.dto.proto.w0
    public boolean hasContainerId() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.yygg.note.app.api.dto.proto.w0
    public boolean hasLastUpdatedTimestamp() {
        return (this.bitField0_ & 1) != 0;
    }

    public static a newBuilder(v0 v0Var) {
        return (a) DEFAULT_INSTANCE.createBuilder(v0Var);
    }

    public static v0 parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (v0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static v0 parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (v0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static v0 parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (v0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    public static v0 parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (v0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static v0 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (v0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static v0 parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (v0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static v0 parseFrom(InputStream inputStream) throws IOException {
        return (v0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static v0 parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (v0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static v0 parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (v0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static v0 parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (v0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}
