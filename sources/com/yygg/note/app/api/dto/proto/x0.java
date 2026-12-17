package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class x0 extends com.google.protobuf.l0 implements y0 {
    public static final int CREATION_TIMESTAMP_FIELD_NUMBER = 5;
    private static final x0 DEFAULT_INSTANCE;
    public static final int GROUP_DATA_FIELD_NUMBER = 7;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int LAST_UPDATED_TIMESTAMP_FIELD_NUMBER = 6;
    public static final int NOTE_ID_FIELD_NUMBER = 3;
    public static final int OWNER_ID_FIELD_NUMBER = 2;
    public static final int PAGE_ID_FIELD_NUMBER = 4;
    private static volatile e2 PARSER;
    private int bitField0_;
    private long creationTimestamp_;
    private bo.d0 groupData_;
    private long lastUpdatedTimestamp_;
    private String id_ = "";
    private String ownerId_ = "";
    private String noteId_ = "";
    private String pageId_ = "";

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements y0 {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a clearCreationTimestamp() {
            copyOnWrite();
            ((x0) this.instance).clearCreationTimestamp();
            return this;
        }

        public a clearGroupData() {
            copyOnWrite();
            ((x0) this.instance).clearGroupData();
            return this;
        }

        public a clearId() {
            copyOnWrite();
            ((x0) this.instance).clearId();
            return this;
        }

        public a clearLastUpdatedTimestamp() {
            copyOnWrite();
            ((x0) this.instance).clearLastUpdatedTimestamp();
            return this;
        }

        public a clearNoteId() {
            copyOnWrite();
            ((x0) this.instance).clearNoteId();
            return this;
        }

        public a clearOwnerId() {
            copyOnWrite();
            ((x0) this.instance).clearOwnerId();
            return this;
        }

        public a clearPageId() {
            copyOnWrite();
            ((x0) this.instance).clearPageId();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.y0
        public long getCreationTimestamp() {
            return ((x0) this.instance).getCreationTimestamp();
        }

        @Override // com.yygg.note.app.api.dto.proto.y0
        public bo.d0 getGroupData() {
            return ((x0) this.instance).getGroupData();
        }

        @Override // com.yygg.note.app.api.dto.proto.y0
        public String getId() {
            return ((x0) this.instance).getId();
        }

        @Override // com.yygg.note.app.api.dto.proto.y0
        public com.google.protobuf.m getIdBytes() {
            return ((x0) this.instance).getIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.y0
        public long getLastUpdatedTimestamp() {
            return ((x0) this.instance).getLastUpdatedTimestamp();
        }

        @Override // com.yygg.note.app.api.dto.proto.y0
        public String getNoteId() {
            return ((x0) this.instance).getNoteId();
        }

        @Override // com.yygg.note.app.api.dto.proto.y0
        public com.google.protobuf.m getNoteIdBytes() {
            return ((x0) this.instance).getNoteIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.y0
        public String getOwnerId() {
            return ((x0) this.instance).getOwnerId();
        }

        @Override // com.yygg.note.app.api.dto.proto.y0
        public com.google.protobuf.m getOwnerIdBytes() {
            return ((x0) this.instance).getOwnerIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.y0
        public String getPageId() {
            return ((x0) this.instance).getPageId();
        }

        @Override // com.yygg.note.app.api.dto.proto.y0
        public com.google.protobuf.m getPageIdBytes() {
            return ((x0) this.instance).getPageIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.y0
        public boolean hasGroupData() {
            return ((x0) this.instance).hasGroupData();
        }

        public a mergeGroupData(bo.d0 d0Var) {
            copyOnWrite();
            ((x0) this.instance).mergeGroupData(d0Var);
            return this;
        }

        public a setCreationTimestamp(long j11) {
            copyOnWrite();
            ((x0) this.instance).setCreationTimestamp(j11);
            return this;
        }

        public a setGroupData(bo.d0 d0Var) {
            copyOnWrite();
            ((x0) this.instance).setGroupData(d0Var);
            return this;
        }

        public a setId(String str) {
            copyOnWrite();
            ((x0) this.instance).setId(str);
            return this;
        }

        public a setIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((x0) this.instance).setIdBytes(mVar);
            return this;
        }

        public a setLastUpdatedTimestamp(long j11) {
            copyOnWrite();
            ((x0) this.instance).setLastUpdatedTimestamp(j11);
            return this;
        }

        public a setNoteId(String str) {
            copyOnWrite();
            ((x0) this.instance).setNoteId(str);
            return this;
        }

        public a setNoteIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((x0) this.instance).setNoteIdBytes(mVar);
            return this;
        }

        public a setOwnerId(String str) {
            copyOnWrite();
            ((x0) this.instance).setOwnerId(str);
            return this;
        }

        public a setOwnerIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((x0) this.instance).setOwnerIdBytes(mVar);
            return this;
        }

        public a setPageId(String str) {
            copyOnWrite();
            ((x0) this.instance).setPageId(str);
            return this;
        }

        public a setPageIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((x0) this.instance).setPageIdBytes(mVar);
            return this;
        }

        private a() {
            super(x0.DEFAULT_INSTANCE);
        }

        public a setGroupData(bo.c0 c0Var) {
            copyOnWrite();
            ((x0) this.instance).setGroupData((bo.d0) c0Var.m19build());
            return this;
        }
    }

    static {
        x0 x0Var = new x0();
        DEFAULT_INSTANCE = x0Var;
        com.google.protobuf.l0.registerDefaultInstance(x0.class, x0Var);
    }

    private x0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCreationTimestamp() {
        this.creationTimestamp_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGroupData() {
        this.groupData_ = null;
        this.bitField0_ &= -2;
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
    public void clearNoteId() {
        this.noteId_ = getDefaultInstance().getNoteId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOwnerId() {
        this.ownerId_ = getDefaultInstance().getOwnerId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPageId() {
        this.pageId_ = getDefaultInstance().getPageId();
    }

    public static x0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeGroupData(bo.d0 d0Var) {
        d0Var.getClass();
        bo.d0 d0Var2 = this.groupData_;
        if (d0Var2 == null || d0Var2 == bo.d0.u()) {
            this.groupData_ = d0Var;
        } else {
            this.groupData_ = (bo.d0) ((bo.c0) bo.d0.y(this.groupData_).mergeFrom((com.google.protobuf.l0) d0Var)).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static x0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (x0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static x0 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (x0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCreationTimestamp(long j11) {
        this.creationTimestamp_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGroupData(bo.d0 d0Var) {
        d0Var.getClass();
        this.groupData_ = d0Var;
        this.bitField0_ |= 1;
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
    public void setOwnerId(String str) {
        str.getClass();
        this.ownerId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOwnerIdBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.ownerId_ = mVar.x();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005\u0002\u0006\u0002\u0007ဉ\u0000", new Object[]{"bitField0_", "id_", "ownerId_", "noteId_", "pageId_", "creationTimestamp_", "lastUpdatedTimestamp_", "groupData_"});
            case 3:
                return new x0();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (x0.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.y0
    public long getCreationTimestamp() {
        return this.creationTimestamp_;
    }

    @Override // com.yygg.note.app.api.dto.proto.y0
    public bo.d0 getGroupData() {
        bo.d0 d0VarU = this.groupData_;
        if (d0VarU == null) {
            d0VarU = bo.d0.u();
        }
        return d0VarU;
    }

    @Override // com.yygg.note.app.api.dto.proto.y0
    public String getId() {
        return this.id_;
    }

    @Override // com.yygg.note.app.api.dto.proto.y0
    public com.google.protobuf.m getIdBytes() {
        return com.google.protobuf.m.g(this.id_);
    }

    @Override // com.yygg.note.app.api.dto.proto.y0
    public long getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp_;
    }

    @Override // com.yygg.note.app.api.dto.proto.y0
    public String getNoteId() {
        return this.noteId_;
    }

    @Override // com.yygg.note.app.api.dto.proto.y0
    public com.google.protobuf.m getNoteIdBytes() {
        return com.google.protobuf.m.g(this.noteId_);
    }

    @Override // com.yygg.note.app.api.dto.proto.y0
    public String getOwnerId() {
        return this.ownerId_;
    }

    @Override // com.yygg.note.app.api.dto.proto.y0
    public com.google.protobuf.m getOwnerIdBytes() {
        return com.google.protobuf.m.g(this.ownerId_);
    }

    @Override // com.yygg.note.app.api.dto.proto.y0
    public String getPageId() {
        return this.pageId_;
    }

    @Override // com.yygg.note.app.api.dto.proto.y0
    public com.google.protobuf.m getPageIdBytes() {
        return com.google.protobuf.m.g(this.pageId_);
    }

    @Override // com.yygg.note.app.api.dto.proto.y0
    public boolean hasGroupData() {
        return (this.bitField0_ & 1) != 0;
    }

    public static a newBuilder(x0 x0Var) {
        return (a) DEFAULT_INSTANCE.createBuilder(x0Var);
    }

    public static x0 parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (x0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static x0 parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (x0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static x0 parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (x0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    public static x0 parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (x0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static x0 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (x0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static x0 parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (x0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static x0 parseFrom(InputStream inputStream) throws IOException {
        return (x0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static x0 parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (x0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static x0 parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (x0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static x0 parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (x0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}
