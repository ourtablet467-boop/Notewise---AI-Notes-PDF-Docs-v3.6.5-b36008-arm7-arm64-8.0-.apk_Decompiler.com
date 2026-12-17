package ao;

import com.google.protobuf.InvalidProtocolBufferException;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class d {
    public static final String COLLECTION_NAME = "folder";
    private Date creationTimestamp;
    private re.d folderData;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @re.h
    private String f1334id;
    private Date lastUpdatedTimestamp;
    private String name;
    private String ownerId;
    private String parentFolderId;
    private Date scheduledDeletionTimestamp;

    public Date getCreationTimestamp() {
        return this.creationTimestamp;
    }

    public re.d getFolderData() {
        return this.folderData;
    }

    public String getId() {
        return this.f1334id;
    }

    public Date getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public String getName() {
        return this.name;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getParentFolderId() {
        return this.parentFolderId;
    }

    public Date getScheduledDeletionTimestamp() {
        return this.scheduledDeletionTimestamp;
    }

    public void setCreationTimestamp(Date date) {
        this.creationTimestamp = date;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void setFolderData(re.d dVar) {
        if (dVar == null) {
            this.folderData = null;
            return;
        }
        try {
            tc.b.e(bo.f.p(dVar.f38091b.u()) != null);
            this.folderData = dVar;
        } catch (InvalidProtocolBufferException e10) {
            throw new RuntimeException(e10);
        }
    }

    public void setId(String str) {
        this.f1334id = str;
    }

    public void setLastUpdatedTimestamp(Date date) {
        this.lastUpdatedTimestamp = date;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setParentFolderId(String str) {
        this.parentFolderId = str;
    }

    public void setScheduledDeletionTimestamp(Date date) {
        this.scheduledDeletionTimestamp = date;
    }
}
