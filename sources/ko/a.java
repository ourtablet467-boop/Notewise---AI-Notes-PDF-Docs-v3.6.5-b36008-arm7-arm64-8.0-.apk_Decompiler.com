package ko;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f26530c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i11, int i12, int i13) {
        super(i11, i12);
        this.f26530c = i13;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // k5.a
    public final void b(q5.a aVar) {
        switch (this.f26530c) {
            case 0:
                aVar.Q("CREATE TABLE IF NOT EXISTS `RMNoteAllPageFetchHistory` (`noteId` TEXT NOT NULL, `maxLastUpdatedTimestamp` INTEGER NOT NULL, PRIMARY KEY(`noteId`))");
                break;
            case 1:
                aVar.Q("CREATE TABLE IF NOT EXISTS `RMFirestoreOperationQueue` (`id` TEXT NOT NULL, `noteId` TEXT, `pageId` TEXT, `state` INTEGER NOT NULL, `data` BLOB NOT NULL, `enqueueTimestamp` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                break;
            case 2:
                aVar.Q("ALTER TABLE `RMPageSyncHistory` ADD COLUMN `maxTimestampOfSketchBlockFromLastSync` INTEGER DEFAULT 0 NOT NULL");
                aVar.Q("ALTER TABLE `RMPageSyncHistory` ADD COLUMN `maxTimestampOfSketchGroupFromLastSync` INTEGER DEFAULT 0 NOT NULL");
                break;
            case 3:
                aVar.Q("ALTER TABLE `RMNoteWriteQueue` ADD COLUMN `noteName` TEXT DEFAULT NULL");
                break;
            case 4:
                aVar.Q("CREATE TABLE IF NOT EXISTS `RMPagePreviewUploadQueue` (`noteId` TEXT NOT NULL, `pageId` TEXT NOT NULL, `enqueueTimestamp` INTEGER NOT NULL, `state` INTEGER NOT NULL, PRIMARY KEY(`noteId`, `pageId`))");
                break;
            case 5:
                aVar.Q("CREATE TABLE IF NOT EXISTS `RMLocalOcrQueue` (`id` TEXT NOT NULL, `noteId` TEXT NOT NULL, `pdfId` TEXT, `pdfPageNumber` INTEGER, `enqueueTimestamp` INTEGER NOT NULL, `nextAttemptTimestamp` INTEGER NOT NULL, `failureCount` INTEGER NOT NULL, `state` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                break;
            case 6:
                aVar.Q("CREATE TABLE `RMLocalOcrQueue_new` (`id` TEXT NOT NULL, `noteId` TEXT NOT NULL, `pdfId` TEXT, `pdfPageNumber` INTEGER, `enqueueTimestamp` INTEGER NOT NULL, `state` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                aVar.Q("INSERT INTO `RMLocalOcrQueue_new` (`id`, `noteId`, `pdfId`, `pdfPageNumber`, `enqueueTimestamp`, `state`) SELECT `id`, `noteId`, `pdfId`, `pdfPageNumber`, `enqueueTimestamp`, `state` FROM `RMLocalOcrQueue`");
                aVar.Q("DROP TABLE `RMLocalOcrQueue`");
                aVar.Q("ALTER TABLE `RMLocalOcrQueue_new` RENAME TO `RMLocalOcrQueue`");
                break;
            default:
                aVar.Q("ALTER TABLE `RMPageSyncQueue` ADD COLUMN `targetRevisionNumber` INTEGER DEFAULT 0 NOT NULL");
                break;
        }
    }
}
