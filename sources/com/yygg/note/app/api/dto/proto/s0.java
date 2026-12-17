package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.w1;
import com.google.protobuf.x1;
import cy.i2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface s0 extends x1 {
    r0.b getDataCase();

    @Override // com.google.protobuf.x1
    /* synthetic */ w1 getDefaultInstanceForType();

    i2 getImageData();

    boolean getIsEmpty();

    String getNoteId();

    com.google.protobuf.m getNoteIdBytes();

    String getPageId();

    com.google.protobuf.m getPageIdBytes();

    p0 getUsageType();

    int getUsageTypeValue();

    boolean hasImageData();

    boolean hasIsEmpty();

    @Override // com.google.protobuf.x1
    /* synthetic */ boolean isInitialized();
}
