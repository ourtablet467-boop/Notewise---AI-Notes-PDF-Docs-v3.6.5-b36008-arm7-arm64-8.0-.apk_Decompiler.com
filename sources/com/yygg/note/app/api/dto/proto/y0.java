package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.w1;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface y0 extends x1 {
    long getCreationTimestamp();

    @Override // com.google.protobuf.x1
    /* synthetic */ w1 getDefaultInstanceForType();

    bo.d0 getGroupData();

    String getId();

    com.google.protobuf.m getIdBytes();

    long getLastUpdatedTimestamp();

    String getNoteId();

    com.google.protobuf.m getNoteIdBytes();

    String getOwnerId();

    com.google.protobuf.m getOwnerIdBytes();

    String getPageId();

    com.google.protobuf.m getPageIdBytes();

    boolean hasGroupData();

    @Override // com.google.protobuf.x1
    /* synthetic */ boolean isInitialized();
}
