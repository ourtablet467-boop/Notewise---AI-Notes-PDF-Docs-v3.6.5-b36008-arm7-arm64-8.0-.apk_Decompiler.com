package na;

import com.onesignal.common.IVU.hoJsJDhUUYm;
import java.io.IOException;
import java.net.SocketTimeoutException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q {
    public static final im.b b(Exception throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        String message = throwable.getMessage();
        if (message == null) {
            message = "";
        }
        boolean z5 = throwable instanceof SocketTimeoutException;
        if (z5 && message.length() == 0) {
            message = "timeout";
        }
        im.b bVarA = a(message);
        im.b bVar = im.b.UNKNOWN;
        if (bVarA == bVar && z5) {
            return im.b.CONNECTION_TIMED_OUT;
        }
        return (bVarA == bVar && (throwable instanceof IOException)) ? im.b.UNKNOWN_IO_ERROR : bVarA;
    }

    public static final im.b a(String str) {
        if (str == null || str.length() == 0) {
            return im.b.UNKNOWN;
        }
        if (str.equalsIgnoreCase("request_with_file_path_already_exist") || k50.r.f(str, "UNIQUE constraint failed: requests._file (code 2067)", true)) {
            return im.b.REQUEST_WITH_FILE_PATH_ALREADY_EXIST;
        }
        if (k50.r.f(str, "UNIQUE constraint failed: requests._id", false)) {
            return im.b.REQUEST_WITH_ID_ALREADY_EXIST;
        }
        if (k50.r.f(str, "empty_response_body", true)) {
            return im.b.EMPTY_RESPONSE_FROM_SERVER;
        }
        if (str.equalsIgnoreCase("FNC") || str.equalsIgnoreCase("open failed: ENOENT (No such file or directory)")) {
            return im.b.FILE_NOT_CREATED;
        }
        if (k50.r.f(str, "recvfrom failed: ETIMEDOUT (Connection timed out)", true) || k50.r.f(str, "timeout", true) || k50.r.f(str, "Software caused connection abort", true) || k50.r.f(str, "Read timed out at", true)) {
            return im.b.CONNECTION_TIMED_OUT;
        }
        if (str.equalsIgnoreCase("java.io.IOException: 404") || k50.r.f(str, "No address associated with hostname", false)) {
            return im.b.HTTP_NOT_FOUND;
        }
        if (k50.r.f(str, "Unable to resolve host", false)) {
            return im.b.UNKNOWN_HOST;
        }
        if (str.equalsIgnoreCase("open failed: EACCES (Permission denied)")) {
            return im.b.WRITE_PERMISSION_DENIED;
        }
        if (str.equalsIgnoreCase("write failed: ENOSPC (No space left on device)") || str.equalsIgnoreCase("database or disk is full (code 13)")) {
            return im.b.NO_STORAGE_SPACE;
        }
        if (str.equalsIgnoreCase("UNIQUE constraint failed: requests._id (code 1555)")) {
            return im.b.REQUEST_ALREADY_EXIST;
        }
        if (str.equalsIgnoreCase("fetch download not found")) {
            return im.b.DOWNLOAD_NOT_FOUND;
        }
        if (str.equalsIgnoreCase("Fetch data base error")) {
            return im.b.FETCH_DATABASE_ERROR;
        }
        if (k50.r.f(str, "request_not_successful", true) || k50.r.f(str, hoJsJDhUUYm.VRobjefhefsYD, true)) {
            return im.b.REQUEST_NOT_SUCCESSFUL;
        }
        if (k50.r.f(str, "invalid content hash", true)) {
            return im.b.INVALID_CONTENT_HASH;
        }
        if (k50.r.f(str, "download_incomplete", true)) {
            return im.b.UNKNOWN_IO_ERROR;
        }
        if (k50.r.f(str, "failed_to_update_request", true)) {
            return im.b.FAILED_TO_UPDATE_REQUEST;
        }
        if (k50.r.f(str, "failed_to_add_completed_download", true)) {
            return im.b.FAILED_TO_ADD_COMPLETED_DOWNLOAD;
        }
        if (k50.r.f(str, "fetch_file_server_invalid_response_type", true)) {
            return im.b.FETCH_FILE_SERVER_INVALID_RESPONSE;
        }
        if (k50.r.f(str, "request_does_not_exist", true)) {
            return im.b.REQUEST_DOES_NOT_EXIST;
        }
        if (k50.r.f(str, "no_network_connection", true)) {
            return im.b.NO_NETWORK_CONNECTION;
        }
        if (k50.r.f(str, "file_not_found", true)) {
            return im.b.FILE_NOT_FOUND;
        }
        if (k50.r.f(str, "fetch_file_server_url_invalid", true)) {
            return im.b.FETCH_FILE_SERVER_URL_INVALID;
        }
        if (k50.r.f(str, "request_list_not_distinct", true)) {
            return im.b.ENQUEUED_REQUESTS_ARE_NOT_DISTINCT;
        }
        if (k50.r.f(str, "enqueue_not_successful", true)) {
            return im.b.ENQUEUE_NOT_SUCCESSFUL;
        }
        if (k50.r.f(str, "cannot rename file associated with incomplete download", true)) {
            return im.b.FAILED_TO_RENAME_INCOMPLETE_DOWNLOAD_FILE;
        }
        if (k50.r.f(str, "file_cannot_be_renamed", true)) {
            return im.b.FAILED_TO_RENAME_FILE;
        }
        if (k50.r.f(str, "file_allocation_error", true)) {
            return im.b.FILE_ALLOCATION_FAILED;
        }
        return k50.r.f(str, "Cleartext HTTP traffic to", true) ? im.b.HTTP_CONNECTION_NOT_ALLOWED : im.b.UNKNOWN;
    }
}
