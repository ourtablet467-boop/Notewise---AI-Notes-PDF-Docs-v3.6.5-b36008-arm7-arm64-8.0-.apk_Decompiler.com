package com.yygg.note.app.utils.exception;

import android.net.Uri;
import cy.o1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class FileImportException extends Exception {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o1 f15583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f15584c;

    public FileImportException(o1 o1Var, Uri uri, String str) {
        super(String.format("Failed to import %s from %s, %s", str, uri, o1Var.name()));
        this.f15583b = o1Var;
        this.f15584c = uri;
    }

    public FileImportException(o1 o1Var, Uri uri, String str, Throwable th2) {
        super(String.format("Failed to import %s from %s, %s, due to reason %s", str, uri, o1Var.name(), th2), th2);
        this.f15583b = o1Var;
        this.f15584c = uri;
    }

    public FileImportException(Uri uri, Throwable th2) {
        super(String.format("Failed to import from %s, %s, due to reason %s", uri, "IMPORT_ERROR_REASON_UNKNOWN", th2), th2);
        this.f15583b = o1.IMPORT_ERROR_REASON_UNKNOWN;
        this.f15584c = uri;
    }

    public FileImportException(o1 o1Var, Uri uri) {
        super(String.format("Failed to import from %s, %s", uri, o1Var.name()));
        this.f15583b = o1Var;
        this.f15584c = uri;
    }

    public FileImportException() {
        super("Failed to import file due to IMPORT_ERROR_REASON_UNKNOWN, Failed to create note eligibility check request");
        this.f15583b = o1.IMPORT_ERROR_REASON_UNKNOWN;
        this.f15584c = null;
    }

    public FileImportException(Throwable th2) {
        super(String.format("Failed to import file due to %s, %s", "IMPORT_ERROR_REASON_UNKNOWN", th2));
        this.f15583b = o1.IMPORT_ERROR_REASON_UNKNOWN;
        this.f15584c = null;
    }
}
