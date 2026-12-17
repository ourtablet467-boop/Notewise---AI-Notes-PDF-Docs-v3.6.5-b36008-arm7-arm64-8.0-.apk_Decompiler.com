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
public final class z0 extends com.google.protobuf.l0 implements a1 {
    public static final int ADDED_BLOCKS_FIELD_NUMBER = 5;
    public static final int ADDED_GROUPS_FIELD_NUMBER = 8;
    private static final z0 DEFAULT_INSTANCE;
    public static final int DELETED_BLOCK_IDS_FIELD_NUMBER = 6;
    public static final int DELETED_GROUP_IDS_FIELD_NUMBER = 9;
    public static final int IS_ADDED_BLOCKS_NEW_ONLY_FIELD_NUMBER = 10;
    public static final int IS_ADDED_GROUPS_NEW_ONLY_FIELD_NUMBER = 11;
    public static final int MODIFIED_BLOCKS_FIELD_NUMBER = 4;
    public static final int MODIFIED_GROUPS_FIELD_NUMBER = 7;
    public static final int NOTE_ID_FIELD_NUMBER = 1;
    public static final int PAGE_ID_FIELD_NUMBER = 2;
    private static volatile e2 PARSER = null;
    public static final int TIMESTAMP_FIELD_NUMBER = 3;
    private int bitField0_;
    private boolean isAddedBlocksNewOnly_;
    private boolean isAddedGroupsNewOnly_;
    private long timestamp_;
    private String noteId_ = "";
    private String pageId_ = "";
    private com.google.protobuf.e1 modifiedBlocks_ = com.google.protobuf.l0.emptyProtobufList();
    private com.google.protobuf.e1 addedBlocks_ = com.google.protobuf.l0.emptyProtobufList();
    private com.google.protobuf.e1 deletedBlockIds_ = com.google.protobuf.l0.emptyProtobufList();
    private com.google.protobuf.e1 modifiedGroups_ = com.google.protobuf.l0.emptyProtobufList();
    private com.google.protobuf.e1 addedGroups_ = com.google.protobuf.l0.emptyProtobufList();
    private com.google.protobuf.e1 deletedGroupIds_ = com.google.protobuf.l0.emptyProtobufList();

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements a1 {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a addAddedBlocks(v0 v0Var) {
            copyOnWrite();
            ((z0) this.instance).addAddedBlocks(v0Var);
            return this;
        }

        public a addAddedGroups(x0 x0Var) {
            copyOnWrite();
            ((z0) this.instance).addAddedGroups(x0Var);
            return this;
        }

        public a addAllAddedBlocks(Iterable<? extends v0> iterable) {
            copyOnWrite();
            ((z0) this.instance).addAllAddedBlocks(iterable);
            return this;
        }

        public a addAllAddedGroups(Iterable<? extends x0> iterable) {
            copyOnWrite();
            ((z0) this.instance).addAllAddedGroups(iterable);
            return this;
        }

        public a addAllDeletedBlockIds(Iterable<String> iterable) {
            copyOnWrite();
            ((z0) this.instance).addAllDeletedBlockIds(iterable);
            return this;
        }

        public a addAllDeletedGroupIds(Iterable<String> iterable) {
            copyOnWrite();
            ((z0) this.instance).addAllDeletedGroupIds(iterable);
            return this;
        }

        public a addAllModifiedBlocks(Iterable<? extends v0> iterable) {
            copyOnWrite();
            ((z0) this.instance).addAllModifiedBlocks(iterable);
            return this;
        }

        public a addAllModifiedGroups(Iterable<? extends x0> iterable) {
            copyOnWrite();
            ((z0) this.instance).addAllModifiedGroups(iterable);
            return this;
        }

        public a addDeletedBlockIds(String str) {
            copyOnWrite();
            ((z0) this.instance).addDeletedBlockIds(str);
            return this;
        }

        public a addDeletedBlockIdsBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((z0) this.instance).addDeletedBlockIdsBytes(mVar);
            return this;
        }

        public a addDeletedGroupIds(String str) {
            copyOnWrite();
            ((z0) this.instance).addDeletedGroupIds(str);
            return this;
        }

        public a addDeletedGroupIdsBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((z0) this.instance).addDeletedGroupIdsBytes(mVar);
            return this;
        }

        public a addModifiedBlocks(v0 v0Var) {
            copyOnWrite();
            ((z0) this.instance).addModifiedBlocks(v0Var);
            return this;
        }

        public a addModifiedGroups(x0 x0Var) {
            copyOnWrite();
            ((z0) this.instance).addModifiedGroups(x0Var);
            return this;
        }

        public a clearAddedBlocks() {
            copyOnWrite();
            ((z0) this.instance).clearAddedBlocks();
            return this;
        }

        public a clearAddedGroups() {
            copyOnWrite();
            ((z0) this.instance).clearAddedGroups();
            return this;
        }

        public a clearDeletedBlockIds() {
            copyOnWrite();
            ((z0) this.instance).clearDeletedBlockIds();
            return this;
        }

        public a clearDeletedGroupIds() {
            copyOnWrite();
            ((z0) this.instance).clearDeletedGroupIds();
            return this;
        }

        public a clearIsAddedBlocksNewOnly() {
            copyOnWrite();
            ((z0) this.instance).clearIsAddedBlocksNewOnly();
            return this;
        }

        public a clearIsAddedGroupsNewOnly() {
            copyOnWrite();
            ((z0) this.instance).clearIsAddedGroupsNewOnly();
            return this;
        }

        public a clearModifiedBlocks() {
            copyOnWrite();
            ((z0) this.instance).clearModifiedBlocks();
            return this;
        }

        public a clearModifiedGroups() {
            copyOnWrite();
            ((z0) this.instance).clearModifiedGroups();
            return this;
        }

        public a clearNoteId() {
            copyOnWrite();
            ((z0) this.instance).clearNoteId();
            return this;
        }

        public a clearPageId() {
            copyOnWrite();
            ((z0) this.instance).clearPageId();
            return this;
        }

        public a clearTimestamp() {
            copyOnWrite();
            ((z0) this.instance).clearTimestamp();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public v0 getAddedBlocks(int i11) {
            return ((z0) this.instance).getAddedBlocks(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public int getAddedBlocksCount() {
            return ((z0) this.instance).getAddedBlocksCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public List<v0> getAddedBlocksList() {
            return Collections.unmodifiableList(((z0) this.instance).getAddedBlocksList());
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public x0 getAddedGroups(int i11) {
            return ((z0) this.instance).getAddedGroups(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public int getAddedGroupsCount() {
            return ((z0) this.instance).getAddedGroupsCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public List<x0> getAddedGroupsList() {
            return Collections.unmodifiableList(((z0) this.instance).getAddedGroupsList());
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public String getDeletedBlockIds(int i11) {
            return ((z0) this.instance).getDeletedBlockIds(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public com.google.protobuf.m getDeletedBlockIdsBytes(int i11) {
            return ((z0) this.instance).getDeletedBlockIdsBytes(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public int getDeletedBlockIdsCount() {
            return ((z0) this.instance).getDeletedBlockIdsCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public List<String> getDeletedBlockIdsList() {
            return Collections.unmodifiableList(((z0) this.instance).getDeletedBlockIdsList());
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public String getDeletedGroupIds(int i11) {
            return ((z0) this.instance).getDeletedGroupIds(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public com.google.protobuf.m getDeletedGroupIdsBytes(int i11) {
            return ((z0) this.instance).getDeletedGroupIdsBytes(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public int getDeletedGroupIdsCount() {
            return ((z0) this.instance).getDeletedGroupIdsCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public List<String> getDeletedGroupIdsList() {
            return Collections.unmodifiableList(((z0) this.instance).getDeletedGroupIdsList());
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public boolean getIsAddedBlocksNewOnly() {
            return ((z0) this.instance).getIsAddedBlocksNewOnly();
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public boolean getIsAddedGroupsNewOnly() {
            return ((z0) this.instance).getIsAddedGroupsNewOnly();
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public v0 getModifiedBlocks(int i11) {
            return ((z0) this.instance).getModifiedBlocks(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public int getModifiedBlocksCount() {
            return ((z0) this.instance).getModifiedBlocksCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public List<v0> getModifiedBlocksList() {
            return Collections.unmodifiableList(((z0) this.instance).getModifiedBlocksList());
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public x0 getModifiedGroups(int i11) {
            return ((z0) this.instance).getModifiedGroups(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public int getModifiedGroupsCount() {
            return ((z0) this.instance).getModifiedGroupsCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public List<x0> getModifiedGroupsList() {
            return Collections.unmodifiableList(((z0) this.instance).getModifiedGroupsList());
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public String getNoteId() {
            return ((z0) this.instance).getNoteId();
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public com.google.protobuf.m getNoteIdBytes() {
            return ((z0) this.instance).getNoteIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public String getPageId() {
            return ((z0) this.instance).getPageId();
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public com.google.protobuf.m getPageIdBytes() {
            return ((z0) this.instance).getPageIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public long getTimestamp() {
            return ((z0) this.instance).getTimestamp();
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public boolean hasIsAddedBlocksNewOnly() {
            return ((z0) this.instance).hasIsAddedBlocksNewOnly();
        }

        @Override // com.yygg.note.app.api.dto.proto.a1
        public boolean hasIsAddedGroupsNewOnly() {
            return ((z0) this.instance).hasIsAddedGroupsNewOnly();
        }

        public a removeAddedBlocks(int i11) {
            copyOnWrite();
            ((z0) this.instance).removeAddedBlocks(i11);
            return this;
        }

        public a removeAddedGroups(int i11) {
            copyOnWrite();
            ((z0) this.instance).removeAddedGroups(i11);
            return this;
        }

        public a removeModifiedBlocks(int i11) {
            copyOnWrite();
            ((z0) this.instance).removeModifiedBlocks(i11);
            return this;
        }

        public a removeModifiedGroups(int i11) {
            copyOnWrite();
            ((z0) this.instance).removeModifiedGroups(i11);
            return this;
        }

        public a setAddedBlocks(int i11, v0 v0Var) {
            copyOnWrite();
            ((z0) this.instance).setAddedBlocks(i11, v0Var);
            return this;
        }

        public a setAddedGroups(int i11, x0 x0Var) {
            copyOnWrite();
            ((z0) this.instance).setAddedGroups(i11, x0Var);
            return this;
        }

        public a setDeletedBlockIds(int i11, String str) {
            copyOnWrite();
            ((z0) this.instance).setDeletedBlockIds(i11, str);
            return this;
        }

        public a setDeletedGroupIds(int i11, String str) {
            copyOnWrite();
            ((z0) this.instance).setDeletedGroupIds(i11, str);
            return this;
        }

        public a setIsAddedBlocksNewOnly(boolean z5) {
            copyOnWrite();
            ((z0) this.instance).setIsAddedBlocksNewOnly(z5);
            return this;
        }

        public a setIsAddedGroupsNewOnly(boolean z5) {
            copyOnWrite();
            ((z0) this.instance).setIsAddedGroupsNewOnly(z5);
            return this;
        }

        public a setModifiedBlocks(int i11, v0 v0Var) {
            copyOnWrite();
            ((z0) this.instance).setModifiedBlocks(i11, v0Var);
            return this;
        }

        public a setModifiedGroups(int i11, x0 x0Var) {
            copyOnWrite();
            ((z0) this.instance).setModifiedGroups(i11, x0Var);
            return this;
        }

        public a setNoteId(String str) {
            copyOnWrite();
            ((z0) this.instance).setNoteId(str);
            return this;
        }

        public a setNoteIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((z0) this.instance).setNoteIdBytes(mVar);
            return this;
        }

        public a setPageId(String str) {
            copyOnWrite();
            ((z0) this.instance).setPageId(str);
            return this;
        }

        public a setPageIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((z0) this.instance).setPageIdBytes(mVar);
            return this;
        }

        public a setTimestamp(long j11) {
            copyOnWrite();
            ((z0) this.instance).setTimestamp(j11);
            return this;
        }

        private a() {
            super(z0.DEFAULT_INSTANCE);
        }

        public a addAddedBlocks(int i11, v0 v0Var) {
            copyOnWrite();
            ((z0) this.instance).addAddedBlocks(i11, v0Var);
            return this;
        }

        public a addAddedGroups(int i11, x0 x0Var) {
            copyOnWrite();
            ((z0) this.instance).addAddedGroups(i11, x0Var);
            return this;
        }

        public a addModifiedBlocks(int i11, v0 v0Var) {
            copyOnWrite();
            ((z0) this.instance).addModifiedBlocks(i11, v0Var);
            return this;
        }

        public a addModifiedGroups(int i11, x0 x0Var) {
            copyOnWrite();
            ((z0) this.instance).addModifiedGroups(i11, x0Var);
            return this;
        }

        public a setAddedBlocks(int i11, v0.a aVar) {
            copyOnWrite();
            ((z0) this.instance).setAddedBlocks(i11, (v0) aVar.m19build());
            return this;
        }

        public a setAddedGroups(int i11, x0.a aVar) {
            copyOnWrite();
            ((z0) this.instance).setAddedGroups(i11, (x0) aVar.m19build());
            return this;
        }

        public a setModifiedBlocks(int i11, v0.a aVar) {
            copyOnWrite();
            ((z0) this.instance).setModifiedBlocks(i11, (v0) aVar.m19build());
            return this;
        }

        public a setModifiedGroups(int i11, x0.a aVar) {
            copyOnWrite();
            ((z0) this.instance).setModifiedGroups(i11, (x0) aVar.m19build());
            return this;
        }

        public a addAddedBlocks(v0.a aVar) {
            copyOnWrite();
            ((z0) this.instance).addAddedBlocks((v0) aVar.m19build());
            return this;
        }

        public a addAddedGroups(x0.a aVar) {
            copyOnWrite();
            ((z0) this.instance).addAddedGroups((x0) aVar.m19build());
            return this;
        }

        public a addModifiedBlocks(v0.a aVar) {
            copyOnWrite();
            ((z0) this.instance).addModifiedBlocks((v0) aVar.m19build());
            return this;
        }

        public a addModifiedGroups(x0.a aVar) {
            copyOnWrite();
            ((z0) this.instance).addModifiedGroups((x0) aVar.m19build());
            return this;
        }

        public a addAddedBlocks(int i11, v0.a aVar) {
            copyOnWrite();
            ((z0) this.instance).addAddedBlocks(i11, (v0) aVar.m19build());
            return this;
        }

        public a addAddedGroups(int i11, x0.a aVar) {
            copyOnWrite();
            ((z0) this.instance).addAddedGroups(i11, (x0) aVar.m19build());
            return this;
        }

        public a addModifiedBlocks(int i11, v0.a aVar) {
            copyOnWrite();
            ((z0) this.instance).addModifiedBlocks(i11, (v0) aVar.m19build());
            return this;
        }

        public a addModifiedGroups(int i11, x0.a aVar) {
            copyOnWrite();
            ((z0) this.instance).addModifiedGroups(i11, (x0) aVar.m19build());
            return this;
        }
    }

    static {
        z0 z0Var = new z0();
        DEFAULT_INSTANCE = z0Var;
        com.google.protobuf.l0.registerDefaultInstance(z0.class, z0Var);
    }

    private z0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAddedBlocks(v0 v0Var) {
        v0Var.getClass();
        ensureAddedBlocksIsMutable();
        this.addedBlocks_.add(v0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAddedGroups(x0 x0Var) {
        x0Var.getClass();
        ensureAddedGroupsIsMutable();
        this.addedGroups_.add(x0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllAddedBlocks(Iterable<? extends v0> iterable) {
        ensureAddedBlocksIsMutable();
        com.google.protobuf.c.addAll(iterable, this.addedBlocks_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllAddedGroups(Iterable<? extends x0> iterable) {
        ensureAddedGroupsIsMutable();
        com.google.protobuf.c.addAll(iterable, this.addedGroups_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDeletedBlockIds(Iterable<String> iterable) {
        ensureDeletedBlockIdsIsMutable();
        com.google.protobuf.c.addAll(iterable, this.deletedBlockIds_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDeletedGroupIds(Iterable<String> iterable) {
        ensureDeletedGroupIdsIsMutable();
        com.google.protobuf.c.addAll(iterable, this.deletedGroupIds_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllModifiedBlocks(Iterable<? extends v0> iterable) {
        ensureModifiedBlocksIsMutable();
        com.google.protobuf.c.addAll(iterable, this.modifiedBlocks_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllModifiedGroups(Iterable<? extends x0> iterable) {
        ensureModifiedGroupsIsMutable();
        com.google.protobuf.c.addAll(iterable, this.modifiedGroups_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDeletedBlockIds(String str) {
        str.getClass();
        ensureDeletedBlockIdsIsMutable();
        this.deletedBlockIds_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDeletedBlockIdsBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        ensureDeletedBlockIdsIsMutable();
        this.deletedBlockIds_.add(mVar.x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDeletedGroupIds(String str) {
        str.getClass();
        ensureDeletedGroupIdsIsMutable();
        this.deletedGroupIds_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDeletedGroupIdsBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        ensureDeletedGroupIdsIsMutable();
        this.deletedGroupIds_.add(mVar.x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addModifiedBlocks(v0 v0Var) {
        v0Var.getClass();
        ensureModifiedBlocksIsMutable();
        this.modifiedBlocks_.add(v0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addModifiedGroups(x0 x0Var) {
        x0Var.getClass();
        ensureModifiedGroupsIsMutable();
        this.modifiedGroups_.add(x0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAddedBlocks() {
        this.addedBlocks_ = com.google.protobuf.l0.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAddedGroups() {
        this.addedGroups_ = com.google.protobuf.l0.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeletedBlockIds() {
        this.deletedBlockIds_ = com.google.protobuf.l0.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeletedGroupIds() {
        this.deletedGroupIds_ = com.google.protobuf.l0.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsAddedBlocksNewOnly() {
        this.bitField0_ &= -2;
        this.isAddedBlocksNewOnly_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsAddedGroupsNewOnly() {
        this.bitField0_ &= -3;
        this.isAddedGroupsNewOnly_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearModifiedBlocks() {
        this.modifiedBlocks_ = com.google.protobuf.l0.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearModifiedGroups() {
        this.modifiedGroups_ = com.google.protobuf.l0.emptyProtobufList();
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
    public void clearTimestamp() {
        this.timestamp_ = 0L;
    }

    private void ensureAddedBlocksIsMutable() {
        com.google.protobuf.e1 e1Var = this.addedBlocks_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            this.addedBlocks_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
    }

    private void ensureAddedGroupsIsMutable() {
        com.google.protobuf.e1 e1Var = this.addedGroups_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            this.addedGroups_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
    }

    private void ensureDeletedBlockIdsIsMutable() {
        com.google.protobuf.e1 e1Var = this.deletedBlockIds_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            this.deletedBlockIds_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
    }

    private void ensureDeletedGroupIdsIsMutable() {
        com.google.protobuf.e1 e1Var = this.deletedGroupIds_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            this.deletedGroupIds_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
    }

    private void ensureModifiedBlocksIsMutable() {
        com.google.protobuf.e1 e1Var = this.modifiedBlocks_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            this.modifiedBlocks_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
    }

    private void ensureModifiedGroupsIsMutable() {
        com.google.protobuf.e1 e1Var = this.modifiedGroups_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            this.modifiedGroups_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
    }

    public static z0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static z0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (z0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static z0 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (z0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAddedBlocks(int i11) {
        ensureAddedBlocksIsMutable();
        this.addedBlocks_.remove(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAddedGroups(int i11) {
        ensureAddedGroupsIsMutable();
        this.addedGroups_.remove(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeModifiedBlocks(int i11) {
        ensureModifiedBlocksIsMutable();
        this.modifiedBlocks_.remove(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeModifiedGroups(int i11) {
        ensureModifiedGroupsIsMutable();
        this.modifiedGroups_.remove(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAddedBlocks(int i11, v0 v0Var) {
        v0Var.getClass();
        ensureAddedBlocksIsMutable();
        this.addedBlocks_.set(i11, v0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAddedGroups(int i11, x0 x0Var) {
        x0Var.getClass();
        ensureAddedGroupsIsMutable();
        this.addedGroups_.set(i11, x0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeletedBlockIds(int i11, String str) {
        str.getClass();
        ensureDeletedBlockIdsIsMutable();
        this.deletedBlockIds_.set(i11, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeletedGroupIds(int i11, String str) {
        str.getClass();
        ensureDeletedGroupIdsIsMutable();
        this.deletedGroupIds_.set(i11, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsAddedBlocksNewOnly(boolean z5) {
        this.bitField0_ |= 1;
        this.isAddedBlocksNewOnly_ = z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsAddedGroupsNewOnly(boolean z5) {
        this.bitField0_ |= 2;
        this.isAddedGroupsNewOnly_ = z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setModifiedBlocks(int i11, v0 v0Var) {
        v0Var.getClass();
        ensureModifiedBlocksIsMutable();
        this.modifiedBlocks_.set(i11, v0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setModifiedGroups(int i11, x0 x0Var) {
        x0Var.getClass();
        ensureModifiedGroupsIsMutable();
        this.modifiedGroups_.set(i11, x0Var);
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
    public void setTimestamp(long j11) {
        this.timestamp_ = j11;
    }

    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(com.google.protobuf.k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0006\u0000\u0001Ȉ\u0002Ȉ\u0003\u0002\u0004\u001b\u0005\u001b\u0006Ț\u0007\u001b\b\u001b\tȚ\nဇ\u0000\u000bဇ\u0001", new Object[]{"bitField0_", "noteId_", "pageId_", "timestamp_", "modifiedBlocks_", v0.class, "addedBlocks_", v0.class, "deletedBlockIds_", "modifiedGroups_", x0.class, "addedGroups_", x0.class, "deletedGroupIds_", "isAddedBlocksNewOnly_", "isAddedGroupsNewOnly_"});
            case 3:
                return new z0();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (z0.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.a1
    public v0 getAddedBlocks(int i11) {
        return (v0) this.addedBlocks_.get(i11);
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public int getAddedBlocksCount() {
        return this.addedBlocks_.size();
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public List<v0> getAddedBlocksList() {
        return this.addedBlocks_;
    }

    public w0 getAddedBlocksOrBuilder(int i11) {
        return (w0) this.addedBlocks_.get(i11);
    }

    public List<? extends w0> getAddedBlocksOrBuilderList() {
        return this.addedBlocks_;
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public x0 getAddedGroups(int i11) {
        return (x0) this.addedGroups_.get(i11);
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public int getAddedGroupsCount() {
        return this.addedGroups_.size();
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public List<x0> getAddedGroupsList() {
        return this.addedGroups_;
    }

    public y0 getAddedGroupsOrBuilder(int i11) {
        return (y0) this.addedGroups_.get(i11);
    }

    public List<? extends y0> getAddedGroupsOrBuilderList() {
        return this.addedGroups_;
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public String getDeletedBlockIds(int i11) {
        return (String) this.deletedBlockIds_.get(i11);
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public com.google.protobuf.m getDeletedBlockIdsBytes(int i11) {
        return com.google.protobuf.m.g((String) this.deletedBlockIds_.get(i11));
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public int getDeletedBlockIdsCount() {
        return this.deletedBlockIds_.size();
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public List<String> getDeletedBlockIdsList() {
        return this.deletedBlockIds_;
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public String getDeletedGroupIds(int i11) {
        return (String) this.deletedGroupIds_.get(i11);
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public com.google.protobuf.m getDeletedGroupIdsBytes(int i11) {
        return com.google.protobuf.m.g((String) this.deletedGroupIds_.get(i11));
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public int getDeletedGroupIdsCount() {
        return this.deletedGroupIds_.size();
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public List<String> getDeletedGroupIdsList() {
        return this.deletedGroupIds_;
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public boolean getIsAddedBlocksNewOnly() {
        return this.isAddedBlocksNewOnly_;
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public boolean getIsAddedGroupsNewOnly() {
        return this.isAddedGroupsNewOnly_;
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public v0 getModifiedBlocks(int i11) {
        return (v0) this.modifiedBlocks_.get(i11);
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public int getModifiedBlocksCount() {
        return this.modifiedBlocks_.size();
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public List<v0> getModifiedBlocksList() {
        return this.modifiedBlocks_;
    }

    public w0 getModifiedBlocksOrBuilder(int i11) {
        return (w0) this.modifiedBlocks_.get(i11);
    }

    public List<? extends w0> getModifiedBlocksOrBuilderList() {
        return this.modifiedBlocks_;
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public x0 getModifiedGroups(int i11) {
        return (x0) this.modifiedGroups_.get(i11);
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public int getModifiedGroupsCount() {
        return this.modifiedGroups_.size();
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public List<x0> getModifiedGroupsList() {
        return this.modifiedGroups_;
    }

    public y0 getModifiedGroupsOrBuilder(int i11) {
        return (y0) this.modifiedGroups_.get(i11);
    }

    public List<? extends y0> getModifiedGroupsOrBuilderList() {
        return this.modifiedGroups_;
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public String getNoteId() {
        return this.noteId_;
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public com.google.protobuf.m getNoteIdBytes() {
        return com.google.protobuf.m.g(this.noteId_);
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public String getPageId() {
        return this.pageId_;
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public com.google.protobuf.m getPageIdBytes() {
        return com.google.protobuf.m.g(this.pageId_);
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public long getTimestamp() {
        return this.timestamp_;
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public boolean hasIsAddedBlocksNewOnly() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.yygg.note.app.api.dto.proto.a1
    public boolean hasIsAddedGroupsNewOnly() {
        return (this.bitField0_ & 2) != 0;
    }

    public static a newBuilder(z0 z0Var) {
        return (a) DEFAULT_INSTANCE.createBuilder(z0Var);
    }

    public static z0 parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (z0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static z0 parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (z0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static z0 parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (z0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAddedBlocks(int i11, v0 v0Var) {
        v0Var.getClass();
        ensureAddedBlocksIsMutable();
        this.addedBlocks_.add(i11, v0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAddedGroups(int i11, x0 x0Var) {
        x0Var.getClass();
        ensureAddedGroupsIsMutable();
        this.addedGroups_.add(i11, x0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addModifiedBlocks(int i11, v0 v0Var) {
        v0Var.getClass();
        ensureModifiedBlocksIsMutable();
        this.modifiedBlocks_.add(i11, v0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addModifiedGroups(int i11, x0 x0Var) {
        x0Var.getClass();
        ensureModifiedGroupsIsMutable();
        this.modifiedGroups_.add(i11, x0Var);
    }

    public static z0 parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (z0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static z0 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (z0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static z0 parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (z0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static z0 parseFrom(InputStream inputStream) throws IOException {
        return (z0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static z0 parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (z0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static z0 parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (z0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static z0 parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (z0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}
