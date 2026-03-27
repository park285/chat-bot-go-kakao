package Tt;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DrawerError.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b=\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>¨\u0006?"}, d2 = {"LTt/k;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Undefined", "Network", "Unsupported", "NotFound", "Expired", "AlreadyDownloading", "NotAddContentInFolder", "NotAddContentToBookmark", "AlreadyHasBookmarkItem", "AlreadyBookmarkItem", "BackupNotEnoughSpace", "RestoreNotEnoughSpace", "BackupCipherChat", "FailDecryptionSecuredKey", "FailDecryptionChat", "FailRestoreCipherChat", "NoPrivateKey", "DataRequired", "DbBroken", "Empty", "Unauthorized", "DCBackupUnknown", "DCBackupStorage", "DCBackupEmpty", "DCBackupOverCount", "DCBackupAlready", "DCBackupStopByUser", "DCBackupNetwork", "DCBackupProfile", "DCBackupNoWifi", "DCRestoreUnknown", "DCRestoreProfile", "DCBackupNetworkByServer", "PickerSendDeletedContents", "UploadExpiredFile", "UserCapacityLack", "DuplicateFileExceedError", "UploadNeedDownloadFile", "LargeFileNotExist", "LargeFileOpenLinkChatType", "LargeFileChannelChatType", "LargeFileExceededMember", "BackupOverProcess", "AutoBackupOff", "ChatBackupOff", "AlreadyExist", "DeletedData", "PublicKeyValidationFailed", "FileSizeValidationFailed", "RecordingNotFound", "MetaFileNotFound", "Unknown", "MergingOverProcess", "InvalidRevision", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ k[] $VALUES;
    private final int code;
    public static final k Undefined = new k("Undefined", 0, -9999);
    public static final k Network = new k("Network", 1, -1000);
    public static final k Unsupported = new k("Unsupported", 2, -1001);
    public static final k NotFound = new k("NotFound", 3, -1002);
    public static final k Expired = new k("Expired", 4, -1003);
    public static final k AlreadyDownloading = new k("AlreadyDownloading", 5, -1004);
    public static final k NotAddContentInFolder = new k("NotAddContentInFolder", 6, -1005);
    public static final k NotAddContentToBookmark = new k("NotAddContentToBookmark", 7, -1008);
    public static final k AlreadyHasBookmarkItem = new k("AlreadyHasBookmarkItem", 8, -1006);
    public static final k AlreadyBookmarkItem = new k("AlreadyBookmarkItem", 9, -1007);
    public static final k BackupNotEnoughSpace = new k("BackupNotEnoughSpace", 10, -2000);
    public static final k RestoreNotEnoughSpace = new k("RestoreNotEnoughSpace", 11, -2001);
    public static final k BackupCipherChat = new k("BackupCipherChat", 12, -2002);
    public static final k FailDecryptionSecuredKey = new k("FailDecryptionSecuredKey", 13, -2003);
    public static final k FailDecryptionChat = new k("FailDecryptionChat", 14, -2004);
    public static final k FailRestoreCipherChat = new k("FailRestoreCipherChat", 15, -2005);
    public static final k NoPrivateKey = new k("NoPrivateKey", 16, -2006);
    public static final k DataRequired = new k("DataRequired", 17, -2007);
    public static final k DbBroken = new k("DbBroken", 18, -2008);
    public static final k Empty = new k("Empty", 19, -2009);
    public static final k Unauthorized = new k("Unauthorized", 20, -2010);
    public static final k DCBackupUnknown = new k("DCBackupUnknown", 21, -3000);
    public static final k DCBackupStorage = new k("DCBackupStorage", 22, -3001);
    public static final k DCBackupEmpty = new k("DCBackupEmpty", 23, -3002);
    public static final k DCBackupOverCount = new k("DCBackupOverCount", 24, -3003);
    public static final k DCBackupAlready = new k("DCBackupAlready", 25, -3004);
    public static final k DCBackupStopByUser = new k("DCBackupStopByUser", 26, -3005);
    public static final k DCBackupNetwork = new k("DCBackupNetwork", 27, -3006);
    public static final k DCBackupProfile = new k("DCBackupProfile", 28, -3007);
    public static final k DCBackupNoWifi = new k("DCBackupNoWifi", 29, -3008);
    public static final k DCRestoreUnknown = new k("DCRestoreUnknown", 30, -3100);
    public static final k DCRestoreProfile = new k("DCRestoreProfile", 31, -3101);
    public static final k DCBackupNetworkByServer = new k("DCBackupNetworkByServer", 32, -3102);
    public static final k PickerSendDeletedContents = new k("PickerSendDeletedContents", 33, -4001);
    public static final k UploadExpiredFile = new k("UploadExpiredFile", 34, -5000);
    public static final k UserCapacityLack = new k("UserCapacityLack", 35, -5001);
    public static final k DuplicateFileExceedError = new k("DuplicateFileExceedError", 36, -5002);
    public static final k UploadNeedDownloadFile = new k("UploadNeedDownloadFile", 37, -5003);
    public static final k LargeFileNotExist = new k("LargeFileNotExist", 38, -40006);
    public static final k LargeFileOpenLinkChatType = new k("LargeFileOpenLinkChatType", 39, -40001);
    public static final k LargeFileChannelChatType = new k("LargeFileChannelChatType", 40, -40001);
    public static final k LargeFileExceededMember = new k("LargeFileExceededMember", 41, -40005);
    public static final k BackupOverProcess = new k("BackupOverProcess", 42, -40205);
    public static final k AutoBackupOff = new k("AutoBackupOff", 43, -40201);
    public static final k ChatBackupOff = new k("ChatBackupOff", 44, -40202);
    public static final k AlreadyExist = new k("AlreadyExist", 45, -40203);
    public static final k DeletedData = new k("DeletedData", 46, -40204);
    public static final k PublicKeyValidationFailed = new k("PublicKeyValidationFailed", 47, -40207);
    public static final k FileSizeValidationFailed = new k("FileSizeValidationFailed", 48, -40208);
    public static final k RecordingNotFound = new k("RecordingNotFound", 49, -40210);
    public static final k MetaFileNotFound = new k("MetaFileNotFound", 50, -40209);
    public static final k Unknown = new k("Unknown", 51, -1);
    public static final k MergingOverProcess = new k("MergingOverProcess", 52, -40301);
    public static final k InvalidRevision = new k("InvalidRevision", 53, -40303);

    private static final /* synthetic */ k[] $values() {
        return new k[]{Undefined, Network, Unsupported, NotFound, Expired, AlreadyDownloading, NotAddContentInFolder, NotAddContentToBookmark, AlreadyHasBookmarkItem, AlreadyBookmarkItem, BackupNotEnoughSpace, RestoreNotEnoughSpace, BackupCipherChat, FailDecryptionSecuredKey, FailDecryptionChat, FailRestoreCipherChat, NoPrivateKey, DataRequired, DbBroken, Empty, Unauthorized, DCBackupUnknown, DCBackupStorage, DCBackupEmpty, DCBackupOverCount, DCBackupAlready, DCBackupStopByUser, DCBackupNetwork, DCBackupProfile, DCBackupNoWifi, DCRestoreUnknown, DCRestoreProfile, DCBackupNetworkByServer, PickerSendDeletedContents, UploadExpiredFile, UserCapacityLack, DuplicateFileExceedError, UploadNeedDownloadFile, LargeFileNotExist, LargeFileOpenLinkChatType, LargeFileChannelChatType, LargeFileExceededMember, BackupOverProcess, AutoBackupOff, ChatBackupOff, AlreadyExist, DeletedData, PublicKeyValidationFailed, FileSizeValidationFailed, RecordingNotFound, MetaFileNotFound, Unknown, MergingOverProcess, InvalidRevision};
    }

    static {
        k[] kVarArr$values = $values();
        $VALUES = kVarArr$values;
        $ENTRIES = EnumEntriesKt.a(kVarArr$values);
    }

    private k(String str, int i, int i2) {
        this.code = i2;
    }

    public static EnumEntries<k> getEntries() {
        return $ENTRIES;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }
}
