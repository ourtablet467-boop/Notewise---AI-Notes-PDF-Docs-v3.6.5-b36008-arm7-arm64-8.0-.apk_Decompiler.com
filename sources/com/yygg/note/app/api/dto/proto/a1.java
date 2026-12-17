package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.w1;
import com.google.protobuf.x1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface a1 extends x1 {
    v0 getAddedBlocks(int i11);

    int getAddedBlocksCount();

    List<v0> getAddedBlocksList();

    x0 getAddedGroups(int i11);

    int getAddedGroupsCount();

    List<x0> getAddedGroupsList();

    @Override // com.google.protobuf.x1
    /* synthetic */ w1 getDefaultInstanceForType();

    String getDeletedBlockIds(int i11);

    com.google.protobuf.m getDeletedBlockIdsBytes(int i11);

    int getDeletedBlockIdsCount();

    List<String> getDeletedBlockIdsList();

    String getDeletedGroupIds(int i11);

    com.google.protobuf.m getDeletedGroupIdsBytes(int i11);

    int getDeletedGroupIdsCount();

    List<String> getDeletedGroupIdsList();

    boolean getIsAddedBlocksNewOnly();

    boolean getIsAddedGroupsNewOnly();

    v0 getModifiedBlocks(int i11);

    int getModifiedBlocksCount();

    List<v0> getModifiedBlocksList();

    x0 getModifiedGroups(int i11);

    int getModifiedGroupsCount();

    List<x0> getModifiedGroupsList();

    String getNoteId();

    com.google.protobuf.m getNoteIdBytes();

    String getPageId();

    com.google.protobuf.m getPageIdBytes();

    long getTimestamp();

    boolean hasIsAddedBlocksNewOnly();

    boolean hasIsAddedGroupsNewOnly();

    @Override // com.google.protobuf.x1
    /* synthetic */ boolean isInitialized();
}
