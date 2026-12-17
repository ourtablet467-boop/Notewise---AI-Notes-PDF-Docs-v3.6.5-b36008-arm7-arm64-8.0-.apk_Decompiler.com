package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.w1;
import com.google.protobuf.x1;
import cy.b2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface g0 extends x1 {
    @Override // com.google.protobuf.x1
    /* synthetic */ w1 getDefaultInstanceForType();

    z0 getSketchOperation();

    b2 getStandardOperations(int i11);

    int getStandardOperationsCount();

    List<b2> getStandardOperationsList();

    boolean hasSketchOperation();

    @Override // com.google.protobuf.x1
    /* synthetic */ boolean isInitialized();
}
