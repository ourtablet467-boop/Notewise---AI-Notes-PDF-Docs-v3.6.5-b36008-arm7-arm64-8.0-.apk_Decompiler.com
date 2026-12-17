package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.w1;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface w0 extends x1 {
    com.google.protobuf.m getBlockData();

    bo.z getBlockType();

    int getBlockTypeValue();

    String getContainerId();

    com.google.protobuf.m getContainerIdBytes();

    long getCreationTimestamp();

    @Override // com.google.protobuf.x1
    /* synthetic */ w1 getDefaultInstanceForType();

    String getId();

    com.google.protobuf.m getIdBytes();

    long getLastUpdatedTimestamp();

    String getNoteId();

    com.google.protobuf.m getNoteIdBytes();

    String getPageId();

    com.google.protobuf.m getPageIdBytes();

    String getSignature();

    com.google.protobuf.m getSignatureBytes();

    int getZPos();

    boolean hasContainerId();

    boolean hasLastUpdatedTimestamp();

    @Override // com.google.protobuf.x1
    /* synthetic */ boolean isInitialized();
}
