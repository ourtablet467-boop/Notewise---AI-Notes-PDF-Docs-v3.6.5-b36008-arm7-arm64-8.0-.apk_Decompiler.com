package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.w1;
import com.google.protobuf.x1;
import cy.d3;
import cy.j3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface k0 extends x1 {
    j3 getColor();

    int getColorValue();

    long getCreationTimestamp();

    @Override // com.google.protobuf.x1
    /* synthetic */ w1 getDefaultInstanceForType();

    int getDownloadCount();

    String getId();

    com.google.protobuf.m getIdBytes();

    boolean getIsFreeForCloud();

    long getLastUpdatedTimestamp();

    int getLikeCount();

    String getName();

    com.google.protobuf.m getNameBytes();

    String getPreviewUrl();

    com.google.protobuf.m getPreviewUrlBytes();

    d3 getPriceTier();

    int getPriceTierValue();

    String getShortDescription();

    com.google.protobuf.m getShortDescriptionBytes();

    @Override // com.google.protobuf.x1
    /* synthetic */ boolean isInitialized();
}
